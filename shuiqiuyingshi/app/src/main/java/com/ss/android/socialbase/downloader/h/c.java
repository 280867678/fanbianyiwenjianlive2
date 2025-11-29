package com.ss.android.socialbase.downloader.h;

import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.depend.q;
import com.ss.android.socialbase.downloader.depend.r;
import com.ss.android.socialbase.downloader.depend.w;
import com.ss.android.socialbase.downloader.depend.x;
import com.ss.android.socialbase.downloader.downloader.j;
import com.ss.android.socialbase.downloader.downloader.s;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.f.k;
import com.ss.android.socialbase.downloader.f.n;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.b;
import com.ss.android.socialbase.downloader.network.i;
import com.ss.android.socialbase.downloader.network.l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONObject;

/* compiled from: DownloadRunnable.java */
/* loaded from: classes6.dex */
public class c implements f, Runnable {

    /* renamed from: a */
    private static final String f4693a = "c";
    private r A;
    private String E;
    private long G;
    private long H;
    private final com.ss.android.socialbase.downloader.g.a I;

    /* renamed from: b */
    private Future f4694b;
    private final DownloadTask c;
    private AtomicInteger e;
    private volatile com.ss.android.socialbase.downloader.downloader.e g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private final AtomicBoolean m;
    private final j o;
    private DownloadInfo p;
    private com.ss.android.socialbase.downloader.downloader.h q;
    private final com.ss.android.socialbase.downloader.downloader.h r;
    private com.ss.android.socialbase.downloader.downloader.g s;
    private final com.ss.android.socialbase.downloader.downloader.g t;
    private s u;
    private final com.ss.android.socialbase.downloader.downloader.f v;
    private volatile BaseException w;
    private i x;
    private com.ss.android.socialbase.downloader.network.g y;
    private w z;
    private volatile boolean d = false;
    private final ArrayList<b> f = new ArrayList<>();
    private volatile com.ss.android.socialbase.downloader.constants.h n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_NONE;
    private volatile int B = 5;
    private boolean C = false;
    private boolean D = false;
    private boolean F = false;
    private int J = 0;
    private volatile k K = null;

    private boolean K() {
        return false;
    }

    public c(DownloadTask downloadTask, Handler handler) {
        this.c = downloadTask;
        if (downloadTask != null) {
            this.p = downloadTask.getDownloadInfo();
            this.q = downloadTask.getChunkStrategy();
            this.s = downloadTask.getChunkAdjustCalculator();
            this.z = downloadTask.getForbiddenHandler();
            this.A = downloadTask.getDiskSpaceHandler();
            this.u = a(downloadTask);
            this.I = com.ss.android.socialbase.downloader.g.a.a(this.p.getId());
        } else {
            this.I = com.ss.android.socialbase.downloader.g.a.c();
        }
        h();
        this.o = com.ss.android.socialbase.downloader.downloader.c.x();
        this.r = com.ss.android.socialbase.downloader.downloader.c.I();
        this.t = com.ss.android.socialbase.downloader.downloader.c.K();
        this.v = new com.ss.android.socialbase.downloader.downloader.f(downloadTask, handler);
        this.m = new AtomicBoolean(true);
    }

    private void h() {
        DownloadInfo downloadInfo = this.p;
        if (downloadInfo == null) {
            return;
        }
        int retryCount = downloadInfo.getRetryCount() - this.p.getCurRetryTime();
        if (retryCount < 0) {
            retryCount = 0;
        }
        AtomicInteger atomicInteger = this.e;
        if (atomicInteger == null) {
            this.e = new AtomicInteger(retryCount);
        } else {
            atomicInteger.set(retryCount);
        }
    }

    public void a() {
        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE;
        if (this.K != null) {
            this.K.b();
        }
        if (this.g != null) {
            this.g.b();
        }
        if (this.K == null && this.g == null) {
            s();
            this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE;
            p();
        }
        try {
            Iterator it = ((ArrayList) this.f.clone()).iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void b() {
        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED;
        if (this.K != null) {
            this.K.a();
        }
        if (this.g != null) {
            this.g.c();
        }
        if (this.K == null && this.g == null) {
            s();
            this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED;
            p();
        }
        I();
    }

    public DownloadTask c() {
        return this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x005c, code lost:
        if (r9 <= 0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a(long j, List<com.ss.android.socialbase.downloader.model.b> list) {
        int i;
        int a2;
        if (C()) {
            if (!this.i) {
                com.ss.android.socialbase.downloader.downloader.h hVar = this.q;
                if (hVar != null) {
                    a2 = hVar.a(j);
                } else {
                    a2 = this.r.a(j);
                }
                l b2 = com.ss.android.socialbase.downloader.network.k.a().b();
                com.ss.android.socialbase.downloader.c.a.b(f4693a, String.format("NetworkQuality is : %s", b2.name()));
                this.p.setNetworkQuality(b2.name());
                com.ss.android.socialbase.downloader.downloader.g gVar = this.s;
                if (gVar != null) {
                    i = gVar.a(a2, b2);
                } else {
                    i = this.t.a(a2, b2);
                }
            } else if (list != null) {
                i = list.size();
            } else {
                i = this.p.getChunkCount();
            }
        }
        i = 1;
        if (com.ss.android.socialbase.downloader.c.a.a()) {
            com.ss.android.socialbase.downloader.c.a.b(f4693a, String.format("chunk count : %s for %s contentLen:%s", String.valueOf(i), this.p.getName(), String.valueOf(j)));
        }
        return i;
    }

    private boolean i() {
        int status = this.p.getStatus();
        if (status == 1 || this.p.canSkipStatusHandler()) {
            return true;
        }
        if (status == -2 || status == -4) {
            return false;
        }
        b(new BaseException(1000, "The download Task can't start, because its status is not prepare:" + status));
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x00f3, code lost:
        if (r9.I.a("fix_file_exist_update_download_info") != false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab A[Catch: all -> 0x00e8, TryCatch #6 {all -> 0x00e8, blocks: (B:34:0x00a7, B:36:0x00ab, B:38:0x00af, B:60:0x00e7), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j() throws com.ss.android.socialbase.downloader.exception.a {
        Throwable th;
        com.ss.android.socialbase.downloader.exception.a e;
        DownloadTask downloadTask;
        boolean z = false;
        boolean z2 = true;
        try {
            try {
                try {
                    int id = this.p.getId();
                    if (this.o != null) {
                        if (com.ss.android.socialbase.downloader.i.a.a(2048)) {
                            this.o.e();
                        }
                        DownloadInfo b2 = this.o.b(id);
                        if (b2 != null && !b2.isNewTask()) {
                            String savePath = this.p.getSavePath();
                            String md5 = this.p.getMd5();
                            this.p.copyFromCacheData(b2, true);
                            boolean z3 = com.ss.android.socialbase.downloader.i.a.a(4096) && b2 != this.p;
                            try {
                                if (savePath.equals(b2.getSavePath()) && com.ss.android.socialbase.downloader.i.f.a(b2, false, md5)) {
                                    try {
                                        throw new com.ss.android.socialbase.downloader.exception.a(b2.getName());
                                    } catch (com.ss.android.socialbase.downloader.exception.a e2) {
                                        throw e2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z = z3;
                                        downloadTask = this.c;
                                        if (downloadTask != null) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                } else if (com.ss.android.socialbase.downloader.downloader.c.a(b2) != id) {
                                    try {
                                        this.o.f(id);
                                    } catch (SQLiteException e3) {
                                        e3.printStackTrace();
                                    }
                                } else {
                                    z2 = z3;
                                }
                            } catch (com.ss.android.socialbase.downloader.exception.a e4) {
                                e = e4;
                                throw e;
                            } catch (Throwable th3) {
                                th = th3;
                                z = z3;
                                z2 = false;
                                downloadTask = this.c;
                                if (downloadTask != null) {
                                    com.ss.android.socialbase.downloader.d.a.a(downloadTask.getMonitorDepend(), this.p, new BaseException(1003, com.ss.android.socialbase.downloader.i.f.b(th, "checkTaskCache")), this.p.getStatus());
                                }
                                if (!z) {
                                }
                            }
                        }
                        this.p.reset();
                    } else {
                        z2 = false;
                    }
                    try {
                        h();
                    } catch (com.ss.android.socialbase.downloader.exception.a e5) {
                        e = e5;
                        throw e;
                    } catch (Throwable th4) {
                        th = th4;
                        z = z2;
                        z2 = false;
                        downloadTask = this.c;
                        if (downloadTask != null && this.p != null) {
                            com.ss.android.socialbase.downloader.d.a.a(downloadTask.getMonitorDepend(), this.p, new BaseException(1003, com.ss.android.socialbase.downloader.i.f.b(th, "checkTaskCache")), this.p.getStatus());
                        }
                        if (!z) {
                            return;
                        }
                        if (!z2 || this.I.a("fix_file_exist_update_download_info")) {
                            this.o.a(this.p);
                        }
                    }
                } catch (Throwable th5) {
                    if (0 != 0) {
                        if (1 != 0) {
                            try {
                            } catch (SQLiteException e6) {
                                e6.printStackTrace();
                            }
                        }
                        this.o.a(this.p);
                    }
                    throw th5;
                }
            } catch (com.ss.android.socialbase.downloader.exception.a e7) {
                e = e7;
            } catch (Throwable th6) {
                th = th6;
            }
            if (!z2) {
                return;
            }
            this.o.a(this.p);
        } catch (SQLiteException e8) {
            e8.printStackTrace();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.ss.android.socialbase.downloader.downloader.c.a(this.c, 3);
        try {
            com.ss.android.socialbase.downloader.network.b.a().b();
            k();
            com.ss.android.socialbase.downloader.network.b.a().c();
            com.ss.android.socialbase.downloader.downloader.c.b(this.c, 3);
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.network.b.a().c();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058 A[LOOP:0: B:26:0x0058->B:41:0x0058, LOOP_START] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void k() {
        Process.setThreadPriority(10);
        try {
            DownloadInfo downloadInfo = this.p;
            if (downloadInfo != null && this.H > 0) {
                downloadInfo.increaseDownloadPrepareTime(System.currentTimeMillis() - this.H);
            }
        } catch (Throwable unused) {
        }
        try {
            IDownloadInterceptor interceptor = this.c.getInterceptor();
            if (interceptor != null) {
                if (interceptor.intercepte()) {
                    this.v.e();
                    return;
                }
            }
        } finally {
            if (i()) {
            }
        }
        if (i()) {
            x monitorDepend = this.c.getMonitorDepend();
            DownloadInfo downloadInfo2 = this.p;
            BaseException baseException = new BaseException(1003, "task status is invalid");
            DownloadInfo downloadInfo3 = this.p;
            com.ss.android.socialbase.downloader.d.a.a(monitorDepend, downloadInfo2, baseException, downloadInfo3 != null ? downloadInfo3.getStatus() : 0);
            return;
        }
        while (true) {
            l();
            if (!this.C) {
                return;
            }
            if (this.B > 0) {
                this.B--;
            } else if (this.p.getCurBytes() != this.p.getTotalBytes()) {
                com.ss.android.socialbase.downloader.c.a.b(f4693a, this.p.getErrorBytesLog());
                this.v.a(new com.ss.android.socialbase.downloader.exception.f(AnalyticsListener.EVENT_RENDERED_FIRST_FRAME, "current bytes is not equals to total bytes, bytes invalid retry status is : " + this.p.getByteInvalidRetryStatus()));
                return;
            } else if (this.p.getCurBytes() <= 0) {
                com.ss.android.socialbase.downloader.c.a.b(f4693a, this.p.getErrorBytesLog());
                this.v.a(new com.ss.android.socialbase.downloader.exception.f(AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET, "curBytes is 0, bytes invalid retry status is : " + this.p.getByteInvalidRetryStatus()));
                return;
            } else if (this.p.getTotalBytes() <= 0) {
                com.ss.android.socialbase.downloader.c.a.b(f4693a, this.p.getErrorBytesLog());
                this.v.a(new com.ss.android.socialbase.downloader.exception.f(1044, "TotalBytes is 0, bytes invalid retry status is : " + this.p.getByteInvalidRetryStatus()));
                return;
            }
        }
    }

    private void l() {
        boolean z;
        List<com.ss.android.socialbase.downloader.model.b> c;
        try {
            this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_NONE;
            this.p.updateStartDownloadTime();
            this.p.resetRealStartDownloadTime();
            long currentTimeMillis = System.currentTimeMillis();
            this.p.setFirstSpeedTime(-1L);
            try {
                j();
                z = false;
            } catch (com.ss.android.socialbase.downloader.exception.a e) {
                String str = f4693a;
                com.ss.android.socialbase.downloader.c.a.b(str, "file exist " + e.a());
                this.E = e.a();
                z = true;
            }
            if (!this.C) {
                this.v.b();
            }
            this.C = false;
            if (v()) {
                return;
            }
            if (!TextUtils.isEmpty(this.E) && z) {
                if (this.p.isExpiredRedownload()) {
                    this.F = com.ss.android.socialbase.downloader.i.f.d(this.p);
                }
                if (!this.F) {
                    m();
                    return;
                }
            }
            while (!v()) {
                try {
                    try {
                        try {
                            F();
                            B();
                            E();
                            c = this.o.c(this.p.getId());
                            G();
                        } catch (com.ss.android.socialbase.downloader.exception.i e2) {
                            String str2 = f4693a;
                            com.ss.android.socialbase.downloader.c.a.d(str2, "downloadInner: retry throwable for " + e2.a());
                            if (this.n != com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE) {
                                AtomicInteger atomicInteger = this.e;
                                if (atomicInteger != null && atomicInteger.get() > 0) {
                                    this.p.updateCurRetryTime(this.e.decrementAndGet());
                                    this.p.setStatus(5);
                                } else if (this.e == null) {
                                    b(new BaseException(1043, "retry for Throwable, but retain retry time is NULL, last error is" + e2.a()));
                                } else if (this.p.trySwitchToNextBackupUrl()) {
                                    this.p.setStatus(5);
                                    this.e.set(this.p.getRetryCount());
                                    this.p.updateCurRetryTime(this.e.get());
                                } else {
                                    b(new BaseException(1018, String.format("retry for Throwable, but retry Time %s all used, last error is %s", String.valueOf(this.p.getRetryCount()), e2.a())));
                                }
                                s();
                            }
                        }
                    } catch (com.ss.android.socialbase.downloader.exception.a unused) {
                        m();
                    }
                } catch (BaseException e3) {
                    String str3 = f4693a;
                    com.ss.android.socialbase.downloader.c.a.d(str3, "downloadInner: baseException = " + e3);
                    if (this.n != com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE) {
                        if (e3.getErrorCode() != 1025 && e3.getErrorCode() != 1009) {
                            if (a(e3)) {
                                if (com.ss.android.socialbase.downloader.i.f.a(e3)) {
                                    H();
                                }
                                if (a(e3, 0L) == com.ss.android.socialbase.downloader.exception.h.RETURN) {
                                    s();
                                    return;
                                }
                                s();
                            } else {
                                b(e3);
                            }
                        }
                        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_RIGHT_NOW;
                        s();
                        return;
                    }
                }
                if (n()) {
                    com.ss.android.socialbase.downloader.c.a.c(f4693a, "downloadSegments return");
                    s();
                    return;
                }
                String connectionUrl = this.p.getConnectionUrl();
                if (v()) {
                    s();
                    return;
                }
                long e4 = this.i ? com.ss.android.socialbase.downloader.i.f.e(this.p) : 0L;
                com.ss.android.socialbase.downloader.model.b a2 = a(this.p, e4);
                List<com.ss.android.socialbase.downloader.model.c> a3 = a(a2);
                com.ss.android.socialbase.downloader.i.f.a(a3, this.p);
                com.ss.android.socialbase.downloader.i.f.b(a3, this.p);
                this.p.setPreconnectLevel(0);
                long currentTimeMillis2 = System.currentTimeMillis();
                try {
                    a(connectionUrl, a3, e4);
                    this.p.increaseAllConnectTime(System.currentTimeMillis() - currentTimeMillis2);
                    if (v()) {
                        s();
                        return;
                    }
                    long totalBytes = this.p.getTotalBytes();
                    a(totalBytes);
                    int a4 = a(totalBytes, c);
                    if (v()) {
                        s();
                        return;
                    } else if (a4 <= 0) {
                        throw new BaseException((int) AnalyticsListener.EVENT_DRM_SESSION_MANAGER_ERROR, "chunkCount is 0");
                    } else {
                        boolean z2 = a4 == 1;
                        this.h = z2;
                        if (z2) {
                            if (this.x == null) {
                                try {
                                    currentTimeMillis2 = System.currentTimeMillis();
                                    a(connectionUrl, a3);
                                    this.p.increaseAllConnectTime(System.currentTimeMillis() - currentTimeMillis2);
                                } finally {
                                }
                            }
                            if (v()) {
                                s();
                                return;
                            }
                            this.p.setFirstSpeedTime(System.currentTimeMillis() - currentTimeMillis);
                            o();
                            a(a2, connectionUrl, this.x);
                        } else {
                            if (!this.p.isNeedReuseFirstConnection()) {
                                r();
                            }
                            if (v()) {
                                s();
                                return;
                            }
                            o();
                            this.p.setFirstSpeedTime(System.currentTimeMillis() - currentTimeMillis);
                            if (this.i) {
                                a(a4, c);
                            } else {
                                a(totalBytes, a4);
                            }
                        }
                        s();
                        return;
                    }
                } finally {
                }
            }
        } finally {
            p();
        }
    }

    private void m() {
        com.ss.android.socialbase.downloader.c.a.b(f4693a, "finishWithFileExist");
        if (com.ss.android.socialbase.downloader.g.a.c().b("fix_end_for_file_exist_error", true)) {
            if (this.E.equals(this.p.getName())) {
                this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_RIGHT_NOW;
            } else {
                this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_FOR_FILE_EXIST;
            }
        } else if (this.E.equals(this.p.getTargetFilePath())) {
            this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_RIGHT_NOW;
        } else {
            this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_FOR_FILE_EXIST;
        }
    }

    private boolean n() throws BaseException, InterruptedException {
        if (!this.p.isExpiredRedownload() && this.p.getChunkCount() == 1 && this.p.getThrottleNetSpeed() <= 0) {
            JSONObject d = com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).d("segment_config");
            List<com.ss.android.socialbase.downloader.f.i> n = this.o.n(this.p.getId());
            if (this.p.getCurBytes() > 0) {
                if (n == null || n.isEmpty()) {
                    return false;
                }
                if (d == null) {
                    d = new JSONObject();
                }
            }
            if (d == null) {
                return false;
            }
            this.K = new k(this.p, n.a(d), this);
            if (v()) {
                com.ss.android.socialbase.downloader.c.a.c(f4693a, "downloadSegments: is stopped by user");
                if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED) {
                    this.K.a();
                } else {
                    this.K.b();
                }
                return true;
            }
            return this.K.a(n);
        }
        return false;
    }

    private void o() {
        if (com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).a("reset_retain_retry_times", 0) != 1 || this.J >= 3) {
            return;
        }
        this.e.set(this.p.isBackUpUrlUsed() ? this.p.getBackUpUrlRetryCount() : this.p.getRetryCount());
        this.J++;
    }

    private void a(String str, List<com.ss.android.socialbase.downloader.model.c> list, long j) throws BaseException, com.ss.android.socialbase.downloader.exception.i {
        b(str, list, j);
        com.ss.android.socialbase.downloader.network.g gVar = this.y;
        if (gVar != null) {
            try {
                a(str, gVar, j);
            } catch (Throwable unused) {
                this.D = true;
            }
        }
        if (this.y == null || this.D) {
            a(str, list);
            a(str, this.x, j);
        }
    }

    private void p() {
        boolean z;
        boolean z2;
        String str = f4693a;
        com.ss.android.socialbase.downloader.c.a.b(str, "endDownloadRunnable::runStatus=" + this.n);
        int i = 0;
        boolean z3 = (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE || this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED) ? false : true;
        try {
            z = w();
            z2 = false;
        } catch (Exception e) {
            if (e instanceof BaseException) {
                this.v.a((BaseException) e);
            } else {
                this.v.a(new BaseException(1046, e));
            }
            z = true;
            z2 = true;
        }
        if (z || z2) {
            this.m.set(false);
            if (!z3) {
                return;
            }
            try {
                com.ss.android.socialbase.downloader.impls.a C = com.ss.android.socialbase.downloader.downloader.c.C();
                if (C == null) {
                    return;
                }
                C.a(this);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                x monitorDepend = this.c.getMonitorDepend();
                DownloadInfo downloadInfo = this.p;
                BaseException baseException = new BaseException(1014, com.ss.android.socialbase.downloader.i.f.b(th, "removeDownloadRunnable"));
                DownloadInfo downloadInfo2 = this.p;
                if (downloadInfo2 != null) {
                    i = downloadInfo2.getStatus();
                }
                com.ss.android.socialbase.downloader.d.a.a(monitorDepend, downloadInfo, baseException, i);
                return;
            }
        }
        this.C = true;
        com.ss.android.socialbase.downloader.c.a.b(f4693a, "jump to restart");
    }

    private void b(String str, List<com.ss.android.socialbase.downloader.model.c> list, long j) throws BaseException, com.ss.android.socialbase.downloader.exception.i {
        com.ss.android.socialbase.downloader.network.a.c a2;
        boolean z = true;
        if (this.p.getChunkCount() == 1 && (a2 = com.ss.android.socialbase.downloader.network.a.a.a().a(str, list)) != null) {
            this.y = a2;
            this.p.setPreconnectLevel(1);
        }
        if (this.y != null || this.D || !this.p.isHeadConnectionAvailable()) {
            return;
        }
        try {
            int b2 = this.I.b("net_lib_strategy");
            if (this.I.a("monitor_download_connect", 0) <= 0) {
                z = false;
            }
            this.y = com.ss.android.socialbase.downloader.downloader.c.a(str, list, b2, z, this.p);
        } catch (Throwable th) {
            this.p.setHeadConnectionException(com.ss.android.socialbase.downloader.i.f.j(th));
        }
    }

    private void a(String str, List<com.ss.android.socialbase.downloader.model.c> list) throws BaseException, com.ss.android.socialbase.downloader.exception.i {
        i iVar;
        if (this.x != null) {
            return;
        }
        com.ss.android.socialbase.downloader.network.a.d dVar = null;
        if (this.p.getChunkCount() == 1) {
            dVar = com.ss.android.socialbase.downloader.network.a.a.a().b(str, list);
        }
        try {
            if (dVar != null) {
                a(this.x);
                this.p.setPreconnectLevel(2);
                this.x = dVar;
            } else {
                try {
                    iVar = com.ss.android.socialbase.downloader.downloader.c.a(this.p.isNeedDefaultHttpServiceBackUp(), this.p.getMaxBytes(), str, null, list, this.I.b("net_lib_strategy"), this.I.a("monitor_download_connect", 0) > 0, this.p);
                    this.x = iVar;
                } catch (BaseException e) {
                    throw e;
                } catch (Throwable th) {
                    if (this.p.isExpiredRedownload() && com.ss.android.socialbase.downloader.i.f.g(th) && com.ss.android.socialbase.downloader.i.f.c(list)) {
                        com.ss.android.socialbase.downloader.c.a.b(f4693a, "dcache=execepiton responseCode=304 lastModified not changed, use local file.. old cacheControl=" + this.p.getCacheControl());
                        long i = com.ss.android.socialbase.downloader.i.f.i(this.p.getCacheControl());
                        if (i <= 0) {
                            i = com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).a("default_304_max_age", 300);
                        }
                        this.p.setCacheExpiredTime(System.currentTimeMillis() + (i * 1000));
                        throw new com.ss.android.socialbase.downloader.exception.a(this.E);
                    }
                    if (com.ss.android.socialbase.downloader.i.f.f(th)) {
                        a("", "http code 416");
                    } else if (com.ss.android.socialbase.downloader.i.f.e(th)) {
                        a("", "http code 412");
                    } else {
                        com.ss.android.socialbase.downloader.i.f.a(th, "CreateFirstConnection");
                    }
                    iVar = this.x;
                }
                a(iVar);
            }
            if (this.x == null) {
                throw new BaseException((int) AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, new IOException("download can't continue, firstConnection is null"));
            }
        } catch (Throwable th2) {
            a(this.x);
            throw th2;
        }
    }

    private void q() {
        com.ss.android.socialbase.downloader.network.g gVar = this.y;
        if (gVar != null) {
            gVar.c();
            this.y = null;
        }
    }

    private void r() {
        i iVar = this.x;
        if (iVar != null) {
            iVar.d();
            this.x = null;
        }
    }

    private void s() {
        q();
        r();
    }

    public static com.ss.android.socialbase.downloader.model.b a(DownloadInfo downloadInfo, long j) {
        return new b.a(downloadInfo.getId()).a(-1).a(0L).e(j).b(j).c(0L).d(downloadInfo.getTotalBytes() - j).a();
    }

    private List<com.ss.android.socialbase.downloader.model.c> a(com.ss.android.socialbase.downloader.model.b bVar) {
        List<com.ss.android.socialbase.downloader.model.c> a2 = com.ss.android.socialbase.downloader.i.f.a(this.p.getExtraHeaders(), this.p.geteTag(), bVar);
        if (this.p.isExpiredRedownload() && this.F && this.p.getLastModified() != null) {
            a2.add(new com.ss.android.socialbase.downloader.model.c("if-modified-since", this.p.getLastModified()));
            a2.add(new com.ss.android.socialbase.downloader.model.c("download-tc21-1-15", "download-tc21-1-15"));
            String str = f4693a;
            com.ss.android.socialbase.downloader.c.a.b(str, "dcache::add head IF_MODIFIED_SINCE=" + this.p.getLastModified());
        }
        return a2;
    }

    private void t() throws BaseException {
        if (this.g != null) {
            if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED) {
                this.p.setStatus(-4);
                this.g.c();
            } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE) {
                this.p.setStatus(-2);
                this.g.b();
            } else {
                this.g.d();
            }
        }
    }

    private boolean u() {
        return this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED || this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE;
    }

    private boolean v() {
        if (u() || this.p.getStatus() == -2) {
            if (u()) {
                return true;
            }
            if (this.p.getStatus() == -2) {
                this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE;
                return true;
            } else if (this.p.getStatus() != -4) {
                return true;
            } else {
                this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED;
                return true;
            }
        }
        return false;
    }

    private boolean w() {
        if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_ERROR) {
            this.v.a(this.w);
        } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED) {
            this.v.c();
        } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE) {
            this.v.d();
        } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_RIGHT_NOW) {
            try {
                this.v.g();
            } catch (BaseException e) {
                this.v.a(e);
            }
        } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_END_FOR_FILE_EXIST) {
            try {
                this.v.a(this.E);
            } catch (BaseException e2) {
                this.v.a(e2);
            }
        } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET) {
            this.v.a(this.w, false);
            return false;
        } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_WAITING_ASYNC_HANDLER) {
            return true;
        } else {
            if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY && !x()) {
                com.ss.android.socialbase.downloader.c.a.b(f4693a, "doTaskStatusHandle retryDelay");
                z();
                return this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY;
            }
            try {
                if (!y()) {
                    return false;
                }
                this.v.f();
                com.ss.android.socialbase.downloader.impls.r.a().d();
            } catch (Throwable th) {
                b(new BaseException(1008, com.ss.android.socialbase.downloader.i.f.b(th, "doTaskStatusHandle onComplete")));
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean x() {
        if (this.p.getChunkCount() <= 1) {
            return this.p.getCurBytes() > 0 && this.p.getCurBytes() == this.p.getTotalBytes();
        }
        List<com.ss.android.socialbase.downloader.model.b> c = this.o.c(this.p.getId());
        if (c == null || c.size() <= 1) {
            return false;
        }
        for (com.ss.android.socialbase.downloader.model.b bVar : c) {
            if (bVar == null || !bVar.i()) {
                return false;
            }
            while (r0.hasNext()) {
            }
        }
        return true;
    }

    private boolean y() {
        if (this.p.isChunked()) {
            DownloadInfo downloadInfo = this.p;
            downloadInfo.setTotalBytes(downloadInfo.getCurBytes());
        }
        String str = f4693a;
        com.ss.android.socialbase.downloader.c.a.c(str, "checkCompletedByteValid: downloadInfo.getCurBytes() = " + this.p.getCurBytes() + ",  downloadInfo.getTotalBytes() = " + this.p.getTotalBytes());
        if (this.p.getCurBytes() > 0) {
            if (this.p.isIgnoreDataVerify()) {
                return true;
            }
            if (this.p.getTotalBytes() > 0 && this.p.getCurBytes() == this.p.getTotalBytes()) {
                return true;
            }
        }
        this.p.setByteInvalidRetryStatus(com.ss.android.socialbase.downloader.constants.b.BYTE_INVALID_RETRY_STATUS_RESTART);
        this.p.reset();
        this.o.a(this.p);
        this.o.d(this.p.getId());
        this.o.m(this.p.getId());
        com.ss.android.socialbase.downloader.i.f.a(this.p);
        return false;
    }

    private void z() {
        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_NONE;
    }

    private long A() {
        return this.u.a(this.p.getCurRetryTimeInTotal(), this.p.getTotalRetryCount());
    }

    private void B() throws com.ss.android.socialbase.downloader.exception.i, BaseException {
        com.ss.android.socialbase.downloader.impls.a C;
        int id = this.p.getId();
        int a2 = com.ss.android.socialbase.downloader.downloader.c.a(this.p);
        if (this.p.isDownloaded() && !this.p.isExpiredRedownload() && !this.F) {
            throw new BaseException(1009, "file has downloaded");
        }
        DownloadInfo b2 = this.o.b(a2);
        if (b2 == null || (C = com.ss.android.socialbase.downloader.downloader.c.C()) == null || b2.getId() == id || !b2.equalsTask(this.p)) {
            return;
        }
        if (C.a(b2.getId())) {
            this.o.f(id);
            throw new BaseException(1025, "another same task is downloading");
        }
        List<com.ss.android.socialbase.downloader.model.b> c = this.o.c(a2);
        com.ss.android.socialbase.downloader.i.f.a(this.p);
        this.o.f(a2);
        if (b2 == null || !b2.isBreakpointAvailable()) {
            return;
        }
        this.p.copyFromCacheData(b2, false);
        this.o.a(this.p);
        if (c != null) {
            for (com.ss.android.socialbase.downloader.model.b bVar : c) {
                bVar.b(id);
                this.o.a(bVar);
            }
        }
        throw new com.ss.android.socialbase.downloader.exception.i("retry task because id generator changed");
    }

    private void a(int i, List<com.ss.android.socialbase.downloader.model.b> list) throws BaseException {
        if (list.size() != i) {
            throw new BaseException((int) AnalyticsListener.EVENT_DRM_KEYS_RESTORED, new IllegalArgumentException());
        }
        a(list, this.p.getTotalBytes());
    }

    private void a(long j, int i) throws BaseException {
        long j2 = j / i;
        int id = this.p.getId();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            com.ss.android.socialbase.downloader.model.b a2 = new b.a(id).a(i2).a(j3).e(j3).b(j3).c(i2 == i + (-1) ? 0L : (j3 + j2) - 1).a();
            arrayList.add(a2);
            this.o.a(a2);
            j3 += j2;
            i2++;
        }
        this.p.setChunkCount(i);
        this.o.a(id, i);
        a(arrayList, j);
    }

    private void a(List<com.ss.android.socialbase.downloader.model.b> list, long j) throws BaseException {
        long p;
        for (com.ss.android.socialbase.downloader.model.b bVar : list) {
            if (bVar != null) {
                if (bVar.p() == 0) {
                    p = j - bVar.n();
                } else {
                    p = (bVar.p() - bVar.n()) + 1;
                }
                if (p > 0) {
                    bVar.a(p);
                    if (this.p.isNeedReuseFirstConnection() && this.x != null && (!this.p.isHeadConnectionAvailable() || this.D)) {
                        if (bVar.s() == 0) {
                            this.f.add(new b(bVar, this.c, this.x, this));
                        } else if (bVar.s() > 0) {
                            this.f.add(new b(bVar, this.c, this));
                        }
                    } else {
                        this.f.add(new b(bVar, this.c, this));
                    }
                }
            }
        }
        if (com.ss.android.socialbase.downloader.i.a.a(64)) {
            ArrayList arrayList = new ArrayList(this.f.size());
            Iterator<b> it = this.f.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED) {
                    next.b();
                } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE) {
                    next.a();
                } else {
                    arrayList.add(next);
                }
            }
            try {
                List<Future> d = com.ss.android.socialbase.downloader.impls.e.d(arrayList);
                for (Runnable runnable = (Runnable) arrayList.remove(0); runnable != null; runnable = com.ss.android.socialbase.downloader.impls.e.e(d)) {
                    if (v()) {
                        return;
                    }
                    runnable.run();
                }
                if (d == null || d.isEmpty()) {
                    return;
                }
                for (Future future : d) {
                    if (future != null && !future.isDone()) {
                        try {
                            future.get();
                        } catch (Throwable unused) {
                        }
                    }
                }
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList(this.f.size());
        Iterator<b> it2 = this.f.iterator();
        while (it2.hasNext()) {
            b next2 = it2.next();
            if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_CANCELED) {
                next2.b();
            } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_PAUSE) {
                next2.a();
            } else {
                arrayList2.add(Executors.callable(next2));
            }
        }
        if (v()) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.impls.e.c(arrayList2);
        } catch (InterruptedException e) {
            throw new BaseException(1020, e);
        }
    }

    private void a(com.ss.android.socialbase.downloader.model.b bVar, String str, i iVar) throws BaseException {
        bVar.a(this.p.getTotalBytes() - bVar.n());
        this.p.setChunkCount(1);
        this.o.a(this.p.getId(), 1);
        this.g = new com.ss.android.socialbase.downloader.downloader.e(this.p, str, iVar, bVar, this);
        t();
    }

    private boolean C() {
        DownloadInfo downloadInfo = this.p;
        if (downloadInfo == null || downloadInfo.isExpiredRedownload()) {
            return false;
        }
        return (!this.i || this.p.getChunkCount() > 1) && !this.p.isChunkDowngradeRetryUsed() && this.j && !this.l;
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public void a(long j) throws BaseException {
        long j2;
        String tempPath = this.p.getTempPath();
        String tempName = this.p.getTempName();
        if (com.ss.android.socialbase.downloader.i.f.b(j)) {
            return;
        }
        com.ss.android.socialbase.downloader.model.e a2 = com.ss.android.socialbase.downloader.i.f.a(this.p, tempPath, tempName, -1);
        try {
            long length = new File(tempPath, tempName).length();
            long j3 = j - length;
            long d = com.ss.android.socialbase.downloader.i.f.d(tempPath);
            com.ss.android.socialbase.downloader.g.a a3 = com.ss.android.socialbase.downloader.g.a.a(this.p.getId());
            if (a3.a("space_fill_part_download", 0) == 1) {
                this.G = 0L;
                if (j3 <= 0) {
                    j3 = this.p.getTotalBytes() - this.p.getCurBytes();
                }
                if (d < j3) {
                    String str = f4693a;
                    com.ss.android.socialbase.downloader.c.a.d(str, "checkSpaceOverflow: contentLength = " + com.ss.android.socialbase.downloader.i.f.a(j) + "MB, downloaded = " + com.ss.android.socialbase.downloader.i.f.a(length) + "MB, required = " + com.ss.android.socialbase.downloader.i.f.a(j3) + "MB, available = " + com.ss.android.socialbase.downloader.i.f.a(d) + "MB");
                    int i = (d > 0L ? 1 : (d == 0L ? 0 : -1));
                    if (i > 0) {
                        int a4 = a3.a("space_fill_min_keep_mb", 100);
                        if (a4 > 0) {
                            long j4 = d - (a4 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                            com.ss.android.socialbase.downloader.c.a.d(str, "checkSpaceOverflow: minKeep = " + a4 + "MB, canDownload = " + com.ss.android.socialbase.downloader.i.f.a(j4) + "MB");
                            if (j4 <= 0) {
                                throw new com.ss.android.socialbase.downloader.exception.d(d, j3);
                            }
                            this.G = this.p.getCurBytes() + j4;
                            j2 = j4;
                        } else {
                            j2 = d;
                        }
                        if (length < j) {
                            if (j2 + length > j) {
                            }
                            a2.b(j);
                            com.ss.android.socialbase.downloader.i.f.a(a2);
                        }
                    } else if (a3.a("download_when_space_negative", 0) != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("availableSpace ");
                        sb.append(i == 0 ? "=" : "<");
                        sb.append(" 0");
                        throw new BaseException(1052, sb.toString());
                    } else {
                        a2.b(j);
                        com.ss.android.socialbase.downloader.i.f.a(a2);
                    }
                }
            } else {
                int i2 = (d > 0L ? 1 : (d == 0L ? 0 : -1));
                if (i2 <= 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("availableSpace ");
                    sb2.append(i2 == 0 ? "=" : "<");
                    sb2.append(" 0");
                    throw new BaseException(1052, sb2.toString());
                } else if (d < j3) {
                    throw new com.ss.android.socialbase.downloader.exception.d(d, j3);
                }
            }
            a2.b(j);
            com.ss.android.socialbase.downloader.i.f.a(a2);
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.i.f.a(a2);
            throw th;
        }
    }

    private void D() throws BaseException {
        long j;
        int a2;
        try {
            j = com.ss.android.socialbase.downloader.i.f.d(this.p.getTempPath());
        } catch (BaseException unused) {
            j = 0;
        }
        String str = f4693a;
        com.ss.android.socialbase.downloader.c.a.c(str, "checkSpaceOverflowInProgress: available = " + com.ss.android.socialbase.downloader.i.f.a(j) + "MB");
        if (j > 0) {
            long totalBytes = this.p.getTotalBytes() - this.p.getCurBytes();
            if (j < totalBytes && (a2 = com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).a("space_fill_min_keep_mb", 100)) > 0) {
                long j2 = j - (a2 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                com.ss.android.socialbase.downloader.c.a.c(str, "checkSpaceOverflowInProgress: minKeep  = " + a2 + "MB, canDownload = " + com.ss.android.socialbase.downloader.i.f.a(j2) + "MB");
                if (j2 <= 0) {
                    this.G = 0L;
                    throw new com.ss.android.socialbase.downloader.exception.d(j, totalBytes);
                } else {
                    this.G = this.p.getCurBytes() + j2 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    return;
                }
            }
        }
        this.G = 0L;
    }

    private void E() throws com.ss.android.socialbase.downloader.exception.f {
        if (this.p.isOnlyWifi() && !com.ss.android.socialbase.downloader.i.f.a(com.ss.android.socialbase.downloader.downloader.c.N(), "android.permission.ACCESS_NETWORK_STATE")) {
            throw new com.ss.android.socialbase.downloader.exception.f(1019, String.format("download task need permission:%s", "android.permission.ACCESS_NETWORK_STATE"));
        }
        if (!this.p.isDownloadWithWifiValid()) {
            throw new com.ss.android.socialbase.downloader.exception.c();
        }
        if (!this.p.isPauseReserveWithWifiValid()) {
            throw new com.ss.android.socialbase.downloader.exception.e();
        }
    }

    private void F() throws BaseException {
        if (TextUtils.isEmpty(this.p.getSavePath())) {
            throw new BaseException((int) AnalyticsListener.EVENT_VIDEO_SIZE_CHANGED, "download savePath can not be empty");
        }
        if (TextUtils.isEmpty(this.p.getName())) {
            throw new BaseException((int) AnalyticsListener.EVENT_SURFACE_SIZE_CHANGED, "download name can not be empty");
        }
        File file = new File(this.p.getSavePath());
        if (!file.exists()) {
            boolean mkdirs = file.mkdirs();
            if (mkdirs || file.exists()) {
                return;
            }
            int i = 0;
            if (com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).a("opt_mkdir_failed", 0) == 1) {
                while (!mkdirs) {
                    int i2 = i + 1;
                    if (i >= 3) {
                        break;
                    }
                    try {
                        Thread.sleep(10L);
                        mkdirs = file.mkdirs();
                        i = i2;
                    } catch (InterruptedException unused) {
                    }
                }
                if (mkdirs || file.exists()) {
                    return;
                }
                if (com.ss.android.socialbase.downloader.i.f.d(this.p.getSavePath()) < 16384) {
                    throw new BaseException(1006, "download savePath directory can not created:" + this.p.getSavePath());
                }
                throw new BaseException((int) AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, "download savePath directory can not created:" + this.p.getSavePath());
            }
            throw new BaseException((int) AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, "download savePath directory can not created:" + this.p.getSavePath());
        } else if (file.isDirectory()) {
        } else {
            if (com.ss.android.socialbase.downloader.i.d.b(this.p)) {
                file.delete();
                if (file.mkdirs() || file.exists()) {
                    return;
                }
                throw new BaseException((int) AnalyticsListener.EVENT_DRM_KEYS_LOADED, "download savePath is not directory:path=" + this.p.getSavePath());
            }
            throw new BaseException((int) AnalyticsListener.EVENT_DRM_KEYS_LOADED, "download savePath is not a directory:" + this.p.getSavePath());
        }
    }

    private boolean a(int i, String str, String str2) {
        if (i == 412) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !str.equals(str2) && (this.k || this.j)) {
            return true;
        }
        return (i == 201 || i == 416) && this.p.getCurBytes() > 0;
    }

    private void a(String str, String str2) throws com.ss.android.socialbase.downloader.exception.i {
        this.o.d(this.p.getId());
        this.o.m(this.p.getId());
        com.ss.android.socialbase.downloader.i.f.a(this.p);
        this.i = false;
        this.p.resetDataForEtagEndure(str);
        this.o.a(this.p);
        throw new com.ss.android.socialbase.downloader.exception.i(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0279, code lost:
        if (r19.I.b("fix_get_total_bytes", true) == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x027b, code lost:
        r8 = com.ss.android.socialbase.downloader.i.f.b(r2);
        com.ss.android.socialbase.downloader.c.a.c(r14, "firstConnection: 1 totalLength = " + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0294, code lost:
        r11 = r22 + r9;
        com.ss.android.socialbase.downloader.c.a.e(r14, "firstConnection: 2 totalLength = " + r11 + ", contentLength = " + r9);
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013b, code lost:
        com.ss.android.socialbase.downloader.i.f.a(r19.p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0251, code lost:
        r2 = com.ss.android.socialbase.downloader.i.f.b(r11, "Content-Range");
        com.ss.android.socialbase.downloader.c.a.c(r14, "firstConnection: contentRange = " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x026f, code lost:
        if (android.text.TextUtils.isEmpty(r2) != false) goto L117;
     */
    @Override // com.ss.android.socialbase.downloader.h.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(String str, com.ss.android.socialbase.downloader.network.g gVar, long j) throws BaseException, com.ss.android.socialbase.downloader.exception.i {
        com.ss.android.socialbase.downloader.network.g gVar2;
        if (gVar == null) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.model.d dVar = new com.ss.android.socialbase.downloader.model.d(str, gVar);
            int i = dVar.c;
            String d = dVar.d();
            if (TextUtils.isEmpty(this.p.getMimeType()) && !TextUtils.isEmpty(d)) {
                this.p.setMimeType(d);
            }
            boolean b2 = dVar.b();
            this.j = b2;
            this.p.setSupportPartial(b2);
            this.k = dVar.a();
            String str2 = this.p.geteTag();
            String c = dVar.c();
            String f = dVar.f();
            String g = dVar.g();
            String str3 = f4693a;
            com.ss.android.socialbase.downloader.c.a.b(str3, "dcache=responseCode=" + i + " last_modified=" + f + " CACHE_CONTROL=" + g + " max-age=" + dVar.k() + " isDeleteCacheIfCheckFailed=" + this.p.isDeleteCacheIfCheckFailed());
            StringBuilder sb = new StringBuilder();
            sb.append("dcache=firstOffset=");
            sb.append(j);
            sb.append(" cur=");
            sb.append(f);
            sb.append(" before=");
            sb.append(this.p.getLastModified());
            sb.append(" cur=");
            String str4 = c;
            sb.append(dVar.j());
            sb.append(" before=");
            sb.append(this.p.getTotalBytes());
            com.ss.android.socialbase.downloader.c.a.b(str3, sb.toString());
            if (!TextUtils.isEmpty(g)) {
                this.p.setCacheControl(g);
                if (dVar.k() > 0) {
                    this.p.setCacheExpiredTime(System.currentTimeMillis() + (dVar.k() * 1000));
                }
            }
            if (this.p.isExpiredRedownload() && this.F && !TextUtils.isEmpty(this.E)) {
                boolean z = false;
                if (i != 304) {
                    if ((!TextUtils.isEmpty(this.p.getLastModified()) || !this.p.isDeleteCacheIfCheckFailed()) && TextUtils.equals(f, this.p.getLastModified())) {
                    }
                    com.ss.android.socialbase.downloader.c.a.b(str3, "dcache=responseCode=" + i + " lastModified not changed, use local file  " + f);
                    throw new com.ss.android.socialbase.downloader.exception.a(this.E);
                }
                z = true;
                com.ss.android.socialbase.downloader.c.a.b(str3, "dcache=responseCode=" + i + " lastModified not changed, use local file  " + f);
                throw new com.ss.android.socialbase.downloader.exception.a(this.E);
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i2 > 0 && this.p.isExpiredRedownload() && !TextUtils.equals(f, this.p.getLastModified())) {
                com.ss.android.socialbase.downloader.c.a.b(str3, "dcache cdn file change, so retry");
                a("", "cdn file changed");
            }
            if (!TextUtils.isEmpty(f)) {
                this.p.setLastModified(f);
            }
            if (a(i, str2, str4)) {
                gVar2 = gVar;
                if (gVar2 instanceof i) {
                    if (!TextUtils.isEmpty(str2) && str2.equals(str4)) {
                        str4 = "";
                    }
                    a(str4, "eTag of server file changed");
                } else {
                    throw new com.ss.android.socialbase.downloader.exception.b(1002, i, "");
                }
            } else {
                gVar2 = gVar;
            }
            if (!this.j && !this.k) {
                if (i == 403) {
                    throw new BaseException(1047, "response code error : 403");
                }
                throw new com.ss.android.socialbase.downloader.exception.b(1004, i, "response code error : " + i);
            }
            if (this.k && i2 > 0) {
                if (gVar2 instanceof i) {
                    a("", "http head request not support");
                } else {
                    throw new BaseException(1004, "isResponseFromBegin but firstOffset > 0");
                }
            }
            long h = dVar.h();
            if (!(gVar2 instanceof i) && h < 0 && com.ss.android.socialbase.downloader.i.d.a(this.p)) {
                throw new BaseException(1004, "");
            }
            String a2 = TextUtils.isEmpty(this.p.getName()) ? com.ss.android.socialbase.downloader.i.f.a(gVar2, this.p.getUrl()) : "";
            boolean i3 = dVar.i();
            this.l = i3;
            if (!i3 && h == 0 && !(gVar2 instanceof i)) {
                throw new BaseException(1004, "");
            }
            long j2 = -1;
            if (v()) {
                return;
            }
            if (this.p.getExpectFileLength() > 0 && com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).b("force_check_file_length") == 1 && this.p.getExpectFileLength() != j2) {
                throw new BaseException(1070, "expectFileLength = " + this.p.getExpectFileLength() + " , totalLength = " + j2);
            }
            this.v.a(j2, str4, a2);
        } catch (BaseException e) {
            throw e;
        } catch (com.ss.android.socialbase.downloader.exception.i e2) {
            throw e2;
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.i.f.a(th, "HandleFirstConnection");
        }
    }

    public boolean d() {
        return this.m.get();
    }

    public int e() {
        DownloadInfo downloadInfo = this.p;
        if (downloadInfo != null) {
            return downloadInfo.getId();
        }
        return 0;
    }

    public void f() {
        this.H = System.currentTimeMillis();
        this.v.a();
    }

    private void G() {
        long f = com.ss.android.socialbase.downloader.i.f.f(this.p);
        long curBytes = this.p.getCurBytes();
        if (f != curBytes) {
            String str = f4693a;
            com.ss.android.socialbase.downloader.c.a.d(str, "checkTaskCanResume: offset = " + f + ", curBytes = " + curBytes);
        }
        this.p.setCurBytes(f);
        boolean z = f > 0;
        this.i = z;
        if (z || this.F) {
            return;
        }
        com.ss.android.socialbase.downloader.c.a.c(f4693a, "checkTaskCanResume: deleteAllDownloadFiles");
        this.o.d(this.p.getId());
        this.o.m(this.p.getId());
        com.ss.android.socialbase.downloader.i.f.a(this.p);
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public boolean b(long j) throws BaseException {
        if (this.G > 0 && this.p.getCurBytes() > this.G) {
            D();
        }
        return this.v.a(j);
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public void a(b bVar) {
        if (!this.h) {
            synchronized (this) {
                this.f.remove(bVar);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public boolean a(BaseException baseException) {
        if (this.K == null || !com.ss.android.socialbase.downloader.i.f.i(baseException) || this.e.get() >= this.p.getRetryCount()) {
            if (com.ss.android.socialbase.downloader.i.f.b(baseException)) {
                if (this.h && !this.d) {
                    com.ss.android.socialbase.downloader.i.f.a(this.p);
                    this.d = true;
                }
                return true;
            }
            AtomicInteger atomicInteger = this.e;
            if ((atomicInteger == null || atomicInteger.get() <= 0) && !this.p.hasNextBackupUrl()) {
                if (baseException == null) {
                    return false;
                }
                if ((baseException.getErrorCode() != 1011 && (baseException.getCause() == null || !(baseException.getCause() instanceof SSLHandshakeException))) || !this.p.canReplaceHttpForRetry()) {
                    return false;
                }
            }
            return !(baseException instanceof com.ss.android.socialbase.downloader.exception.f);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public void b(BaseException baseException) {
        String str = f4693a;
        com.ss.android.socialbase.downloader.c.a.b(str, "onError:" + baseException.getMessage());
        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_ERROR;
        this.w = baseException;
        I();
    }

    private void H() {
        String str = f4693a;
        com.ss.android.socialbase.downloader.c.a.d(str, "clearCurrentDownloadData::" + Log.getStackTraceString(new Throwable()));
        try {
            this.o.d(this.p.getId());
            this.o.m(this.p.getId());
            com.ss.android.socialbase.downloader.i.f.a(this.p);
            this.i = false;
            this.p.resetDataForEtagEndure("");
            this.o.a(this.p);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public void c(BaseException baseException) {
        DownloadInfo downloadInfo = this.p;
        if (downloadInfo != null) {
            downloadInfo.setChunkDowngradeRetryUsed(true);
        }
        a(baseException, false);
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public void a(BaseException baseException, boolean z) {
        com.ss.android.socialbase.downloader.c.a.b(f4693a, "onAllChunkRetryWithReset");
        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET;
        this.w = baseException;
        I();
        if (!(z ? d(baseException) : false)) {
            H();
        }
    }

    private void I() {
        try {
            Iterator it = ((ArrayList) this.f.clone()).iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            String str = f4693a;
            com.ss.android.socialbase.downloader.c.a.c(str, "cancelAllChunkRunnable: " + th.toString());
        }
    }

    public void a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.p.setForbiddenBackupUrls(list, this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_WAITING_ASYNC_HANDLER);
        com.ss.android.socialbase.downloader.impls.a C = com.ss.android.socialbase.downloader.downloader.c.C();
        if (C == null) {
            return;
        }
        C.l(this.p.getId());
    }

    public void J() {
        com.ss.android.socialbase.downloader.impls.a C;
        if (!v() && (C = com.ss.android.socialbase.downloader.downloader.c.C()) != null) {
            C.l(this.p.getId());
        }
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public com.ss.android.socialbase.downloader.exception.h a(com.ss.android.socialbase.downloader.model.b bVar, BaseException baseException, long j) {
        if (u()) {
            return com.ss.android.socialbase.downloader.exception.h.RETURN;
        }
        if (baseException != null && (baseException.getErrorCode() == 1047 || com.ss.android.socialbase.downloader.i.f.h(baseException))) {
            return a(baseException, j);
        }
        this.w = baseException;
        this.p.increaseCurBytes(-j);
        this.o.a(this.p);
        if (d(baseException)) {
            return com.ss.android.socialbase.downloader.exception.h.RETURN;
        }
        this.v.a(bVar, baseException, this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY);
        if (this.n != com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY && this.p.isNeedRetryDelay()) {
            long A = A();
            if (A > 0) {
                String str = f4693a;
                com.ss.android.socialbase.downloader.c.a.c(str, "onSingleChunkRetry with delay time " + A);
                try {
                    Thread.sleep(A);
                } catch (Throwable th) {
                    String str2 = f4693a;
                    com.ss.android.socialbase.downloader.c.a.d(str2, "onSingleChunkRetry:" + th.getMessage());
                }
            }
        }
        return com.ss.android.socialbase.downloader.exception.h.CONTINUE;
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public com.ss.android.socialbase.downloader.exception.h a(BaseException baseException, long j) {
        long totalBytes;
        long j2;
        boolean z;
        this.w = baseException;
        this.p.increaseCurBytes(-j);
        this.o.a(this.p);
        if (u()) {
            return com.ss.android.socialbase.downloader.exception.h.RETURN;
        }
        boolean z2 = true;
        if (baseException != null && baseException.getErrorCode() == 1047) {
            if (this.z == null || this.p.isForbiddenRetryed()) {
                if (d(baseException)) {
                    return com.ss.android.socialbase.downloader.exception.h.RETURN;
                }
            } else {
                com.ss.android.socialbase.downloader.depend.b bVar = new com.ss.android.socialbase.downloader.depend.b() { // from class: com.ss.android.socialbase.downloader.h.c.1
                    {
                        c.this = this;
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.b, com.ss.android.socialbase.downloader.depend.v
                    public void a(List<String> list) {
                        super.a(list);
                        c.this.a(list);
                    }
                };
                boolean a2 = this.z.a(bVar);
                this.p.setForbiddenRetryed();
                if (a2) {
                    if (!bVar.a()) {
                        I();
                        this.v.h();
                        this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_WAITING_ASYNC_HANDLER;
                        return com.ss.android.socialbase.downloader.exception.h.RETURN;
                    }
                    z = true;
                }
            }
            z = false;
        } else if (com.ss.android.socialbase.downloader.i.f.h(baseException)) {
            if (this.A == null) {
                b(baseException);
                return com.ss.android.socialbase.downloader.exception.h.RETURN;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            q qVar = new q() { // from class: com.ss.android.socialbase.downloader.h.c.2
                {
                    c.this = this;
                }

                @Override // com.ss.android.socialbase.downloader.depend.q
                public void a() {
                    synchronized (c.this) {
                        atomicBoolean.set(true);
                        c.this.J();
                    }
                }
            };
            if (baseException instanceof com.ss.android.socialbase.downloader.exception.d) {
                com.ss.android.socialbase.downloader.exception.d dVar = (com.ss.android.socialbase.downloader.exception.d) baseException;
                j2 = dVar.a();
                totalBytes = dVar.b();
            } else {
                totalBytes = this.p.getTotalBytes();
                j2 = -1;
            }
            synchronized (this) {
                if (this.A.a(j2, totalBytes, qVar)) {
                    if (!com.ss.android.socialbase.downloader.g.a.a(this.p.getId()).b("not_delete_when_clean_space", false)) {
                        y();
                    }
                    if (!atomicBoolean.get()) {
                        if (this.n != com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                            this.n = com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_WAITING_ASYNC_HANDLER;
                            I();
                            this.v.h();
                        }
                        return com.ss.android.socialbase.downloader.exception.h.RETURN;
                    }
                    if (d(baseException)) {
                        return com.ss.android.socialbase.downloader.exception.h.RETURN;
                    }
                    z = true;
                } else if (this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                    return com.ss.android.socialbase.downloader.exception.h.RETURN;
                } else {
                    b(baseException);
                    return com.ss.android.socialbase.downloader.exception.h.RETURN;
                }
            }
        } else {
            if (d(baseException)) {
                return com.ss.android.socialbase.downloader.exception.h.RETURN;
            }
            z = false;
        }
        if (!z && K()) {
            I();
        }
        com.ss.android.socialbase.downloader.downloader.f fVar = this.v;
        if (this.n != com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY) {
            z2 = false;
        }
        fVar.a(baseException, z2);
        return this.n == com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY ? com.ss.android.socialbase.downloader.exception.h.RETURN : com.ss.android.socialbase.downloader.exception.h.CONTINUE;
    }

    private boolean d(BaseException baseException) {
        AtomicInteger atomicInteger = this.e;
        boolean z = true;
        if (atomicInteger != null) {
            if (atomicInteger.get() <= 0 || (baseException != null && baseException.getErrorCode() == 1070)) {
                if (this.p.trySwitchToNextBackupUrl()) {
                    this.e.set(this.p.getBackUpUrlRetryCount());
                    this.p.updateCurRetryTime(this.e.get());
                } else if (baseException != null && ((baseException.getErrorCode() == 1011 || (baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException))) && this.p.canReplaceHttpForRetry())) {
                    this.e.set(this.p.getRetryCount());
                    this.p.updateCurRetryTime(this.e.get());
                    this.p.setHttpsToHttpRetryUsed(true);
                } else {
                    b(new BaseException(baseException.getErrorCode(), String.format("retry for exception, but current retry time : %s , retry Time %s all used, last error is %s", String.valueOf(this.e), String.valueOf(this.p.getRetryCount()), baseException.getErrorMessage())));
                    return true;
                }
                z = false;
            }
            if (this.n != com.ss.android.socialbase.downloader.constants.h.RUN_STATUS_RETRY_DELAY && z) {
                this.p.updateCurRetryTime(this.e.decrementAndGet());
            }
            return false;
        }
        b(new BaseException(1043, "retry for exception, but retain retry time is null, last error is :" + baseException.getErrorMessage()));
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public synchronized com.ss.android.socialbase.downloader.model.b a(int i) {
        com.ss.android.socialbase.downloader.model.b a2;
        if (this.p.getChunkCount() < 2) {
            return null;
        }
        List<com.ss.android.socialbase.downloader.model.b> c = this.o.c(this.p.getId());
        if (c != null && !c.isEmpty()) {
            for (int i2 = 0; i2 < c.size(); i2++) {
                com.ss.android.socialbase.downloader.model.b bVar = c.get(i2);
                if (bVar != null && (a2 = a(bVar, i)) != null) {
                    return a2;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.socialbase.downloader.h.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(com.ss.android.socialbase.downloader.network.g gVar) {
        boolean z;
        if (gVar != null) {
            try {
                int b2 = gVar.b();
                this.p.setHttpStatusCode(b2);
                this.p.setHttpStatusMessage(com.ss.android.socialbase.downloader.i.b.a(b2));
                z = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!z) {
                return;
            }
            this.p.setHttpStatusCode(-1);
            this.p.setHttpStatusMessage("");
            return;
        }
        z = false;
        if (!z) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x006c, code lost:
        if (r9.f() != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.ss.android.socialbase.downloader.model.b a(com.ss.android.socialbase.downloader.model.b bVar, int i) {
        com.ss.android.socialbase.downloader.model.b bVar2 = null;
        if (!bVar.d()) {
            return null;
        }
        long c = bVar.c(true);
        String str = f4693a;
        com.ss.android.socialbase.downloader.c.a.b(str, "reuseChunk retainLen:" + c + " chunkIndex:" + i);
        boolean z = false;
        if (!bVar.f() && c > com.ss.android.socialbase.downloader.constants.e.f && this.p.isNeedReuseChunkRunnable()) {
            List<com.ss.android.socialbase.downloader.model.b> a2 = bVar.a(this.p.getChunkCount(), this.p.getTotalBytes());
            if (a2 != null) {
                for (com.ss.android.socialbase.downloader.model.b bVar3 : a2) {
                    this.o.b(bVar3);
                }
            }
        }
        z = true;
        if (z && bVar.f()) {
            for (int i2 = 1; i2 < bVar.g().size(); i2++) {
                com.ss.android.socialbase.downloader.model.b bVar4 = bVar.g().get(i2);
                if (bVar4 != null) {
                    String str2 = f4693a;
                    com.ss.android.socialbase.downloader.c.a.b(str2, "check can checkUnCompletedChunk -- chunkIndex:" + bVar4.s() + " currentOffset:" + bVar4.n() + "  startOffset:" + bVar4.l() + " contentLen:" + bVar4.q());
                    if (bVar4.s() < 0 || (!bVar4.i() && !bVar4.c())) {
                        bVar2 = bVar4;
                        break;
                    }
                }
            }
            if (bVar2 != null) {
                long n = bVar.n();
                String str3 = f4693a;
                com.ss.android.socialbase.downloader.c.a.b(str3, "unComplete chunk " + bVar.s() + " curOffset:" + n + " reuseChunk chunkIndex:" + i + " for subChunk:" + bVar2.s());
                this.o.a(bVar2.k(), bVar2.s(), bVar2.b(), i);
                bVar2.c(i);
                bVar2.a(true);
            }
        }
        return bVar2;
    }

    private s a(DownloadTask downloadTask) {
        s retryDelayTimeCalculator = downloadTask.getRetryDelayTimeCalculator();
        if (retryDelayTimeCalculator != null) {
            return retryDelayTimeCalculator;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            String retryDelayTimeArray = downloadInfo.getRetryDelayTimeArray();
            if (!TextUtils.isEmpty(retryDelayTimeArray)) {
                return new com.ss.android.socialbase.downloader.impls.q(retryDelayTimeArray);
            }
        }
        return com.ss.android.socialbase.downloader.downloader.c.L();
    }

    public Future g() {
        return this.f4694b;
    }

    public void a(Future future) {
        this.f4694b = future;
    }

    public void c(long j) {
        i iVar = this.x;
        if (iVar != null && (iVar instanceof com.ss.android.socialbase.downloader.network.a)) {
            try {
                ((com.ss.android.socialbase.downloader.network.a) iVar).a(j);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
