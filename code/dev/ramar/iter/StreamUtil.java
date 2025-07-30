package dev.ramar.iter;

import java.util.stream.*;
    
/// General helper class for making common streams
public class StreamUtil
{



    public static IntStream RangedFor(int offset, int max, int increment)
    {
        int startdex = offset / increment;
        // 0 -> max
        // these are "increment * the value"
        return IntStream.range(startdex, max)
                .map(i -> offset + i * increment)
                .filter(i -> i < max)
        ;
    }
}