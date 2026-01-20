package com.hartwig.hmftools.esvee.assembly;

import java.util.concurrent.atomic.AtomicLong;

public final class AssemblyStats
{
    private static final AtomicLong INVALID_MATCH_SEQUENCE = new AtomicLong();

    private AssemblyStats() {}

    public static void incrementInvalidMatchSequence()
    {
        INVALID_MATCH_SEQUENCE.incrementAndGet();
    }

    public static long invalidMatchSequenceCount()
    {
        return INVALID_MATCH_SEQUENCE.get();
    }
}
