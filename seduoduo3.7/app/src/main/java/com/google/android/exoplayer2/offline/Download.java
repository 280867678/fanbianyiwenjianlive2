package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Download {

    /* renamed from: a */
    public final DownloadRequest f16352a;

    /* renamed from: b */
    public final int f16353b;

    /* renamed from: c */
    public final long f16354c;

    /* renamed from: d */
    public final long f16355d;

    /* renamed from: e */
    public final long f16356e;

    /* renamed from: f */
    public final int f16357f;

    /* renamed from: g */
    public final int f16358g;

    /* renamed from: h */
    public final DownloadProgress f16359h;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FailureReason {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    public Download(DownloadRequest downloadRequest, int i, long j, long j2, long j3, int i2, int i3) {
        this(downloadRequest, i, j, j2, j3, i2, i3, new DownloadProgress());
    }

    /* renamed from: a */
    public long m28423a() {
        return this.f16359h.f16409a;
    }

    /* renamed from: b */
    public float m28422b() {
        return this.f16359h.f16410b;
    }

    /* renamed from: c */
    public boolean m28421c() {
        int i = this.f16353b;
        return i == 3 || i == 4;
    }

    public Download(DownloadRequest downloadRequest, int i, long j, long j2, long j3, int i2, int i3, DownloadProgress downloadProgress) {
        Assertions.m25717a(downloadProgress);
        boolean z = true;
        Assertions.m25714a((i3 == 0) == (i != 4));
        if (i2 != 0) {
            Assertions.m25714a((i == 2 || i == 0) ? false : z);
        }
        this.f16352a = downloadRequest;
        this.f16353b = i;
        this.f16354c = j;
        this.f16355d = j2;
        this.f16356e = j3;
        this.f16357f = i2;
        this.f16358g = i3;
        this.f16359h = downloadProgress;
    }
}
