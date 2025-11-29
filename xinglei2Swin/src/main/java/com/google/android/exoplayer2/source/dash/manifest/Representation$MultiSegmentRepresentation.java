package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import java.util.List;

public class Representation$MultiSegmentRepresentation extends Representation implements DashSegmentIndex {
    private final SegmentBase$MultiSegmentBase segmentBase;

    public String getCacheKey() {
        return null;
    }

    public DashSegmentIndex getIndex() {
        return this;
    }

    public RangedUri getIndexUri() {
        return null;
    }

    public Representation$MultiSegmentRepresentation(String str, long j, Format format, String str2, SegmentBase$MultiSegmentBase segmentBase$MultiSegmentBase, List<Descriptor> list) {
        super(str, j, format, str2, segmentBase$MultiSegmentBase, list, null);
        this.segmentBase = segmentBase$MultiSegmentBase;
    }

    public RangedUri getSegmentUrl(long j) {
        return this.segmentBase.getSegmentUrl(this, j);
    }

    public long getSegmentNum(long j, long j2) {
        return this.segmentBase.getSegmentNum(j, j2);
    }

    public long getTimeUs(long j) {
        return this.segmentBase.getSegmentTimeUs(j);
    }

    public long getDurationUs(long j, long j2) {
        return this.segmentBase.getSegmentDurationUs(j, j2);
    }

    public long getFirstSegmentNum() {
        return this.segmentBase.getFirstSegmentNum();
    }

    public int getSegmentCount(long j) {
        return this.segmentBase.getSegmentCount(j);
    }

    public boolean isExplicit() {
        return this.segmentBase.isExplicit();
    }
}
