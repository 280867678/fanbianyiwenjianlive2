package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.trackselection.e;
import java.io.IOException;

/* compiled from: MediaPeriod.java */
/* loaded from: classes.dex */
public interface i extends o {

    /* compiled from: MediaPeriod.java */
    /* loaded from: classes.dex */
    public interface a extends o.a<i> {
        void a(i iVar);
    }

    long a(long j);

    long a(long j, a0 a0Var);

    long a(e[] eVarArr, boolean[] zArr, n[] nVarArr, boolean[] zArr2, long j);

    void a(long j, boolean z);

    void a(a aVar, long j);

    @Override // com.google.android.exoplayer2.source.o
    long b();

    @Override // com.google.android.exoplayer2.source.o
    boolean b(long j);

    void c() throws IOException;

    @Override // com.google.android.exoplayer2.source.o
    void c(long j);

    long d();

    TrackGroupArray e();

    @Override // com.google.android.exoplayer2.source.o
    long f();
}
