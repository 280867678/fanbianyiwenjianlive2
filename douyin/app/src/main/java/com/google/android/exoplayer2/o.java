package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.s;

/* compiled from: MediaPeriodInfo.java */
/* loaded from: classes.dex */
final class o {

    /* renamed from: a  reason: collision with root package name */
    public final s.a f4988a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4989b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4990c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4991d;
    public final long e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(s.a aVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this.f4988a = aVar;
        this.f4989b = j;
        this.f4990c = j2;
        this.f4991d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
    }

    public o a(int i) {
        return new o(this.f4988a.a(i), this.f4989b, this.f4990c, this.f4991d, this.e, this.f, this.g);
    }

    public o a(long j) {
        return new o(this.f4988a, j, this.f4990c, this.f4991d, this.e, this.f, this.g);
    }
}
