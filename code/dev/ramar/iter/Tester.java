package dev.ramar.iter;

import java.util.stream.Stream;
import java.util.*;

public class Tester
{
    public static void main(String... args)
    {
        /// examples iterable you want to use stream on
        Iterable<Integer> ints = Arrays.asList(new Integer[]
        {
            1, 2, 3, null, 4, 5, 6
        });

        ///                       v this brings it all back to your iterable
        Iterable<String> itered = StreamAssist.<String>Wrap(
        /// v and build your stream in here
            StreamAssist.<Integer>From(ints)
                .filter(item -> item != null)
                .map(item -> "A" + item)
        );

        /// and now you can interact with your stream like an Iterable!
        /// ** it is only one-shot. but it means you can do it :)
        for(String item : itered)
        {
            System.out.println(item);
        }
    }
}