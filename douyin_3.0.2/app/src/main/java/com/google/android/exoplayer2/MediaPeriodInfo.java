package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;

/* renamed from: com.google.android.exoplayer2.p */
/* loaded from: classes.dex */
final class MediaPeriodInfo {

    /* renamed from: a */
    public final MediaSource.C2367a f15673a;

    /* renamed from: b */
    public final long f15674b;

    /* renamed from: c */
    public final long f15675c;

    /* renamed from: d */
    public final long f15676d;

    /* renamed from: e */
    public final long f15677e;

    /* renamed from: f */
    public final boolean f15678f;

    /* renamed from: g */
    public final boolean f15679g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaPeriodInfo(MediaSource.C2367a aVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this.f15673a = aVar;
        this.f15674b = j;
        this.f15675c = j2;
        this.f15676d = j3;
        this.f15677e = j4;
        this.f15678f = z;
        this.f15679g = z2;
    }

    /* renamed from: a */
    public MediaPeriodInfo m22305a(int i) {
        return new MediaPeriodInfo(this.f15673a.m21546a(i), this.f15674b, this.f15675c, this.f15676d, this.f15677e, this.f15678f, this.f15679g);
    }

    /* renamed from: a */
    public MediaPeriodInfo m22304a(long j) {
        return new MediaPeriodInfo(this.f15673a, j, this.f15675c, this.f15676d, this.f15677e, this.f15678f, this.f15679g);
    }
}
