package com.ss.android.socialbase.downloader.network;

import android.net.Uri;
import android.os.Handler;
import java.net.InetAddress;
import java.util.List;

/* compiled from: DownloadDnsManager.java */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final com.ss.android.socialbase.downloader.i.h<String, b> f4857a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f4858b;
    private final Handler c;

    /* compiled from: DownloadDnsManager.java */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str, List<InetAddress> list);
    }

    /* compiled from: DownloadDnsManager.java */
    /* renamed from: com.ss.android.socialbase.downloader.network.c$c  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    private static class C0395c {

        /* renamed from: a  reason: collision with root package name */
        private static final c f4865a = new c();
    }

    private c() {
        this.f4857a = new com.ss.android.socialbase.downloader.i.h<>(4, 16, false);
        this.f4858b = new Handler(com.ss.android.socialbase.downloader.network.a.b.a());
        this.c = new Handler(com.ss.android.socialbase.downloader.h.e.a());
    }

    public static c a() {
        return C0395c.f4865a;
    }

    public void a(final String str, final a aVar, final long j) {
        this.f4858b.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.network.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.b(str, aVar, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
        r10 = r2.f4863a;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #2 {all -> 0x0095, blocks: (B:2:0x0000, B:3:0x000a, B:7:0x0016, B:10:0x0034, B:14:0x003a, B:16:0x0052, B:20:0x0063, B:23:0x0078, B:26:0x007f, B:27:0x0087, B:29:0x008e, B:33:0x0085, B:34:0x0069, B:35:0x006d, B:4:0x000b, B:5:0x0013, B:18:0x0058), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(final String str, final a aVar, long j) {
        final b bVar;
        f u;
        try {
            String host = Uri.parse(str).getHost();
            synchronized (this.f4857a) {
                bVar = this.f4857a.get(host);
            }
            if (bVar != null) {
                if (System.currentTimeMillis() - bVar.f4864b < com.ss.android.socialbase.downloader.g.a.c().a("dns_expire_min", 10) * 60 * 1000) {
                    if (aVar == null) {
                        return;
                    }
                    aVar.a(str, bVar.f4863a);
                    return;
                }
            }
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.network.c.2
                @Override // java.lang.Runnable
                public void run() {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        String str2 = str;
                        b bVar2 = bVar;
                        aVar2.a(str2, bVar2 == null ? null : bVar2.f4863a);
                    }
                }
            };
            this.c.postDelayed(runnable, j);
            List<InetAddress> list = null;
            if (com.ss.android.socialbase.downloader.g.a.c().a("use_host_dns", 1) == 1 && (u = com.ss.android.socialbase.downloader.downloader.c.u()) != null) {
                list = u.a(host);
            }
            if (list == null || list.isEmpty()) {
                list = com.ss.android.socialbase.downloader.downloader.c.v().a(host);
            }
            if (list != null && !list.isEmpty()) {
                a(host, list);
                this.c.removeCallbacks(runnable);
                if (aVar != null) {
                    return;
                }
                aVar.a(str, list);
                return;
            }
            this.c.removeCallbacks(runnable);
            if (aVar != null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(String str, List<InetAddress> list) {
        synchronized (this.f4857a) {
            b bVar = this.f4857a.get(str);
            if (bVar == null) {
                bVar = new b();
                this.f4857a.put(str, bVar);
            }
            bVar.f4863a = list;
            bVar.f4864b = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadDnsManager.java */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        List<InetAddress> f4863a;

        /* renamed from: b  reason: collision with root package name */
        long f4864b;

        private b() {
        }
    }
}
