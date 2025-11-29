package com.ss.android.downloadlib.b;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ss.android.socialbase.downloader.a.a;

/* compiled from: AppLinkMonitor.java */
/* loaded from: classes6.dex */
public class e implements a.AbstractC0368a {

    /* renamed from: a  reason: collision with root package name */
    private long f4322a;

    @Override // com.ss.android.socialbase.downloader.a.a.AbstractC0368a
    public void c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppLinkMonitor.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static e f4325a = new e();
    }

    public static e a() {
        return a.f4325a;
    }

    private e() {
        this.f4322a = 0L;
        com.ss.android.socialbase.downloader.a.a.a().a(this);
    }

    @Override // com.ss.android.socialbase.downloader.a.a.AbstractC0368a
    public void b() {
        this.f4322a = System.currentTimeMillis();
    }

    public void a(final d dVar, final long j) {
        if (dVar == null) {
            return;
        }
        com.ss.android.downloadlib.d.a().a(new Runnable() { // from class: com.ss.android.downloadlib.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                if (!com.ss.android.socialbase.downloader.a.a.a().c() || System.currentTimeMillis() - e.this.f4322a <= j) {
                    dVar.a(true);
                } else {
                    dVar.a(false);
                }
            }
        }, j);
    }

    public void a(d dVar) {
        a(dVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void b(d dVar) {
        if (dVar == null) {
            return;
        }
        int i = 1200;
        int optInt = com.ss.android.downloadlib.addownload.j.i().optInt("check_an_result_delay", 1200);
        if (optInt > 0) {
            i = optInt;
        }
        a(dVar, i);
    }
}
