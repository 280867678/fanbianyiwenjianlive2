package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Collections;
import java.util.List;

public final class HlsMediaPlaylist extends HlsPlaylist {
    public static final int PLAYLIST_TYPE_EVENT = 2;
    public static final int PLAYLIST_TYPE_UNKNOWN = 0;
    public static final int PLAYLIST_TYPE_VOD = 1;
    public final int discontinuitySequence;
    public final DrmInitData drmInitData;
    public final long durationUs;
    public final boolean hasDiscontinuitySequence;
    public final boolean hasEndTag;
    public final boolean hasIndependentSegmentsTag;
    public final boolean hasProgramDateTime;
    public final long mediaSequence;
    public final int playlistType;
    public final List<HlsMediaPlaylist$Segment> segments;
    public final long startOffsetUs;
    public final long startTimeUs;
    public final long targetDurationUs;
    public final int version;

    public HlsMediaPlaylist copy(List<RenditionKey> list) {
        return this;
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List<HlsMediaPlaylist$Segment> list2) {
        long j5;
        String str2 = str;
        List<String> list3 = list;
        super(str, list);
        this.playlistType = i;
        this.startTimeUs = j2;
        this.hasDiscontinuitySequence = z;
        this.discontinuitySequence = i2;
        this.mediaSequence = j3;
        this.version = i3;
        this.targetDurationUs = j4;
        this.hasIndependentSegmentsTag = z2;
        this.hasEndTag = z3;
        this.hasProgramDateTime = z4;
        this.drmInitData = drmInitData;
        this.segments = Collections.unmodifiableList(list2);
        if (list2.isEmpty()) {
            r0.durationUs = 0;
        } else {
            HlsMediaPlaylist$Segment hlsMediaPlaylist$Segment = (HlsMediaPlaylist$Segment) list2.get(list2.size() - 1);
            r0.durationUs = hlsMediaPlaylist$Segment.relativeStartTimeUs + hlsMediaPlaylist$Segment.durationUs;
        }
        if (j == C.TIME_UNSET) {
            j5 = C.TIME_UNSET;
        } else if (j >= 0) {
            j5 = j;
        } else {
            j5 = r0.durationUs + j;
        }
        r0.startOffsetUs = j5;
    }

    public boolean isNewerThan(HlsMediaPlaylist hlsMediaPlaylist) {
        boolean z = true;
        if (hlsMediaPlaylist != null) {
            long j = this.mediaSequence;
            long j2 = hlsMediaPlaylist.mediaSequence;
            if (j <= j2) {
                if (j < j2) {
                    return false;
                }
                int size = this.segments.size();
                int size2 = hlsMediaPlaylist.segments.size();
                if (size <= size2) {
                    if (size != size2 || !this.hasEndTag || hlsMediaPlaylist.hasEndTag != null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    public long getEndTimeUs() {
        return this.startTimeUs + this.durationUs;
    }

    public HlsMediaPlaylist copyWith(long j, int i) {
        return new HlsMediaPlaylist(this.playlistType, this.baseUri, this.tags, this.startOffsetUs, j, true, i, this.mediaSequence, this.version, this.targetDurationUs, this.hasIndependentSegmentsTag, this.hasEndTag, this.hasProgramDateTime, this.drmInitData, this.segments);
    }

    public HlsMediaPlaylist copyWithEndTag() {
        if (this.hasEndTag) {
            return r0;
        }
        HlsMediaPlaylist hlsMediaPlaylist = r2;
        HlsMediaPlaylist hlsMediaPlaylist2 = new HlsMediaPlaylist(r0.playlistType, r0.baseUri, r0.tags, r0.startOffsetUs, r0.startTimeUs, r0.hasDiscontinuitySequence, r0.discontinuitySequence, r0.mediaSequence, r0.version, r0.targetDurationUs, r0.hasIndependentSegmentsTag, true, r0.hasProgramDateTime, r0.drmInitData, r0.segments);
        return hlsMediaPlaylist;
    }
}
