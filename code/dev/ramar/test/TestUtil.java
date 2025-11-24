package dev.ramar.test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import java.lang.invoke.SerializedLambda;
import java.lang.reflect.Method;

/// GPT-MADE
public class TestUtil
{

    public static TestExecutor Build(String name, Test... methods)
    {
        TestExecutor exec = new TestExecutor(name);

        for (Test t : methods)
        {
            String methodName = ExtractMethodName(t);
            exec.with(t).names(methodName);
        }

        return exec;
    }



    public static void Test(Class<?>... classes)
    {
        List<TestExecutor> executors = new ArrayList<>();

        for (Class<?> cls : classes)
        {
            try
            {
                Field field = cls.getField("EXECUTOR");
                Object value = field.get(null);

                if (value instanceof TestExecutor)
                    executors.add((TestExecutor) value);
                else
                    System.err.println("Class " + cls.getName() + " has an EXECUTOR field, but it isn’t a TestExecutor.");
            }
            catch (NoSuchFieldException ex)
            {
                System.err.println("Class " + cls.getName() + " has no EXECUTOR field.");
            }
            catch (IllegalAccessException ex2)
            {
                System.err.println("Cannot access EXECUTOR field of class " + cls.getName());
            }
        }

        if (executors.isEmpty())
        {
            System.err.println("No executors found, nothing to test.");
            return;
        }

        // combine
        TestExecutor combined = TestExecutor.Combine("", executors);

        combined.execute().report();
    }



    public static String ExtractMethodName(Test t)
    {
        try
        {
            Method m = t.getClass().getDeclaredMethod("writeReplace");
            m.setAccessible(true);
            SerializedLambda sl = (SerializedLambda) m.invoke(t);

            String className = sl.getImplClass().replace('/', '.');
            int lastDot = className.lastIndexOf('.');
            if (lastDot != -1)
                className = className.substring(lastDot + 1);

            return className + "::" + sl.getImplMethodName();
        }
        catch (Exception ex)
        {
            return "[Unknown::lambda]";
        }
    }

}