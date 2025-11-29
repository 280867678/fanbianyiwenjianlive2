package com.google.android.exoplayer2.source.rtsp;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class RtspPlayResponse {

    /* renamed from: a */
    public final int f17816a;

    /* renamed from: b */
    public final RtspSessionTiming f17817b;

    /* renamed from: c */
    public final ImmutableList<RtspTrackTiming> f17818c;

    public RtspPlayResponse(int i, RtspSessionTiming rtspSessionTiming, List<RtspTrackTiming> list) {
        this.f17816a = i;
        this.f17817b = rtspSessionTiming;
        this.f17818c = ImmutableList.m18421a((Collection) list);
    }
}
