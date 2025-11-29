package com.ss.android.socialbase.downloader.h;

import android.os.Process;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.ss.android.socialbase.downloader.downloader.j;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.network.i;
import java.io.IOException;
import java.util.List;

/* compiled from: DownloadChunkRunnable.java */
/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4691a = "b";

    /* renamed from: b  reason: collision with root package name */
    private com.ss.android.socialbase.downloader.model.b f4692b;
    private com.ss.android.socialbase.downloader.model.b c;
    private com.ss.android.socialbase.downloader.downloader.e d;
    private final DownloadTask e;
    private DownloadInfo f;
    private final f g;
    private i h;
    private j i;
    private volatile boolean j;
    private volatile boolean k;
    private boolean l;

    public b(com.ss.android.socialbase.downloader.model.b bVar, DownloadTask downloadTask, f fVar) {
        this.l = false;
        this.c = bVar;
        this.e = downloadTask;
        if (downloadTask != null) {
            this.f = downloadTask.getDownloadInfo();
        }
        this.g = fVar;
        this.i = com.ss.android.socialbase.downloader.downloader.c.x();
        this.c.a(this);
    }

    public b(com.ss.android.socialbase.downloader.model.b bVar, DownloadTask downloadTask, i iVar, f fVar) {
        this(bVar, downloadTask, fVar);
        this.h = iVar;
    }

    private String c() {
        return this.f.getConnectionUrl();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0017, code lost:
        r3.f4692b.a(false);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Process.setThreadPriority(10);
        this.f4692b = this.c;
        while (true) {
            try {
                this.f4692b.a(this);
                if (a(this.f4692b)) {
                    this.f4692b.a(false);
                    if (!e()) {
                        this.f4692b = this.g.a(this.f4692b.s());
                        if (e() || this.f4692b == null) {
                            break;
                        }
                        Thread.sleep(50L);
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            } finally {
                com.ss.android.socialbase.downloader.model.b bVar = this.f4692b;
                if (bVar != null) {
                    bVar.a(false);
                }
                d();
                this.g.a(this);
            }
        }
    }

    public void a(long j, long j2) {
        com.ss.android.socialbase.downloader.downloader.e eVar = this.d;
        if (eVar == null) {
            return;
        }
        eVar.a(j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0254 A[Catch: all -> 0x029f, TryCatch #16 {all -> 0x029f, blocks: (B:73:0x01d2, B:75:0x01dc, B:129:0x01e2, B:77:0x01eb, B:79:0x01f3, B:110:0x01f9, B:82:0x0204, B:84:0x0208, B:86:0x0210, B:88:0x0221, B:90:0x0247, B:92:0x024d, B:93:0x025a, B:95:0x0262, B:100:0x0254, B:103:0x022e, B:105:0x023a, B:114:0x026d, B:116:0x0275, B:118:0x027d, B:120:0x0285, B:122:0x028d, B:125:0x0296, B:139:0x01b4, B:144:0x01be, B:149:0x01c5), top: B:72:0x01d2, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff A[Catch: all -> 0x01b2, BaseException -> 0x01ce, TRY_ENTER, TryCatch #3 {BaseException -> 0x01ce, blocks: (B:23:0x004f, B:25:0x0059, B:28:0x0064, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x0131, B:196:0x00db), top: B:22:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01dc A[Catch: all -> 0x029f, TRY_ENTER, TryCatch #16 {all -> 0x029f, blocks: (B:73:0x01d2, B:75:0x01dc, B:129:0x01e2, B:77:0x01eb, B:79:0x01f3, B:110:0x01f9, B:82:0x0204, B:84:0x0208, B:86:0x0210, B:88:0x0221, B:90:0x0247, B:92:0x024d, B:93:0x025a, B:95:0x0262, B:100:0x0254, B:103:0x022e, B:105:0x023a, B:114:0x026d, B:116:0x0275, B:118:0x027d, B:120:0x0285, B:122:0x028d, B:125:0x0296, B:139:0x01b4, B:144:0x01be, B:149:0x01c5), top: B:72:0x01d2, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024d A[Catch: all -> 0x029f, TryCatch #16 {all -> 0x029f, blocks: (B:73:0x01d2, B:75:0x01dc, B:129:0x01e2, B:77:0x01eb, B:79:0x01f3, B:110:0x01f9, B:82:0x0204, B:84:0x0208, B:86:0x0210, B:88:0x0221, B:90:0x0247, B:92:0x024d, B:93:0x025a, B:95:0x0262, B:100:0x0254, B:103:0x022e, B:105:0x023a, B:114:0x026d, B:116:0x0275, B:118:0x027d, B:120:0x0285, B:122:0x028d, B:125:0x0296, B:139:0x01b4, B:144:0x01be, B:149:0x01c5), top: B:72:0x01d2, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0262 A[Catch: all -> 0x029f, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x029f, blocks: (B:73:0x01d2, B:75:0x01dc, B:129:0x01e2, B:77:0x01eb, B:79:0x01f3, B:110:0x01f9, B:82:0x0204, B:84:0x0208, B:86:0x0210, B:88:0x0221, B:90:0x0247, B:92:0x024d, B:93:0x025a, B:95:0x0262, B:100:0x0254, B:103:0x022e, B:105:0x023a, B:114:0x026d, B:116:0x0275, B:118:0x027d, B:120:0x0285, B:122:0x028d, B:125:0x0296, B:139:0x01b4, B:144:0x01be, B:149:0x01c5), top: B:72:0x01d2, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(com.ss.android.socialbase.downloader.model.b bVar) {
        boolean z;
        long j;
        long j2;
        i iVar;
        int b2;
        com.ss.android.socialbase.downloader.model.b e;
        while (true) {
            com.ss.android.socialbase.downloader.model.b bVar2 = (!bVar.d() || !bVar.f() || (e = bVar.e()) == null || e.s() != bVar.s()) ? null : e;
            if (bVar2 == null || !bVar2.i()) {
                long n = bVar.n();
                long p = bVar.p();
                long n2 = bVar.n();
                if (bVar2 != null) {
                    n2 = bVar2.n();
                    n = bVar2.n();
                    p = bVar2.p();
                }
                long j3 = n;
                long j4 = p;
                long j5 = 0;
                boolean z2 = false;
                try {
                    try {
                        if (e()) {
                            return false;
                        }
                        String c = c();
                        boolean z3 = this.h != null;
                        this.l = z3;
                        bVar.b(z3);
                        try {
                            try {
                                try {
                                    if (!this.l) {
                                        List<com.ss.android.socialbase.downloader.model.c> a2 = com.ss.android.socialbase.downloader.i.f.a(this.f.getExtraHeaders(), this.f.geteTag(), j3, j4);
                                        a2.add(new com.ss.android.socialbase.downloader.model.c("Chunk-Index", String.valueOf(bVar.s())));
                                        com.ss.android.socialbase.downloader.i.f.a(a2, this.f);
                                        com.ss.android.socialbase.downloader.i.f.b(a2, this.f);
                                        this.h = com.ss.android.socialbase.downloader.downloader.c.a(this.f.isNeedDefaultHttpServiceBackUp(), this.f.getMaxBytes(), c, a2);
                                    }
                                    i iVar2 = this.h;
                                    if (iVar2 != null && this.g != null) {
                                        try {
                                            int b3 = iVar2.b();
                                            if (b3 < 200 || b3 >= 300) {
                                                this.g.a(this.h);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            th.printStackTrace();
                                            if (e()) {
                                            }
                                        }
                                    }
                                } catch (BaseException e2) {
                                    e = e2;
                                    z2 = false;
                                    try {
                                        if (!e()) {
                                            return true;
                                        }
                                        if (com.ss.android.socialbase.downloader.i.f.b(e)) {
                                            this.g.a(e, z);
                                            return z;
                                        } else if (!this.g.a(e)) {
                                            if (!this.f.isNeedChunkDowngradeRetry() || this.f.isChunkDowngradeRetryUsed() || this.f.getChunkCount() <= 1 || !com.ss.android.socialbase.downloader.i.f.a(e, this.f)) {
                                                this.g.b(e);
                                                return z;
                                            }
                                            this.g.c(e);
                                            return z;
                                        } else if (com.ss.android.socialbase.downloader.i.f.a(e)) {
                                            this.g.a(e, true);
                                            return z;
                                        } else {
                                            if (z2) {
                                                if (this.d == null) {
                                                    this.g.b(e);
                                                    return z;
                                                } else if (com.ss.android.socialbase.downloader.i.a.a(32)) {
                                                    j2 = this.d.a() - this.d.e();
                                                    int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                    if (i > 0) {
                                                        a(bVar, this.d.e());
                                                    } else if (i < 0) {
                                                    }
                                                    if ((!com.ss.android.socialbase.downloader.i.a.a(16) ? this.g.a(bVar, e, j2) : this.g.a(e, j2)) != com.ss.android.socialbase.downloader.exception.h.RETURN) {
                                                        return z;
                                                    }
                                                    bVar.b(z);
                                                    d();
                                                } else {
                                                    j5 = this.d.a() - j;
                                                    a(bVar, j);
                                                }
                                            }
                                            j2 = j5;
                                            if ((!com.ss.android.socialbase.downloader.i.a.a(16) ? this.g.a(bVar, e, j2) : this.g.a(e, j2)) != com.ss.android.socialbase.downloader.exception.h.RETURN) {
                                            }
                                        }
                                    } finally {
                                        d();
                                    }
                                }
                            } catch (BaseException e3) {
                                try {
                                    throw e3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    Throwable th3 = th;
                                    iVar = this.h;
                                    if (iVar != null) {
                                        try {
                                            b2 = iVar.b();
                                            if (b2 >= 200) {
                                            }
                                            this.g.a(this.h);
                                        } catch (Throwable th4) {
                                            th4.printStackTrace();
                                        }
                                    }
                                    throw th3;
                                }
                            } catch (Throwable th5) {
                                try {
                                    com.ss.android.socialbase.downloader.i.f.a(th5, "ChunkRunnableConnection");
                                    i iVar3 = this.h;
                                    if (iVar3 != null && this.g != null) {
                                        try {
                                            int b4 = iVar3.b();
                                            if (b4 < 200 || b4 >= 300) {
                                                this.g.a(this.h);
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th.printStackTrace();
                                            if (e()) {
                                            }
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    Throwable th32 = th;
                                    iVar = this.h;
                                    if (iVar != null && this.g != null) {
                                        b2 = iVar.b();
                                        if (b2 >= 200 || b2 >= 300) {
                                            this.g.a(this.h);
                                        }
                                    }
                                    throw th32;
                                }
                            }
                            if (e()) {
                                return false;
                            }
                            i iVar4 = this.h;
                            if (iVar4 == null) {
                                throw new BaseException((int) AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, new IOException("download can't continue, chunk connection is null"));
                            }
                            if (!this.l) {
                                try {
                                    int b5 = iVar4.b();
                                    if (!com.ss.android.socialbase.downloader.i.f.d(b5)) {
                                        throw new BaseException(1002, String.format("Http response error , code is : %s ", String.valueOf(b5)));
                                        break;
                                    }
                                } catch (BaseException e4) {
                                    throw e4;
                                } catch (Throwable th8) {
                                    com.ss.android.socialbase.downloader.i.f.a(th8, "ChunkRunnableGetResponseCode");
                                }
                            }
                            z = false;
                            j = n2;
                            try {
                                this.d = new com.ss.android.socialbase.downloader.downloader.e(this.f, c, this.h, bVar, this.g);
                                if (bVar2 != null) {
                                    long c2 = bVar2.c(false);
                                    if (j4 != 0 && j4 >= j3) {
                                        c2 = (j4 - j3) + 1;
                                    }
                                    this.d.a(bVar2.n(), bVar2.p(), c2);
                                }
                                try {
                                    this.d.d();
                                    return true;
                                } catch (BaseException e5) {
                                    e = e5;
                                    z2 = true;
                                    if (!e()) {
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                if (e()) {
                                    return true;
                                }
                                try {
                                    com.ss.android.socialbase.downloader.i.f.a(th, "downloadChunkInner");
                                } catch (BaseException e6) {
                                    this.g.b(e6);
                                }
                                return z;
                            }
                        } catch (BaseException e7) {
                            e = e7;
                            j = n2;
                            z = false;
                        }
                    } catch (BaseException e8) {
                        e = e8;
                        j = n2;
                        z = false;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    z = false;
                }
            } else {
                return true;
            }
        }
    }

    private void a(com.ss.android.socialbase.downloader.model.b bVar, long j) {
        com.ss.android.socialbase.downloader.model.b e = bVar.d() ? bVar.e() : bVar;
        if (e != null) {
            if (e.h()) {
                this.i.a(e.k(), e.b(), j);
            }
            e.b(j);
            this.i.a(e.k(), e.s(), e.b(), j);
        } else if (!bVar.d()) {
        } else {
            this.i.a(bVar.k(), bVar.s(), j);
        }
    }

    private void d() {
        i iVar = this.h;
        if (iVar != null) {
            iVar.d();
            this.h = null;
        }
    }

    private boolean e() {
        return this.j || this.k;
    }

    public void a() {
        this.j = true;
        com.ss.android.socialbase.downloader.downloader.e eVar = this.d;
        if (eVar != null) {
            eVar.b();
        }
    }

    public void b() {
        this.k = true;
        com.ss.android.socialbase.downloader.downloader.e eVar = this.d;
        if (eVar != null) {
            eVar.c();
        }
    }
}
