# ITER

Ramar's Stream <-> Iterable package

really simple library for being able to lazy-convert streams and iterables to each other, which is REALLY useful for 
broader utility for streams.

common usage:
some class has a `List<?>` but only has getter for `Iterable<?>`, want to perform `Stream`-like filtering on results,
so I'll:
```java
StreamAssist.From(/*<the call>*/)
    .map(item -> operation(item))
    .forEach(item -> doSomething(item))
;
```
and although you usually can just `Stream::iterator` instead of `StreamAssist::Wrap`, past me thought itd be nice 
to be verbose sometimes, but i find myself not following that metric a lot of the times and do see its redundancy.

## Building / JRunner

This project is a JRunner project. if you wanna build it, you can't right now! gotta manually do it ;)