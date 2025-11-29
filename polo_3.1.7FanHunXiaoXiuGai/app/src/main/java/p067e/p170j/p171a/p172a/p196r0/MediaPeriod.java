package p067e.p170j.p171a.p172a.p196r0;

import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p196r0.SequenceableLoader;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;

/* renamed from: e.j.a.a.r0.y */
/* loaded from: classes.dex */
public interface MediaPeriod extends SequenceableLoader {

    /* compiled from: MediaPeriod.java */
    /* renamed from: e.j.a.a.r0.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC4573a extends SequenceableLoader.AbstractC4494a<MediaPeriod> {
        /* renamed from: a */
        void mo7016a(MediaPeriod yVar);
    }

    /* renamed from: a */
    long mo7028a(long j);

    /* renamed from: a */
    long mo7027a(long j, SeekParameters e0Var);

    /* renamed from: a */
    long mo7024a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j);

    /* renamed from: a */
    void mo7026a(long j, boolean z);

    /* renamed from: a */
    void mo7025a(AbstractC4573a aVar, long j);

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    long mo7023b();

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    boolean mo7022b(long j);

    /* renamed from: c */
    void mo7021c() throws IOException;

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    void mo7020c(long j);

    /* renamed from: d */
    long mo7019d();

    /* renamed from: e */
    TrackGroupArray mo7018e();

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    long mo7017f();
}
