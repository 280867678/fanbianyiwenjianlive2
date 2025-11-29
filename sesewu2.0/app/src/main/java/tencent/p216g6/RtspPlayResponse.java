package tencent.p216g6;

import java.util.List;
import tencent.p092c9.ImmutableList;

/* renamed from: tencent.g6.w */
/* loaded from: classes.dex */
public final class RtspPlayResponse {

    /* renamed from: a */
    public final RtspSessionTiming f9851a;

    /* renamed from: b */
    public final ImmutableList<RtspTrackTiming> f9852b;

    public RtspPlayResponse(int i, RtspSessionTiming yVar, List<RtspTrackTiming> list) {
        this.f9851a = yVar;
        this.f9852b = ImmutableList.m9427r(list);
    }
}
