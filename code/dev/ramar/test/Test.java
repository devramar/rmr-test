package dev.ramar.test;

import java.io.Serializable;

@FunctionalInterface
// GPT found trick: if we're serializable, then we can reflectively get
// the name of the method, so TestUtil.Build() works really cleanly
public interface Test extends Serializable
{
    public void run() throws AssertionError;
}