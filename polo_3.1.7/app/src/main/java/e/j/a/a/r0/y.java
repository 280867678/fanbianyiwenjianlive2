package e.j.a.a.r0;

import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.r0.e0;
import e.j.a.a.t0.f;
import java.io.IOException;

/* compiled from: MediaPeriod.java */
/* loaded from: classes.dex */
public interface y extends e0 {

    /* compiled from: MediaPeriod.java */
    /* loaded from: classes.dex */
    public interface a extends e0.a<y> {
        void a(y yVar);
    }

    long a(long j);

    long a(long j, e.j.a.a.e0 e0Var);

    long a(f[] fVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j);

    void a(long j, boolean z);

    void a(a aVar, long j);

    @Override // e.j.a.a.r0.e0
    long b();

    @Override // e.j.a.a.r0.e0
    boolean b(long j);

    void c() throws IOException;

    @Override // e.j.a.a.r0.e0
    void c(long j);

    long d();

    TrackGroupArray e();

    @Override // e.j.a.a.r0.e0
    long f();
}
