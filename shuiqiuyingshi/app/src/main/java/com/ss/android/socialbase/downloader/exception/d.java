package com.ss.android.socialbase.downloader.exception;

/* compiled from: DownloadOutOfSpaceException.java */
/* loaded from: classes6.dex */
public class d extends BaseException {

    /* renamed from: a  reason: collision with root package name */
    private final long f4658a;

    /* renamed from: b  reason: collision with root package name */
    private final long f4659b;

    public d(long j, long j2) {
        super(1006, String.format("space is not enough required space is : %s but available space is :%s", String.valueOf(j2), String.valueOf(j)));
        this.f4658a = j;
        this.f4659b = j2;
    }

    public long a() {
        return this.f4658a;
    }

    public long b() {
        return this.f4659b;
    }
}
