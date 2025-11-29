package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.y;
import com.google.android.exoplayer2.trackselection.f;
import java.io.IOException;

/* compiled from: MediaPeriod.java */
/* loaded from: classes.dex */
public interface r extends y {

    /* compiled from: MediaPeriod.java */
    /* loaded from: classes.dex */
    public interface a extends y.a<r> {
        void a(r rVar);
    }

    long a(long j);

    long a(long j, com.google.android.exoplayer2.y yVar);

    long a(f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j);

    void a(long j, boolean z);

    void a(a aVar, long j);

    @Override // com.google.android.exoplayer2.source.y
    long b();

    @Override // com.google.android.exoplayer2.source.y
    boolean b(long j);

    void c() throws IOException;

    @Override // com.google.android.exoplayer2.source.y
    void c(long j);

    long d();

    TrackGroupArray e();

    @Override // com.google.android.exoplayer2.source.y
    long f();
}
