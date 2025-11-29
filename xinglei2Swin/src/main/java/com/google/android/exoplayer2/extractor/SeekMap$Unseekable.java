package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.SeekMap.SeekPoints;

public final class SeekMap$Unseekable implements SeekMap {
    private final long durationUs;
    private final SeekPoints startSeekPoints;

    public boolean isSeekable() {
        return false;
    }

    public SeekMap$Unseekable(long j) {
        this(j, 0);
    }

    public SeekMap$Unseekable(long j, long j2) {
        this.durationUs = j;
        this.startSeekPoints = new SeekPoints(j2 == 0 ? SeekPoint.START : new SeekPoint(0, j2));
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public SeekPoints getSeekPoints(long j) {
        return this.startSeekPoints;
    }
}
