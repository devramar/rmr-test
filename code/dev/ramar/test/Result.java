package dev.ramar.test;


public class Result
{

    public static Result Exception(Exception ex)
    {
        Result res = new Result(true);
        res.exception = ex;
        return res;
    }

    public static Result Asserted(AssertionError err)
    {
        Result res = new Result(true);
        res.error = err;
        return res;
    }

    public static Result Success()
    {
        return new Result(false);
    }    


    public Result()
    {}
    public Result(boolean failure)
    {
        this.failed = failure;
    }


    public Boolean failed = null;

    public Exception exception;
    public AssertionError error;



    public String explain()
    {
        if( !this.failed )
            return "SUCCESS";

        if( this.error != null )
            return "FAILED(ASSERT): " + exception.getMessage();

        if( this.exception != null )
            return "FAILED(EXCEPT): " + exception.getMessage();

        return "UNKNOWN?";
    }
}