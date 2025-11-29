package com.ss.android.socialbase.downloader.exception;

/* compiled from: DownloadHttpException.java */
/* loaded from: classes6.dex */
public class b extends BaseException {

    /* renamed from: a  reason: collision with root package name */
    private final int f4657a;

    public b(int i, int i2, String str) {
        super(i, str);
        this.f4657a = i2;
    }

    public int a() {
        return this.f4657a;
    }
}
