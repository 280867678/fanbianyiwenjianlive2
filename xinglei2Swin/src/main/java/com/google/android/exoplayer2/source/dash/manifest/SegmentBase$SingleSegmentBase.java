package com.google.android.exoplayer2.source.dash.manifest;

public class SegmentBase$SingleSegmentBase extends SegmentBase {
    final long indexLength;
    final long indexStart;

    public SegmentBase$SingleSegmentBase(RangedUri rangedUri, long j, long j2, long j3, long j4) {
        super(rangedUri, j, j2);
        this.indexStart = j3;
        this.indexLength = j4;
    }

    public SegmentBase$SingleSegmentBase() {
        this(null, 1, 0, 0, 0);
    }

    public RangedUri getIndex() {
        long j = this.indexLength;
        return j <= 0 ? null : new RangedUri(null, this.indexStart, j);
    }
}
