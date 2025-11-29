package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.source.dash.manifest.SegmentBase.SegmentTimelineElement;
import com.google.android.exoplayer2.util.Util;
import java.util.List;

public abstract class SegmentBase$MultiSegmentBase extends SegmentBase {
    final long duration;
    final List<SegmentTimelineElement> segmentTimeline;
    final long startNumber;

    public abstract int getSegmentCount(long j);

    public abstract RangedUri getSegmentUrl(Representation representation, long j);

    public SegmentBase$MultiSegmentBase(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list) {
        super(rangedUri, j, j2);
        this.startNumber = j3;
        this.duration = j4;
        this.segmentTimeline = list;
    }

    public long getSegmentNum(long j, long j2) {
        long firstSegmentNum = getFirstSegmentNum();
        j2 = (long) getSegmentCount(j2);
        if (j2 == 0) {
            return firstSegmentNum;
        }
        if (this.segmentTimeline == null) {
            j = (j / ((this.duration * 1000000) / this.timescale)) + this.startNumber;
            if (j >= firstSegmentNum) {
                if (j2 == -1) {
                    firstSegmentNum = j;
                } else {
                    firstSegmentNum = Math.min(j, (firstSegmentNum + j2) - 1);
                }
            }
            return firstSegmentNum;
        }
        long j3 = (j2 + firstSegmentNum) - 1;
        j2 = firstSegmentNum;
        while (j2 <= j3) {
            long j4 = ((j3 - j2) / 2) + j2;
            long segmentTimeUs = getSegmentTimeUs(j4);
            if (segmentTimeUs < j) {
                j2 = j4 + 1;
            } else if (segmentTimeUs <= j) {
                return j4;
            } else {
                j3 = j4 - 1;
            }
        }
        if (j2 != firstSegmentNum) {
            j2 = j3;
        }
        return j2;
    }

    public final long getSegmentDurationUs(long j, long j2) {
        List list = this.segmentTimeline;
        if (list != null) {
            return (((SegmentTimelineElement) list.get((int) (j - this.startNumber))).duration * 1000000) / this.timescale;
        }
        int segmentCount = getSegmentCount(j2);
        j2 = (segmentCount == -1 || j != (getFirstSegmentNum() + ((long) segmentCount)) - 1) ? (this.duration * 1000000) / this.timescale : j2 - getSegmentTimeUs(j);
        return j2;
    }

    public final long getSegmentTimeUs(long j) {
        List list = this.segmentTimeline;
        if (list != null) {
            j = ((SegmentTimelineElement) list.get((int) (j - this.startNumber))).startTime - this.presentationTimeOffset;
        } else {
            j = (j - this.startNumber) * this.duration;
        }
        return Util.scaleLargeTimestamp(j, 1000000, this.timescale);
    }

    public long getFirstSegmentNum() {
        return this.startNumber;
    }

    public boolean isExplicit() {
        return this.segmentTimeline != null;
    }
}
