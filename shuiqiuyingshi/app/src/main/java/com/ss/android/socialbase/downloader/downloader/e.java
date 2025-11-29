package com.ss.android.socialbase.downloader.downloader;

import android.os.SystemClock;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

/* compiled from: DownloadResponseHandler.java */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: b */
    private static String f4642b = "ResponseHandler";
    private long A;
    private long B;
    private long C;
    private long D;
    private final DownloadInfo c;
    private final String d;
    private final com.ss.android.socialbase.downloader.model.b e;
    private final com.ss.android.socialbase.downloader.network.i f;
    private j g;
    private com.ss.android.socialbase.downloader.impls.k h;
    private t i;
    private com.ss.android.socialbase.downloader.model.e j;
    private BaseException k;
    private volatile boolean l;
    private volatile boolean m;
    private final com.ss.android.socialbase.downloader.h.f n;
    private long o;
    private long p;
    private volatile long q;
    private volatile long r;
    private final boolean s;
    private final com.ss.android.socialbase.downloader.g.a t;
    private final com.ss.android.socialbase.downloader.a.a u;
    private final boolean v;
    private final long w;
    private final long x;
    private final boolean y;
    private boolean z;

    /* renamed from: a */
    boolean f4643a = false;
    private volatile long E = 0;
    private volatile long F = 0;

    private boolean b(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public e(DownloadInfo downloadInfo, String str, com.ss.android.socialbase.downloader.network.i iVar, com.ss.android.socialbase.downloader.model.b bVar, com.ss.android.socialbase.downloader.h.f fVar) {
        boolean z = false;
        this.c = downloadInfo;
        this.d = str;
        j x = c.x();
        this.g = x;
        if (x instanceof com.ss.android.socialbase.downloader.impls.d) {
            com.ss.android.socialbase.downloader.impls.d dVar = (com.ss.android.socialbase.downloader.impls.d) x;
            this.h = dVar.a();
            this.i = dVar.f();
        }
        this.f = iVar;
        this.e = bVar;
        this.n = fVar;
        long n = bVar.n();
        this.o = n;
        this.p = n;
        if (bVar.d()) {
            this.r = bVar.q();
        } else {
            this.r = bVar.c(false);
        }
        this.q = bVar.p();
        this.u = com.ss.android.socialbase.downloader.a.a.a();
        com.ss.android.socialbase.downloader.g.a a2 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId());
        this.t = a2;
        boolean z2 = a2.a("sync_strategy", 0) == 1;
        this.v = z2;
        if (z2) {
            this.w = Math.max(a2.a("sync_interval_ms_fg", 5000), 500L);
            this.x = Math.max(a2.a("sync_interval_ms_bg", 1000), 500L);
        } else {
            this.w = 0L;
            this.x = 0L;
        }
        this.y = a2.b("monitor_rw") == 1 ? true : z;
        this.s = com.ss.android.socialbase.downloader.i.a.a(65536);
    }

    public long a() {
        return this.o;
    }

    private boolean f() {
        return this.l || this.m;
    }

    public void b() {
        if (this.l) {
            return;
        }
        this.l = true;
        g();
    }

    public void c() {
        if (this.m) {
            return;
        }
        synchronized (this.n) {
            this.m = true;
        }
        g();
    }

    private void g() {
        ExecutorService l;
        if (this.f == null || (l = c.l()) == null) {
            return;
        }
        l.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.e.1
            {
                e.this = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.this.f.d();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void a(long j, long j2, long j3) {
        this.o = j;
        this.p = j;
        this.q = j2;
        this.r = j3;
    }

    public void a(long j, long j2) {
        this.q = j;
        this.r = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0481 A[Catch: all -> 0x04dd, TRY_LEAVE, TryCatch #27 {all -> 0x04dd, blocks: (B:164:0x02e3, B:165:0x02ea, B:191:0x0363, B:193:0x0369, B:195:0x036c, B:222:0x0458, B:223:0x045a, B:126:0x0461, B:128:0x0481, B:157:0x04d1, B:159:0x04d7, B:160:0x04da, B:161:0x04dc), top: B:8:0x002b, inners: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04d7 A[Catch: all -> 0x04dd, TryCatch #27 {all -> 0x04dd, blocks: (B:164:0x02e3, B:165:0x02ea, B:191:0x0363, B:193:0x0369, B:195:0x036c, B:222:0x0458, B:223:0x045a, B:126:0x0461, B:128:0x0481, B:157:0x04d1, B:159:0x04d7, B:160:0x04da, B:161:0x04dc), top: B:8:0x002b, inners: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e3 A[Catch: all -> 0x04dd, TRY_ENTER, TryCatch #27 {all -> 0x04dd, blocks: (B:164:0x02e3, B:165:0x02ea, B:191:0x0363, B:193:0x0369, B:195:0x036c, B:222:0x0458, B:223:0x045a, B:126:0x0461, B:128:0x0481, B:157:0x04d1, B:159:0x04d7, B:160:0x04da, B:161:0x04dc), top: B:8:0x002b, inners: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0363 A[Catch: all -> 0x04dd, TRY_ENTER, TryCatch #27 {all -> 0x04dd, blocks: (B:164:0x02e3, B:165:0x02ea, B:191:0x0363, B:193:0x0369, B:195:0x036c, B:222:0x0458, B:223:0x045a, B:126:0x0461, B:128:0x0481, B:157:0x04d1, B:159:0x04d7, B:160:0x04da, B:161:0x04dc), top: B:8:0x002b, inners: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03eb  */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() throws BaseException {
        long j;
        long j2;
        boolean z;
        char c;
        com.ss.android.socialbase.downloader.e.b bVar;
        com.ss.android.socialbase.downloader.g.a aVar;
        DownloadInfo downloadInfo;
        String str;
        com.ss.android.socialbase.downloader.network.i iVar;
        boolean z2;
        boolean z3;
        boolean z4;
        com.ss.android.socialbase.downloader.network.i iVar2;
        String str2;
        DownloadInfo downloadInfo2;
        com.ss.android.socialbase.downloader.g.a aVar2;
        char c2;
        int i;
        InputStream a2;
        long j3;
        long j4;
        long currentTimeMillis;
        long j5;
        long j6;
        if (f() || this.e == null) {
            return;
        }
        long a3 = com.ss.android.socialbase.downloader.i.f.a(this.f);
        if (a3 == 0) {
            throw new com.ss.android.socialbase.downloader.exception.f(1004, "the content-length is 0");
        }
        int l = this.e.l();
        long nanoTime = System.nanoTime();
        boolean z5 = this.y;
        boolean z6 = this.f instanceof com.ss.android.socialbase.downloader.network.a;
        int i2 = 1;
        try {
            try {
                try {
                    DownloadInfo downloadInfo3 = this.c;
                    i = -1;
                    com.ss.android.socialbase.downloader.model.e a4 = com.ss.android.socialbase.downloader.i.f.a(downloadInfo3, downloadInfo3.getTempPath(), this.c.getTempName(), this.t.a("flush_buffer_size_byte", -1));
                    this.j = a4;
                    try {
                        a4.a(this.o);
                        a2 = this.f.a();
                    } catch (IOException e) {
                        throw new BaseException(1054, e);
                    }
                } catch (Throwable th) {
                    com.ss.android.socialbase.downloader.network.i iVar3 = this.f;
                    if (iVar3 != null) {
                        iVar3.d();
                    }
                    if (bVar != null) {
                        bVar.b();
                    }
                    try {
                        if (this.s) {
                            synchronized (this.n) {
                                if (!this.m) {
                                    a(this.h);
                                    if (this.j != null) {
                                        h();
                                    }
                                }
                            }
                        } else {
                            a(this.h);
                            if (this.j != null) {
                                h();
                            }
                        }
                        Closeable[] closeableArr = new Closeable[l];
                        closeableArr[c] = this.j;
                        com.ss.android.socialbase.downloader.i.f.a(closeableArr);
                        this.D = System.nanoTime() - nanoTime;
                        com.ss.android.socialbase.downloader.d.a.a(this.t, this.c, this.d, this.f, this.l, this.m, this.k, this.o - this.p, this.D, z, this.A, this.B, this.C, null);
                        throw th;
                    } catch (Throwable th2) {
                        Closeable[] closeableArr2 = new Closeable[l];
                        closeableArr2[c] = this.j;
                        com.ss.android.socialbase.downloader.i.f.a(closeableArr2);
                        throw th2;
                    }
                }
            } catch (BaseException e2) {
                e = e2;
                bVar = null;
                com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: BaseException e = " + e);
                if (this.t.a("ignore_base_ex_on_stop_status")) {
                }
                if (com.ss.android.socialbase.downloader.c.a.a()) {
                }
                this.k = e;
                throw e;
            } catch (Throwable th3) {
                th = th3;
                bVar = null;
                if (z6) {
                }
                com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: e = " + th);
                if (f()) {
                }
            }
        } catch (BaseException e3) {
            e = e3;
            z = z5;
            bVar = null;
            com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: BaseException e = " + e);
            if (this.t.a("ignore_base_ex_on_stop_status")) {
            }
            if (com.ss.android.socialbase.downloader.c.a.a()) {
            }
            this.k = e;
            throw e;
        } catch (Throwable th4) {
            th = th4;
            j = a3;
            j2 = l;
            z = z5;
            bVar = null;
            if (z6) {
            }
            com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: e = " + th);
            if (f()) {
            }
        }
        if (a2 == null) {
            throw new BaseException(1042, new IOException("inputStream is null"));
        }
        this.c.updateRealStartDownloadTime();
        bVar = a(a2);
        try {
            this.c.setIsRwConcurrent(this.z);
            this.f4643a = this.c.getOpenLimitSpeed();
            long j7 = com.ss.android.socialbase.downloader.constants.e.d;
            j3 = com.ss.android.socialbase.downloader.constants.e.e;
            j4 = j7 / (1000 / j3);
            currentTimeMillis = System.currentTimeMillis();
            j5 = 0;
            j6 = 0;
            l = l;
        } catch (BaseException e4) {
            e = e4;
            z = z5;
        } catch (Throwable th5) {
            th = th5;
            j = a3;
            j2 = l;
            z = z5;
        }
        while (!f()) {
            z = z5;
            if (z) {
                try {
                    try {
                        j5 = System.nanoTime();
                    } catch (Throwable th6) {
                        th = th6;
                        j = a3;
                        j2 = l;
                        if (z6) {
                        }
                        com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: e = " + th);
                        if (f()) {
                        }
                    }
                } catch (BaseException e5) {
                    e = e5;
                    com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: BaseException e = " + e);
                    if (this.t.a("ignore_base_ex_on_stop_status") || !f()) {
                        if (com.ss.android.socialbase.downloader.c.a.a()) {
                            e.printStackTrace();
                        }
                        this.k = e;
                        throw e;
                    }
                    com.ss.android.socialbase.downloader.network.i iVar4 = this.f;
                    if (iVar4 != null) {
                        iVar4.d();
                    }
                    if (bVar != null) {
                        bVar.b();
                    }
                    try {
                        if (this.s) {
                            synchronized (this.n) {
                                if (!this.m) {
                                    a(this.h);
                                    if (this.j != null) {
                                        h();
                                    }
                                }
                            }
                        } else {
                            a(this.h);
                            if (this.j != null) {
                                h();
                            }
                        }
                        Closeable[] closeableArr3 = new Closeable[l];
                        closeableArr3[c] = this.j;
                        com.ss.android.socialbase.downloader.i.f.a(closeableArr3);
                        this.D = System.nanoTime() - nanoTime;
                        aVar2 = this.t;
                        downloadInfo2 = this.c;
                        str2 = this.d;
                        iVar2 = this.f;
                        z4 = this.l;
                        z3 = this.m;
                        com.ss.android.socialbase.downloader.d.a.a(aVar2, downloadInfo2, str2, iVar2, z4, z3, this.k, this.o - this.p, this.D, z, this.A, this.B, this.C, null);
                    } catch (Throwable th7) {
                        Closeable[] closeableArr4 = new Closeable[l];
                        closeableArr4[c] = this.j;
                        com.ss.android.socialbase.downloader.i.f.a(closeableArr4);
                        throw th7;
                    }
                }
            }
            com.ss.android.socialbase.downloader.f.a a5 = bVar.a();
            if (z) {
                this.A += System.nanoTime() - j5;
            }
            int i3 = a5.c;
            if (i3 == i) {
                j = a3;
                j2 = l;
            } else {
                if (!this.c.isIgnoreDataVerify()) {
                    j2 = l;
                    try {
                        if (this.r > this.o - this.p) {
                            j = a3;
                            try {
                                if (this.r < (this.o - this.p) + i3) {
                                    i3 = (int) (this.r - (this.o - this.p));
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                if (z6) {
                                    ((com.ss.android.socialbase.downloader.network.a) this.f).a(th);
                                }
                                com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: e = " + th);
                                if (f()) {
                                    com.ss.android.socialbase.downloader.network.i iVar5 = this.f;
                                    if (iVar5 != null) {
                                        iVar5.d();
                                    }
                                    if (bVar != null) {
                                        bVar.b();
                                    }
                                    try {
                                        if (this.s) {
                                            synchronized (this.n) {
                                                if (!this.m) {
                                                    a(this.h);
                                                    if (this.j != null) {
                                                        h();
                                                    }
                                                }
                                            }
                                        } else {
                                            a(this.h);
                                            if (this.j != null) {
                                                h();
                                            }
                                        }
                                        Closeable[] closeableArr5 = new Closeable[l];
                                        closeableArr5[c] = this.j;
                                        com.ss.android.socialbase.downloader.i.f.a(closeableArr5);
                                        this.D = System.nanoTime() - nanoTime;
                                        aVar2 = this.t;
                                        downloadInfo2 = this.c;
                                        str2 = this.d;
                                        iVar2 = this.f;
                                        z4 = this.l;
                                        z3 = this.m;
                                        com.ss.android.socialbase.downloader.d.a.a(aVar2, downloadInfo2, str2, iVar2, z4, z3, this.k, this.o - this.p, this.D, z, this.A, this.B, this.C, null);
                                    } catch (Throwable th9) {
                                        Closeable[] closeableArr6 = new Closeable[l];
                                        closeableArr6[c] = this.j;
                                        com.ss.android.socialbase.downloader.i.f.a(closeableArr6);
                                        throw th9;
                                    }
                                }
                                if (com.ss.android.socialbase.downloader.c.a.a()) {
                                    th.printStackTrace();
                                }
                                try {
                                    com.ss.android.socialbase.downloader.i.f.a(th, "ResponseHandler");
                                    com.ss.android.socialbase.downloader.network.i iVar6 = this.f;
                                    if (iVar6 != null) {
                                        iVar6.d();
                                    }
                                    if (bVar != null) {
                                        bVar.b();
                                    }
                                    try {
                                        if (this.s) {
                                            synchronized (this.n) {
                                                if (!this.m) {
                                                    a(this.h);
                                                    if (this.j != null) {
                                                        h();
                                                    }
                                                }
                                            }
                                        } else {
                                            a(this.h);
                                            if (this.j != null) {
                                                h();
                                            }
                                        }
                                        Closeable[] closeableArr7 = new Closeable[l];
                                        closeableArr7[c] = this.j;
                                        com.ss.android.socialbase.downloader.i.f.a(closeableArr7);
                                        this.D = System.nanoTime() - nanoTime;
                                        aVar = this.t;
                                        downloadInfo = this.c;
                                        str = this.d;
                                        iVar = this.f;
                                        z2 = this.l;
                                        c2 = l;
                                        com.ss.android.socialbase.downloader.d.a.a(aVar, downloadInfo, str, iVar, z2, this.m, this.k, this.o - this.p, this.D, z, this.A, this.B, this.C, null);
                                        if (!this.c.isIgnoreDataVerify()) {
                                        }
                                    } catch (Throwable th10) {
                                        Closeable[] closeableArr8 = new Closeable[l];
                                        closeableArr8[c] = this.j;
                                        com.ss.android.socialbase.downloader.i.f.a(closeableArr8);
                                        throw th10;
                                    }
                                } catch (BaseException e6) {
                                    this.k = e6;
                                    throw e6;
                                }
                            }
                        } else {
                            j = a3;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        j = a3;
                    }
                } else {
                    j = a3;
                    j2 = l;
                }
                if (z) {
                    j5 = System.nanoTime();
                }
                this.j.a(a5.f4663a, 0, i3);
                if (z) {
                    this.B += System.nanoTime() - j5;
                }
                bVar.a(a5);
                long j8 = i3;
                this.o += j8;
                j6 += j8;
                synchronized (this.n) {
                    try {
                        if (!this.s) {
                            boolean b2 = this.n.b(j8);
                            a(this.h);
                            a(b2);
                        } else if (!this.m) {
                            boolean b3 = this.n.b(j8);
                            a(this.h);
                            a(b3);
                        }
                    } finally {
                        th = th;
                        while (true) {
                            try {
                                break;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        }
                    }
                }
                if (!this.c.isDownloadWithWifiValid()) {
                    throw new com.ss.android.socialbase.downloader.exception.c();
                }
                if (!this.c.isPauseReserveWithWifiValid()) {
                    throw new com.ss.android.socialbase.downloader.exception.e();
                }
                if (this.c.isIgnoreDataVerify() || this.r < 0 || this.r > this.o - this.p) {
                    try {
                        if (this.f4643a && j6 > j4) {
                            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                            if (currentTimeMillis2 < j3) {
                                try {
                                    Thread.sleep(j3 - currentTimeMillis2);
                                } catch (InterruptedException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            currentTimeMillis = System.currentTimeMillis();
                            j6 = 0;
                        }
                        z5 = z;
                        a3 = j;
                        l = j2;
                        i = -1;
                        i2 = 1;
                    } catch (BaseException e8) {
                        e = e8;
                        com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: BaseException e = " + e);
                        if (this.t.a("ignore_base_ex_on_stop_status")) {
                        }
                        if (com.ss.android.socialbase.downloader.c.a.a()) {
                        }
                        this.k = e;
                        throw e;
                    } catch (Throwable th13) {
                        th = th13;
                        if (z6) {
                        }
                        com.ss.android.socialbase.downloader.c.a.d(f4642b, "handleResponse: e = " + th);
                        if (f()) {
                        }
                    }
                }
            }
            com.ss.android.socialbase.downloader.network.i iVar7 = this.f;
            if (iVar7 != null) {
                iVar7.d();
            }
            if (bVar != null) {
                bVar.b();
            }
            try {
                if (this.s) {
                    synchronized (this.n) {
                        if (!this.m) {
                            a(this.h);
                            if (this.j != null) {
                                h();
                            }
                        }
                    }
                } else {
                    a(this.h);
                    if (this.j != null) {
                        h();
                    }
                }
                com.ss.android.socialbase.downloader.i.f.a(this.j);
                this.D = System.nanoTime() - nanoTime;
                aVar = this.t;
                downloadInfo = this.c;
                str = this.d;
                iVar = this.f;
                c = 0;
                z2 = this.l;
                c2 = 1;
                com.ss.android.socialbase.downloader.d.a.a(aVar, downloadInfo, str, iVar, z2, this.m, this.k, this.o - this.p, this.D, z, this.A, this.B, this.C, null);
                if (!this.c.isIgnoreDataVerify()) {
                    return;
                }
                long j9 = this.o - this.p;
                if (j9 < 0 || this.r < 0 || this.r == j9) {
                    return;
                }
                Object[] objArr = new Object[7];
                objArr[c] = Long.valueOf(j9);
                objArr[c2] = Long.valueOf(j);
                objArr[2] = Long.valueOf(this.r);
                objArr[3] = Long.valueOf(j2);
                objArr[4] = Long.valueOf(this.q);
                objArr[5] = Long.valueOf(this.o);
                objArr[6] = Long.valueOf(this.p);
                throw new BaseException(1051, String.format("handle data length[%d] != content length[%d] downloadChunkContentLen[%d], range[%d, %d) , current offset[%d] , handle start from %d", objArr));
            } catch (Throwable th14) {
                com.ss.android.socialbase.downloader.i.f.a(this.j);
                throw th14;
            }
        }
        com.ss.android.socialbase.downloader.network.i iVar8 = this.f;
        if (iVar8 != null) {
            iVar8.d();
        }
        if (bVar != null) {
            bVar.b();
        }
        try {
            if (this.s) {
                synchronized (this.n) {
                    if (!this.m) {
                        a(this.h);
                        if (this.j != null) {
                            h();
                        }
                    }
                }
            } else {
                a(this.h);
                if (this.j != null) {
                    h();
                }
            }
            Closeable[] closeableArr9 = new Closeable[i2];
            closeableArr9[0] = this.j;
            com.ss.android.socialbase.downloader.i.f.a(closeableArr9);
            this.D = System.nanoTime() - nanoTime;
            aVar2 = this.t;
            downloadInfo2 = this.c;
            str2 = this.d;
            iVar2 = this.f;
            z4 = this.l;
            z = z5;
            z3 = this.m;
            com.ss.android.socialbase.downloader.d.a.a(aVar2, downloadInfo2, str2, iVar2, z4, z3, this.k, this.o - this.p, this.D, z, this.A, this.B, this.C, null);
        } catch (Throwable th15) {
            Closeable[] closeableArr10 = new Closeable[i2];
            closeableArr10[0] = this.j;
            com.ss.android.socialbase.downloader.i.f.a(closeableArr10);
            throw th15;
        }
    }

    private com.ss.android.socialbase.downloader.e.b a(InputStream inputStream) {
        int H = c.H();
        if (this.t.a("rw_concurrent", 0) == 1 && this.c.getChunkCount() == 1 && this.c.getTotalBytes() > 20971520) {
            try {
                com.ss.android.socialbase.downloader.e.a aVar = new com.ss.android.socialbase.downloader.e.a(inputStream, H, this.t.a("rw_concurrent_max_buffer_count", 4));
                this.z = true;
                return aVar;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        com.ss.android.socialbase.downloader.e.c cVar = new com.ss.android.socialbase.downloader.e.c(inputStream, H);
        this.z = false;
        return cVar;
    }

    private void a(boolean z) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - this.F;
        if (this.v) {
            if (j <= (this.u.b() ? this.w : this.x)) {
                return;
            }
            h();
            this.F = uptimeMillis;
            return;
        }
        long j2 = this.o - this.E;
        if (!z && !b(j2, j)) {
            return;
        }
        h();
        this.F = uptimeMillis;
    }

    public long e() {
        return this.E;
    }

    private void h() {
        boolean z;
        long nanoTime = this.y ? System.nanoTime() : 0L;
        boolean z2 = false;
        try {
            this.j.a();
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        if (z) {
            this.c.updateRealDownloadTime(true);
            if (this.c.getChunkCount() > 1) {
                z2 = true;
            }
            m a2 = com.ss.android.socialbase.downloader.impls.l.a(com.ss.android.socialbase.downloader.i.f.b());
            if (z2) {
                a(this.i);
                if (a2 != null) {
                    a2.c(this.c);
                } else {
                    this.i.a(this.c.getId(), this.c.getCurBytes());
                }
            } else if (a2 != null) {
                a2.c(this.c);
            } else {
                this.i.a(this.e.k(), this.o);
            }
            this.E = this.o;
        }
        if (this.y) {
            this.C += System.nanoTime() - nanoTime;
        }
    }

    private void a(j jVar) {
        com.ss.android.socialbase.downloader.model.b bVar;
        com.ss.android.socialbase.downloader.model.b bVar2;
        if (jVar == null) {
            return;
        }
        m mVar = null;
        boolean z = jVar instanceof com.ss.android.socialbase.downloader.b.e;
        if (z && (mVar = com.ss.android.socialbase.downloader.impls.l.a(com.ss.android.socialbase.downloader.i.f.b())) == null) {
            return;
        }
        m mVar2 = mVar;
        if (this.e.d()) {
            bVar = this.e.e();
        } else {
            bVar = this.e;
        }
        com.ss.android.socialbase.downloader.model.b bVar3 = bVar;
        if (bVar3 != null) {
            bVar3.b(this.o);
            if (z && mVar2 != null) {
                mVar2.a(bVar3.k(), bVar3.s(), bVar3.b(), this.o);
                bVar2 = bVar3;
            } else {
                bVar2 = bVar3;
                jVar.a(bVar3.k(), bVar3.s(), bVar3.b(), this.o);
            }
            if (!bVar2.h()) {
                return;
            }
            boolean z2 = false;
            if (bVar2.i()) {
                long j = bVar2.j();
                if (j > this.o) {
                    if (z && mVar2 != null) {
                        mVar2.a(bVar2.k(), bVar2.b(), j);
                    } else {
                        jVar.a(bVar2.k(), bVar2.b(), j);
                    }
                    z2 = true;
                }
            }
            if (z2) {
                return;
            }
            if (z && mVar2 != null) {
                mVar2.a(bVar2.k(), bVar2.b(), this.o);
            } else {
                jVar.a(bVar2.k(), bVar2.b(), this.o);
            }
        } else if (!this.e.d()) {
        } else {
            if (z && mVar2 != null) {
                mVar2.a(this.e.k(), this.e.s(), this.o);
            } else {
                jVar.a(this.e.k(), this.e.s(), this.o);
            }
        }
    }
}
