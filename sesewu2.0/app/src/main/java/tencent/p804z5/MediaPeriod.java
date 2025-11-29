package tencent.p804z5;

import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.SeekParameters;
import tencent.p804z5.SequenceableLoader;

/* renamed from: tencent.z5.b0 */
/* loaded from: classes.dex */
public interface MediaPeriod extends SequenceableLoader {

    /* compiled from: MediaPeriod.java */
    /* renamed from: tencent.z5.b0$a */
    /* loaded from: classes.dex */
    public interface AbstractC7131a extends SequenceableLoader.AbstractC7160a<MediaPeriod> {
        /* renamed from: i */
        void mo213i(MediaPeriod b0Var);
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    boolean mo219b();

    /* renamed from: c */
    long mo218c(long j, SeekParameters w1Var);

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    long mo217d();

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    long mo216e();

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    boolean mo215f(long j);

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    void mo214h(long j);

    /* renamed from: l */
    long mo211l();

    /* renamed from: m */
    void mo210m(AbstractC7131a aVar, long j);

    /* renamed from: n */
    long mo209n(ExoTrackSelection[] gVarArr, boolean[] zArr, SampleStream[] l0VarArr, boolean[] zArr2, long j);

    /* renamed from: o */
    TrackGroupArray mo208o();

    /* renamed from: s */
    void mo207s();

    /* renamed from: t */
    void mo206t(long j, boolean z);

    /* renamed from: u */
    long mo205u(long j);
}
