package tencent.p308j5;

import tencent.p120d5.ConstantBitrateSeekMap;
import tencent.p741x4.MpegAudioUtil;

/* renamed from: tencent.j5.c */
/* loaded from: classes.dex */
public final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    public ConstantBitrateSeeker(long j, long j2, MpegAudioUtil.C6689a aVar) {
        super(j, j2, aVar.f24942f, aVar.f24939c);
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: b */
    public long mo7823b(long j) {
        return ConstantBitrateSeekMap.m9235c(j, this.f7248b, this.f7251e);
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: d */
    public long mo7822d() {
        return -1L;
    }
}
