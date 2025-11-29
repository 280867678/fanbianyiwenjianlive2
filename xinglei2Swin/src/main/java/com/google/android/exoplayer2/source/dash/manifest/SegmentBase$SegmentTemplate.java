package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.manifest.SegmentBase.SegmentTimelineElement;
import com.google.android.exoplayer2.util.Util;
import java.util.List;

public class SegmentBase$SegmentTemplate extends SegmentBase$MultiSegmentBase {
    final UrlTemplate initializationTemplate;
    final UrlTemplate mediaTemplate;

    public SegmentBase$SegmentTemplate(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list, UrlTemplate urlTemplate, UrlTemplate urlTemplate2) {
        super(rangedUri, j, j2, j3, j4, list);
        this.initializationTemplate = urlTemplate;
        this.mediaTemplate = urlTemplate2;
    }

    public RangedUri getInitialization(Representation representation) {
        UrlTemplate urlTemplate = this.initializationTemplate;
        if (urlTemplate == null) {
            return super.getInitialization(representation);
        }
        representation = representation.format;
        return new RangedUri(urlTemplate.buildUri(representation.id, 0, representation.bitrate, 0), 0, -1);
    }

    public RangedUri getSegmentUrl(Representation representation, long j) {
        long j2;
        List list = this.segmentTimeline;
        if (list != null) {
            j2 = ((SegmentTimelineElement) list.get((int) (j - r0.startNumber))).startTime;
        } else {
            j2 = (j - r0.startNumber) * r0.duration;
        }
        long j3 = j2;
        UrlTemplate urlTemplate = r0.mediaTemplate;
        Format format = representation.format;
        return new RangedUri(urlTemplate.buildUri(format.id, j, format.bitrate, j3), 0, -1);
    }

    public int getSegmentCount(long j) {
        List list = this.segmentTimeline;
        if (list != null) {
            return list.size();
        }
        return j != C.TIME_UNSET ? (int) Util.ceilDivide(j, (this.duration * 1000000) / this.timescale) : -1;
    }
}
