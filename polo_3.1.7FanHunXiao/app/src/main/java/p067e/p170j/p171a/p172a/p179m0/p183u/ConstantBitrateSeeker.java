package p067e.p170j.p171a.p172a.p179m0.p183u;

import p067e.p170j.p171a.p172a.p179m0.ConstantBitrateSeekMap;
import p067e.p170j.p171a.p172a.p179m0.MpegAudioHeader;
import p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor;

/* renamed from: e.j.a.a.m0.u.c */
/* loaded from: classes.dex */
public final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Mp3Extractor.AbstractC4423a {
    public ConstantBitrateSeeker(long j, long j2, MpegAudioHeader mVar) {
        super(j, j2, mVar.f13871f, mVar.f13868c);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8177a() {
        return -1L;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8175a(long j) {
        return m8306d(j);
    }
}
