package com.ss.android.socialbase.downloader.impls;

/* compiled from: DownloadProxy.java */
/* loaded from: classes6.dex */
public class l {

    /* renamed from: a */
    private static volatile com.ss.android.socialbase.downloader.downloader.m f4806a;

    /* renamed from: b */
    private static volatile com.ss.android.socialbase.downloader.downloader.m f4807b;

    public static com.ss.android.socialbase.downloader.downloader.m a(boolean z) {
        if (z && com.ss.android.socialbase.downloader.downloader.c.S()) {
            if (f4807b == null) {
                synchronized (l.class) {
                    if (f4807b == null) {
                        f4807b = com.ss.android.socialbase.downloader.downloader.c.T().b();
                    }
                }
            }
            return f4807b;
        }
        if (f4806a == null) {
            synchronized (l.class) {
                if (f4806a == null) {
                    f4806a = new p();
                }
            }
        }
        return f4806a;
    }
}
