package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;

/* renamed from: com.google.android.exoplayer2.p */
/* loaded from: classes.dex */
final class MediaPeriodInfo {

    /* renamed from: a */
    public final MediaSource.C2729a f17699a;

    /* renamed from: b */
    public final long f17700b;

    /* renamed from: c */
    public final long f17701c;

    /* renamed from: d */
    public final long f17702d;

    /* renamed from: e */
    public final long f17703e;

    /* renamed from: f */
    public final boolean f17704f;

    /* renamed from: g */
    public final boolean f17705g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaPeriodInfo(MediaSource.C2729a aVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this.f17699a = aVar;
        this.f17700b = j;
        this.f17701c = j2;
        this.f17702d = j3;
        this.f17703e = j4;
        this.f17704f = z;
        this.f17705g = z2;
    }

    /* renamed from: a */
    public MediaPeriodInfo m24890a(int i) {
        return new MediaPeriodInfo(this.f17699a.m24131a(i), this.f17700b, this.f17701c, this.f17702d, this.f17703e, this.f17704f, this.f17705g);
    }

    /* renamed from: a */
    public MediaPeriodInfo m24889a(long j) {
        return new MediaPeriodInfo(this.f17699a, j, this.f17701c, this.f17702d, this.f17703e, this.f17704f, this.f17705g);
    }
}
