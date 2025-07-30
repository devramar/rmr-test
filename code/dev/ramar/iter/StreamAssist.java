package dev.ramar.iter;

import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java.util.LinkedList;

/// OK. little utility here so:
/// you have an iterable (common for me)
/// you want to perform lazy operations on the sequence
/// you want to turn it back into an iterable (certain niceties like for-loop)
/// you get the picture
public class StreamAssist
{

    public static <V> Stream<V> From(Iterable<V> iter)
    {
        if( iter != null )
            return StreamSupport.stream(iter.spliterator(), false);

        // this is just a random object, im not really trying to
        // make things optimal
        return Stream.empty();
    } 

    public static <V> Iterable<V> Wrap(Stream<V> stream)
    {
        // holy shit (didnt know *this* was possible)
        // and like it makes so much sense too lmao.. it implements the interface! :^)
        return stream::iterator;
    }

}