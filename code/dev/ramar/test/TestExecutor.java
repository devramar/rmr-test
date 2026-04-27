package dev.ramar.test;

import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.*;

/// ## Executes dev.ramar.test.Test instances.
/// 
/// ### Construction
/// Unit-test pipeline / related tests:
/// say you have `com.package.name`. with jrunner, 
/// you'd then create static void test methods under `test.package.name`.
/// 
/// in each class, you'd then build a test suite by doing the following:
/// ```java
/// TestUtil.Build("test.package.name",
///   Class::MethodReference,
///   Class::MethodReference
/// );
/// ```
/// Note: the `name` parameter can be anything, package names is just nicer imo.
/// 
/// 
/// ### Combination
/// to orchestrate complete testing for the suite, TestExecutors can be combined.
/// this is again, optimised for your convenience in TestUtil
/// 
/// ```java
/// TestUtil.Test(ClassOne, ClassTwo, ClassThree)
/// ```
/// it will only pickup the tests you've declared, if you declare the following:
/// ```java
/// public static final TestExecutor EXECUTOR = TestUtil.Build("test.ramar.utils",
///     FileLockTests::MultithreadTest,
///     FileLockTests::MultiAccessTest
/// );
/// ```
/// 
public class TestExecutor
{

    public static TestExecutor Combine(String exName, TestExecutor... executors)
    {
        return TestExecutor.Combine(exName, List.of(executors));
    }

    public static TestExecutor Combine(String exName, Iterable<TestExecutor> executors)
    {
        TestExecutor exp = new TestExecutor(exName);

        for(TestExecutor ex : executors)
        {
            for(int ii = 0; ii < ex.tests.size(); ii++ )
            {
                Test test = ex.tests.get(ii);
                String name = "Unnamed";

                if( ii < ex.names.size() )
                    name = ex.nameOf(test);

                exp.tests.add(test);
                exp.names.add(name);
            }
        }

        return exp;
    }


    public List<Test> tests = new ArrayList<>();
    public List<String> names = new ArrayList<>();

    public Map<Test, Result> results = new LinkedHashMap<>();

    public String name;

    public TestExecutor()
    { this(""); }
    public TestExecutor(String name)
    {
        this.name = name;
    }

    public TestExecutor with(Test... tests)
    {
        for(Test test : tests)
            this.tests.add(test);

        return this;
    }


    public TestExecutor names(String... names)
    {
        for( String name : names )
            this.names.add(name);

        return this;
    }




    public TestExecutor execute()
    {
        for(Test test : tests)
            this.results.put(test, this.performTest(test));

        return this;
    }


    public String nameOf(Test test)
    {
        String name = this.name;
        if( name.length() > 0 )
            name += "::";

        int dex = this.tests.indexOf(test);
        if( dex < this.names.size() )
            name += this.names.get(dex);
        else
            name += "nameless";

        return name;
    }


    public Result performTest(Test test)
    {
        try
        {
            test.run();
            return Result.Success();
        }
        catch(AssertionError ex)
        {
            return Result.Asserted(ex);
        }
        catch(Exception ex)
        {
            System.out.println("Exception occurred!");
            ex.printStackTrace();
            return Result.Exception(ex);
        }
    }



    /// GPT-ADJUSTED (this shit dont know what its doing no more lmao)
    public TestExecutor report()
    {
        String[] lastParts = new String[0];

        for (Test test : this.tests)
        {
            Result result = this.results.get(test);
            String name = this.nameOf(test);

            String[] parts = name.split("::");

            // find depth of common prefix with last
            int depth = 0;
            while (depth < parts.length
                && depth < lastParts.length
                && parts[depth].equals(lastParts[depth]))
            {
                depth++;
            }

            // print spacing when group changes
            if (depth < parts.length)
                System.out.println();

            // print new group headers after the point of change
            for (int i = depth; i < parts.length - 1; i++)
                System.out.println("  ".repeat(i) + parts[i]);

            // print test leaf and result
            String leaf = parts[parts.length - 1];
            System.out.println("  ".repeat(parts.length) + leaf + ": " + result.explain());

            lastParts = parts;
        }

        return this;
    }


    
}