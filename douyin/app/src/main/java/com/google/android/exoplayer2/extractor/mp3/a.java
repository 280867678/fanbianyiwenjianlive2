package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.e0.k;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.b0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConstantBitrateSeeker.java */
/* loaded from: classes.dex */
public final class a implements Mp3Extractor.b {
    private static final int i = 8;

    /* renamed from: d  reason: collision with root package name */
    private final long f4743d;
    private final int e;
    private final long f;
    private final int g;
    private final long h;

    public a(long j, long j2, k kVar) {
        this.f4743d = j2;
        this.e = kVar.f4638c;
        this.g = kVar.f;
        if (j == -1) {
            this.f = -1L;
            this.h = C.f4435b;
            return;
        }
        this.f = j - j2;
        this.h = a(j);
    }

    @Override // com.google.android.exoplayer2.e0.m
    public boolean a() {
        return this.f != -1;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public m.a b(long j) {
        long j2 = this.f;
        if (j2 == -1) {
            return new m.a(new n(0L, this.f4743d));
        }
        int i2 = this.e;
        long b2 = b0.b((((this.g * j) / 8000000) / i2) * i2, 0L, j2 - i2);
        long j3 = this.f4743d + b2;
        long a2 = a(j3);
        n nVar = new n(a2, j3);
        if (a2 < j) {
            long j4 = this.f;
            int i3 = this.e;
            if (b2 != j4 - i3) {
                long j5 = j3 + i3;
                return new m.a(nVar, new n(a(j5), j5));
            }
        }
        return new m.a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.b
    public long a(long j) {
        return ((Math.max(0L, j - this.f4743d) * 1000000) * 8) / this.g;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public long b() {
        return this.h;
    }
}
