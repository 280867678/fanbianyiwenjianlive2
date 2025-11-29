package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.source.dash.manifest.SegmentBase.SegmentTimelineElement;
import java.util.List;

public class SegmentBase$SegmentList extends SegmentBase$MultiSegmentBase {
    final List<RangedUri> mediaSegments;

    public boolean isExplicit() {
        return true;
    }

    public SegmentBase$SegmentList(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list, List<RangedUri> list2) {
        super(rangedUri, j, j2, j3, j4, list);
        this.mediaSegments = list2;
    }

    public RangedUri getSegmentUrl(Representation representation, long j) {
        return (RangedUri) this.mediaSegments.get((int) (j - this.startNumber));
    }

    public int getSegmentCount(long j) {
        return this.mediaSegments.size();
    }
}
