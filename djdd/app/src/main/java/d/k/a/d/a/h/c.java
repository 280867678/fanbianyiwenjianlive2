package d.k.a.d.a.h;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.duoduo.util.g;
import com.ss.android.socialbase.downloader.downloader.e;
import com.ss.android.socialbase.downloader.downloader.h;
import com.ss.android.socialbase.downloader.downloader.i;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.d;
import com.ss.android.socialbase.downloader.f.f;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import d.k.a.d.a.b.j;
import d.k.a.d.a.d.b0;
import d.k.a.d.a.d.e0;
import d.k.a.d.a.d.v;
import d.k.a.d.a.d.w;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;

/* compiled from: DownloadRunnable.java */
/* loaded from: classes.dex */
public class c implements e, Runnable {
    private static final String D = c.class.getSimpleName();
    private String C;

    /* renamed from: a  reason: collision with root package name */
    private final d f9898a;

    /* renamed from: c  reason: collision with root package name */
    private AtomicInteger f9900c;

    /* renamed from: e  reason: collision with root package name */
    private com.ss.android.socialbase.downloader.downloader.d f9902e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9903f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f9904g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9905h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9906i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f9907j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicBoolean f9908k;
    private final k m;
    private com.ss.android.socialbase.downloader.f.c n;
    private final i o;
    private final h p;
    private r q;
    private final e r;
    private AlarmManager s;
    private volatile com.ss.android.socialbase.downloader.d.a t;
    private i u;
    private d.k.a.d.a.g.e v;
    private d.k.a.d.a.g.c w;
    private b0 x;
    private w y;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f9899b = false;

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<d.k.a.d.a.h.b> f9901d = new ArrayList<>();
    private volatile d.k.a.d.a.b.k l = d.k.a.d.a.b.k.RUN_STATUS_NONE;
    private volatile int z = 5;
    private boolean A = false;
    private boolean B = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadRunnable.java */
    /* loaded from: classes.dex */
    public class a extends d.k.a.d.a.d.a {
        a() {
        }

        @Override // d.k.a.d.a.d.a, d.k.a.d.a.d.a0
        public void a(List<String> list) {
            super.a(list);
            c.this.c(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadRunnable.java */
    /* loaded from: classes.dex */
    public class b implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f9910a;

        b(AtomicBoolean atomicBoolean) {
            this.f9910a = atomicBoolean;
        }

        @Override // d.k.a.d.a.d.v
        public void a() {
            synchronized (c.this) {
                this.f9910a.set(true);
                c.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadRunnable.java */
    /* renamed from: d.k.a.d.a.h.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0305c extends Throwable {

        /* renamed from: a  reason: collision with root package name */
        private String f9912a;

        public C0305c(String str) {
            super(str);
            this.f9912a = str;
        }

        public String a() {
            return this.f9912a;
        }
    }

    public c(d dVar, Handler handler) {
        this.f9898a = dVar;
        if (dVar != null) {
            this.n = dVar.a();
            this.u = dVar.f();
            this.x = dVar.h();
            this.y = dVar.i();
            if (dVar.g() != null) {
                this.q = dVar.g();
            } else {
                this.q = com.ss.android.socialbase.downloader.downloader.b.x();
            }
        }
        i();
        this.m = com.ss.android.socialbase.downloader.downloader.b.p();
        this.o = com.ss.android.socialbase.downloader.downloader.b.v();
        this.p = com.ss.android.socialbase.downloader.downloader.b.w();
        this.r = new e(dVar, handler);
        this.s = com.ss.android.socialbase.downloader.downloader.b.i();
        this.f9908k = new AtomicBoolean(true);
    }

    private void A() throws com.ss.android.socialbase.downloader.d.a {
        if (TextUtils.isEmpty(this.n.u0())) {
            throw new com.ss.android.socialbase.downloader.d.a(1028, "download savePath can not be empty");
        } else if (!TextUtils.isEmpty(this.n.r0())) {
            File file = new File(this.n.u0());
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    throw new com.ss.android.socialbase.downloader.d.a(1030, "download savePath directory can not created");
                }
            } else if (!file.isDirectory()) {
                throw new com.ss.android.socialbase.downloader.d.a(1031, "download savePath is not a directory");
            }
        } else {
            throw new com.ss.android.socialbase.downloader.d.a(1029, "download name can not be empty");
        }
    }

    private void B() {
        try {
            this.m.e(this.n.q0());
            d.k.a.d.a.i.d.a(this.n);
            this.f9904g = false;
            this.n.f("");
            this.m.a(this.n);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        com.ss.android.socialbase.downloader.impls.a t;
        if (!s() && (t = com.ss.android.socialbase.downloader.downloader.b.t()) != null) {
            t.n(this.n.q0());
        }
    }

    private void h() {
        if (this.l != d.k.a.d.a.b.k.RUN_STATUS_RETRY_DELAY && this.s != null && this.n.M() && this.q.a(this.n.N(), this.n.d()) > 0) {
            this.l = d.k.a.d.a.b.k.RUN_STATUS_RETRY_DELAY;
        }
    }

    private void i() {
        com.ss.android.socialbase.downloader.f.c cVar = this.n;
        if (cVar != null) {
            int d2 = cVar.d() - this.n.N();
            if (d2 < 0) {
                d2 = 0;
            }
            AtomicInteger atomicInteger = this.f9900c;
            if (atomicInteger == null) {
                this.f9900c = new AtomicInteger(d2);
            } else {
                atomicInteger.set(d2);
            }
        }
    }

    private boolean j() {
        int A0 = this.n.A0();
        if (A0 == 1 || this.n.S()) {
            return true;
        }
        if (A0 == -2 || A0 == -4) {
            return false;
        }
        b(new com.ss.android.socialbase.downloader.d.a(1000, "The download Task can't start, because its status is not prepare:" + A0));
        return false;
    }

    private void k() throws com.ss.android.socialbase.downloader.d.b {
        try {
            int q0 = this.n.q0();
            if (this.m != null) {
                com.ss.android.socialbase.downloader.f.c c2 = this.m.c(q0);
                boolean z = true;
                if ((c2 == null || !c2.J()) && c2 != null) {
                    String u0 = this.n.u0();
                    String a2 = this.n.a();
                    this.n.a(c2, true);
                    if (u0.equals(c2.u0()) && d.k.a.d.a.i.d.a(c2, false, a2)) {
                        throw new com.ss.android.socialbase.downloader.d.b(c2.r0());
                    }
                    if (com.ss.android.socialbase.downloader.downloader.b.a(c2) != q0) {
                        try {
                            this.m.d(q0);
                        } catch (SQLiteException e2) {
                            e2.printStackTrace();
                        }
                    } else {
                        z = false;
                    }
                } else {
                    this.n.B();
                }
                if (z) {
                    try {
                        this.m.a(this.n);
                    } catch (SQLiteException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            i();
        } catch (com.ss.android.socialbase.downloader.d.b e4) {
            throw e4;
        } catch (Throwable th) {
            d dVar = this.f9898a;
            if (dVar != null && this.n != null) {
                d.k.a.d.a.f.a.a(dVar.e(), this.n, new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, d.k.a.d.a.i.d.b(th, "checkTaskCache")), this.n.A0());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8 A[Catch: all -> 0x0191, c -> 0x01a3, a -> 0x024b, TRY_LEAVE, TryCatch #3 {a -> 0x024b, blocks: (B:30:0x007f, B:35:0x00aa, B:37:0x00ae, B:39:0x00b6, B:41:0x00bf, B:43:0x00c5, B:47:0x00cf, B:49:0x00db, B:53:0x00eb, B:54:0x00f4, B:56:0x00f8, B:58:0x0107, B:59:0x0111, B:64:0x011e, B:73:0x014b, B:75:0x0151, B:80:0x0161, B:81:0x0167, B:86:0x0177, B:88:0x017b, B:89:0x017f, B:91:0x0187, B:92:0x0190), top: B:141:0x007f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0117 A[Catch: all -> 0x029a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x029a, blocks: (B:2:0x0000, B:4:0x000b, B:7:0x0011, B:8:0x0032, B:10:0x0036, B:11:0x003b, B:15:0x0047, B:18:0x0051, B:20:0x005f, B:21:0x0064, B:24:0x006c, B:25:0x0073, B:32:0x00a3, B:61:0x0117, B:66:0x013d, B:77:0x015a, B:83:0x0170, B:90:0x0182, B:105:0x01e1, B:128:0x027a, B:133:0x028a, B:94:0x0192, B:96:0x0198, B:98:0x01a4, B:100:0x01c4, B:102:0x01c9, B:104:0x01d1, B:106:0x01e6, B:108:0x01ea, B:110:0x01f2, B:111:0x0203, B:112:0x022a, B:114:0x024c, B:116:0x0252, B:118:0x025a, B:121:0x0263, B:123:0x0269, B:125:0x026f, B:126:0x0272, B:131:0x0281, B:132:0x0286, B:30:0x007f, B:35:0x00aa, B:37:0x00ae, B:39:0x00b6, B:41:0x00bf, B:43:0x00c5, B:47:0x00cf, B:49:0x00db, B:53:0x00eb, B:54:0x00f4, B:56:0x00f8, B:58:0x0107, B:59:0x0111, B:64:0x011e, B:73:0x014b, B:75:0x0151, B:80:0x0161, B:81:0x0167, B:86:0x0177, B:88:0x017b, B:89:0x017f, B:91:0x0187, B:92:0x0190), top: B:148:0x0000, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011e A[Catch: all -> 0x0191, c -> 0x01a3, a -> 0x024b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {a -> 0x024b, blocks: (B:30:0x007f, B:35:0x00aa, B:37:0x00ae, B:39:0x00b6, B:41:0x00bf, B:43:0x00c5, B:47:0x00cf, B:49:0x00db, B:53:0x00eb, B:54:0x00f4, B:56:0x00f8, B:58:0x0107, B:59:0x0111, B:64:0x011e, B:73:0x014b, B:75:0x0151, B:80:0x0161, B:81:0x0167, B:86:0x0177, B:88:0x017b, B:89:0x017f, B:91:0x0187, B:92:0x0190), top: B:141:0x007f, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l() {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.l():void");
    }

    private void m() {
        boolean z;
        boolean z2;
        int i2 = 0;
        boolean z3 = (this.l == d.k.a.d.a.b.k.RUN_STATUS_PAUSE || this.l == d.k.a.d.a.b.k.RUN_STATUS_CANCELED) ? false : true;
        try {
            z2 = t();
            z = false;
        } catch (Exception e2) {
            if (e2 instanceof com.ss.android.socialbase.downloader.d.a) {
                this.r.a((com.ss.android.socialbase.downloader.d.a) e2);
            } else {
                this.r.a(new com.ss.android.socialbase.downloader.d.a(1046, e2));
            }
            z2 = true;
            z = true;
        }
        if (z2 || z) {
            this.f9908k.set(false);
            if (z3) {
                try {
                    com.ss.android.socialbase.downloader.impls.a t = com.ss.android.socialbase.downloader.downloader.b.t();
                    if (t != null) {
                        t.d(this.n.q0());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    e0 e3 = this.f9898a.e();
                    com.ss.android.socialbase.downloader.f.c cVar = this.n;
                    com.ss.android.socialbase.downloader.d.a aVar = new com.ss.android.socialbase.downloader.d.a(1014, d.k.a.d.a.i.d.b(th, "removeDownloadRunnable"));
                    com.ss.android.socialbase.downloader.f.c cVar2 = this.n;
                    if (cVar2 != null) {
                        i2 = cVar2.A0();
                    }
                    d.k.a.d.a.f.a.a(e3, cVar, aVar, i2);
                }
            }
        } else {
            this.A = true;
            d.k.a.d.a.e.a.b(D, "jump to restart");
        }
    }

    private void n() {
        d.k.a.d.a.g.c cVar = this.w;
        if (cVar != null) {
            cVar.c();
            this.w = null;
        }
    }

    private void o() {
        d.k.a.d.a.g.e eVar = this.v;
        if (eVar != null) {
            eVar.d();
            this.v = null;
        }
    }

    private void p() {
        n();
        o();
    }

    private void q() throws com.ss.android.socialbase.downloader.d.a {
        if (this.f9902e == null) {
            return;
        }
        if (this.l == d.k.a.d.a.b.k.RUN_STATUS_CANCELED) {
            this.n.a(-4);
            this.f9902e.c();
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_PAUSE) {
            this.n.a(-2);
            this.f9902e.b();
        } else {
            this.f9902e.d();
        }
    }

    private boolean r() {
        return this.l == d.k.a.d.a.b.k.RUN_STATUS_CANCELED || this.l == d.k.a.d.a.b.k.RUN_STATUS_PAUSE;
    }

    private boolean s() {
        if (!r() && this.n.A0() != -2) {
            return false;
        }
        if (r()) {
            return true;
        }
        if (this.n.A0() == -2) {
            this.l = d.k.a.d.a.b.k.RUN_STATUS_PAUSE;
            return true;
        } else if (this.n.A0() != -4) {
            return true;
        } else {
            this.l = d.k.a.d.a.b.k.RUN_STATUS_CANCELED;
            return true;
        }
    }

    private boolean t() {
        d.k.a.d.a.g.a.e().b();
        if (this.l == d.k.a.d.a.b.k.RUN_STATUS_ERROR) {
            this.r.a(this.t);
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_CANCELED) {
            this.r.c();
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_PAUSE) {
            this.r.d();
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_END_RIGHT_NOW) {
            this.r.g();
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_END_FOR_FILE_EXIST) {
            try {
                this.r.a(this.C);
            } catch (com.ss.android.socialbase.downloader.d.a e2) {
                this.r.a(e2);
            }
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET) {
            this.r.a(this.t, false);
            return false;
        } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_WAITING_ASYNC_HANDLER) {
            return true;
        } else {
            if (this.l != d.k.a.d.a.b.k.RUN_STATUS_RETRY_DELAY || u()) {
                try {
                    if (!v()) {
                        return false;
                    }
                    this.r.f();
                } catch (Throwable th) {
                    b(new com.ss.android.socialbase.downloader.d.a(1008, d.k.a.d.a.i.d.b(th, "doTaskStatusHandle onComplete")));
                }
            } else {
                d.k.a.d.a.e.a.b(D, "doTaskStatusHandle retryDelay");
                w();
                return this.l == d.k.a.d.a.b.k.RUN_STATUS_RETRY_DELAY;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean u() {
        /*
            r7 = this;
            com.ss.android.socialbase.downloader.f.c r0 = r7.n
            int r0 = r0.K()
            r1 = 0
            r2 = 1
            if (r0 > r2) goto L_0x0028
            com.ss.android.socialbase.downloader.f.c r0 = r7.n
            long r3 = r0.q()
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0027
            com.ss.android.socialbase.downloader.f.c r0 = r7.n
            long r3 = r0.q()
            com.ss.android.socialbase.downloader.f.c r0 = r7.n
            long r5 = r0.s()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0027
            return r2
        L_0x0027:
            return r1
        L_0x0028:
            com.ss.android.socialbase.downloader.downloader.k r0 = r7.m
            com.ss.android.socialbase.downloader.f.c r3 = r7.n
            int r3 = r3.q0()
            java.util.List r0 = r0.i(r3)
            if (r0 == 0) goto L_0x0057
            int r3 = r0.size()
            if (r3 > r2) goto L_0x003d
            goto L_0x0057
        L_0x003d:
            java.util.Iterator r0 = r0.iterator()
        L_0x0041:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0056
            java.lang.Object r3 = r0.next()
            com.ss.android.socialbase.downloader.f.b r3 = (com.ss.android.socialbase.downloader.f.b) r3
            if (r3 == 0) goto L_0x0055
            boolean r3 = r3.j()
            if (r3 != 0) goto L_0x0041
        L_0x0055:
            return r1
        L_0x0056:
            return r2
        L_0x0057:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.u():boolean");
    }

    private boolean v() {
        if (this.n.c0()) {
            com.ss.android.socialbase.downloader.f.c cVar = this.n;
            cVar.c(cVar.q());
        }
        if (this.n.q() > 0) {
            if (this.n.m()) {
                return true;
            }
            if (this.n.s() > 0 && this.n.q() == this.n.s()) {
                return true;
            }
        }
        this.n.a(d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_RESTART);
        this.n.B();
        this.m.a(this.n);
        this.m.e(this.n.q0());
        d.k.a.d.a.i.d.a(this.n);
        return false;
    }

    private void w() {
        long a2 = this.q.a(this.n.N(), this.n.d());
        try {
            Intent intent = new Intent("com.ss.android.downloader.action.DOWNLOAD_WAKEUP");
            intent.putExtra("extra_download_id", this.n.q0());
            intent.setClass(com.ss.android.socialbase.downloader.downloader.b.y(), DownloadHandleService.class);
            if (Build.VERSION.SDK_INT >= 19) {
                this.s.setExact(2, SystemClock.elapsedRealtime() + a2, PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.y(), this.n.q0(), intent, 1073741824));
            } else {
                this.s.set(2, SystemClock.elapsedRealtime() + a2, PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.y(), this.n.q0(), intent, 1073741824));
            }
        } catch (Throwable th) {
            try {
                boolean z = false;
                if (th instanceof NoSuchMethodError) {
                    try {
                        Intent intent2 = new Intent("com.ss.android.downloader.action.DOWNLOAD_WAKEUP");
                        intent2.setClass(com.ss.android.socialbase.downloader.downloader.b.y(), DownloadHandleService.class);
                        intent2.putExtra("extra_download_id", this.n.q0());
                        this.s.set(2, SystemClock.elapsedRealtime() + a2, PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.y(), this.n.q0(), intent2, 1073741824));
                        z = true;
                    } catch (Throwable unused) {
                    }
                }
                if (!z) {
                    this.l = d.k.a.d.a.b.k.RUN_STATUS_NONE;
                }
            } finally {
                this.l = d.k.a.d.a.b.k.RUN_STATUS_RETRY_DELAY;
                this.n.a(j.DELAY_RETRY_WAITING);
                this.m.a(this.n);
            }
        }
    }

    private void x() throws C0305c, com.ss.android.socialbase.downloader.d.a {
        com.ss.android.socialbase.downloader.impls.a t;
        int q0 = this.n.q0();
        int a2 = com.ss.android.socialbase.downloader.downloader.b.a(this.n);
        if (!this.n.h0()) {
            com.ss.android.socialbase.downloader.f.c c2 = this.m.c(a2);
            if (!(c2 == null || (t = com.ss.android.socialbase.downloader.downloader.b.t()) == null || c2.q0() == q0 || !c2.a(this.n))) {
                if (!t.a(c2.q0())) {
                    List<com.ss.android.socialbase.downloader.f.b> i2 = this.m.i(a2);
                    d.k.a.d.a.i.d.a(this.n);
                    this.m.d(a2);
                    if (c2 != null && c2.F()) {
                        this.n.a(c2, false);
                        this.m.a(this.n);
                        if (i2 != null) {
                            for (com.ss.android.socialbase.downloader.f.b bVar : i2) {
                                bVar.b(q0);
                                this.m.a(bVar);
                            }
                        }
                        throw new C0305c("retry task because id generator changed");
                    }
                    return;
                }
                this.m.d(q0);
                throw new com.ss.android.socialbase.downloader.d.a(1025, "another same task is downloading");
            }
            return;
        }
        throw new com.ss.android.socialbase.downloader.d.a(1009, "file has downloaded");
    }

    private boolean y() {
        com.ss.android.socialbase.downloader.f.c cVar = this.n;
        if (cVar != null) {
            return (!this.f9904g || cVar.K() > 1) && this.f9905h && !this.f9907j;
        }
        return false;
    }

    private void z() throws com.ss.android.socialbase.downloader.d.g {
        if (this.n.H0() && !d.k.a.d.a.i.d.a(com.ss.android.socialbase.downloader.downloader.b.y(), "android.permission.ACCESS_NETWORK_STATE")) {
            throw new com.ss.android.socialbase.downloader.d.g(1019, String.format("download task need permission:%s", "android.permission.ACCESS_NETWORK_STATE"));
        } else if (!this.n.Z()) {
            throw new com.ss.android.socialbase.downloader.d.d();
        }
    }

    public void b() {
        this.l = d.k.a.d.a.b.k.RUN_STATUS_CANCELED;
        com.ss.android.socialbase.downloader.downloader.d dVar = this.f9902e;
        if (dVar != null) {
            dVar.c();
        } else {
            p();
            this.l = d.k.a.d.a.b.k.RUN_STATUS_CANCELED;
            m();
        }
        try {
            Iterator it = ((ArrayList) this.f9901d.clone()).iterator();
            while (it.hasNext()) {
                d.k.a.d.a.h.b bVar = (d.k.a.d.a.h.b) it.next();
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public d c() {
        return this.f9898a;
    }

    public boolean d() {
        return this.f9908k.get();
    }

    public int e() {
        return this.n.q0();
    }

    public void f() {
        this.r.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[LOOP:0: B:19:0x0042->B:46:0x0042, LOOP_START] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.n.a(list);
            com.ss.android.socialbase.downloader.impls.a t = com.ss.android.socialbase.downloader.downloader.b.t();
            if (t != null) {
                t.n(this.n.q0());
            }
        }
    }

    public void a() {
        this.l = d.k.a.d.a.b.k.RUN_STATUS_PAUSE;
        com.ss.android.socialbase.downloader.downloader.d dVar = this.f9902e;
        if (dVar != null) {
            dVar.b();
        } else {
            p();
            this.l = d.k.a.d.a.b.k.RUN_STATUS_PAUSE;
            m();
        }
        try {
            Iterator it = ((ArrayList) this.f9901d.clone()).iterator();
            while (it.hasNext()) {
                d.k.a.d.a.h.b bVar = (d.k.a.d.a.h.b) it.next();
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean c(com.ss.android.socialbase.downloader.d.a aVar) {
        AtomicInteger atomicInteger = this.f9900c;
        boolean z = true;
        if (atomicInteger != null) {
            if (atomicInteger.get() <= 0) {
                if (this.n.i0()) {
                    this.f9900c.set(this.n.d());
                } else if (aVar == null || aVar.getCause() == null || !(aVar.getCause() instanceof SSLHandshakeException) || !this.n.k0()) {
                    b(new com.ss.android.socialbase.downloader.d.a(aVar.a(), String.format("retry for exception, but current retry time : %s , retry Time %s all used, last error is %s", String.valueOf(this.f9900c), String.valueOf(this.n.d()), aVar.b())));
                    return true;
                } else {
                    this.f9900c.set(this.n.d());
                    this.n.f(true);
                }
                z = false;
            }
            if (this.l != d.k.a.d.a.b.k.RUN_STATUS_RETRY_DELAY && z) {
                this.n.e(this.f9900c.decrementAndGet());
            }
            return false;
        }
        b(new com.ss.android.socialbase.downloader.d.a(1043, "retry for exception, but retain retry time is null, last error is :" + aVar.b()));
        return true;
    }

    private com.ss.android.socialbase.downloader.f.b b(long j2) {
        return new b.C0146b(this.n.q0()).a(-1).a(0L).e(j2).b(j2).c(0L).d(this.n.s() - j2).a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        if (r9 <= 0) goto L_0x0057;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int a(long r7, java.util.List<com.ss.android.socialbase.downloader.f.b> r9) {
        /*
            r6 = this;
            boolean r0 = r6.y()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0057
            boolean r0 = r6.f9904g
            if (r0 == 0) goto L_0x001a
            if (r9 == 0) goto L_0x0013
            int r9 = r9.size()
            goto L_0x0055
        L_0x0013:
            com.ss.android.socialbase.downloader.f.c r9 = r6.n
            int r9 = r9.K()
            goto L_0x0055
        L_0x001a:
            com.ss.android.socialbase.downloader.downloader.i r9 = r6.u
            if (r9 == 0) goto L_0x0023
            int r9 = r9.a(r7)
            goto L_0x0029
        L_0x0023:
            com.ss.android.socialbase.downloader.downloader.i r9 = r6.o
            int r9 = r9.a(r7)
        L_0x0029:
            d.k.a.d.a.g.g r0 = d.k.a.d.a.g.g.b()
            d.k.a.d.a.g.h r0 = r0.a()
            java.lang.String r3 = d.k.a.d.a.h.c.D
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r5 = r0.name()
            r4[r1] = r5
            java.lang.String r5 = "NetworkQuality is : %s"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            d.k.a.d.a.e.a.b(r3, r4)
            com.ss.android.socialbase.downloader.f.c r3 = r6.n
            java.lang.String r4 = r0.name()
            r3.d(r4)
            com.ss.android.socialbase.downloader.downloader.h r3 = r6.p
            if (r3 == 0) goto L_0x0055
            int r9 = r3.a(r9, r0)
        L_0x0055:
            if (r9 > 0) goto L_0x0058
        L_0x0057:
            r9 = 1
        L_0x0058:
            boolean r0 = d.k.a.d.a.e.a.a()
            if (r0 == 0) goto L_0x0081
            java.lang.String r0 = d.k.a.d.a.h.c.D
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = java.lang.String.valueOf(r9)
            r3[r1] = r4
            com.ss.android.socialbase.downloader.f.c r1 = r6.n
            java.lang.String r1 = r1.r0()
            r3[r2] = r1
            r1 = 2
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r3[r1] = r7
            java.lang.String r7 = "chunk count : %s for %s contentLen:%s"
            java.lang.String r7 = java.lang.String.format(r7, r3)
            d.k.a.d.a.e.a.b(r0, r7)
        L_0x0081:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.a(long, java.util.List):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(java.util.List<com.ss.android.socialbase.downloader.f.b> r8) {
        /*
            r7 = this;
            com.ss.android.socialbase.downloader.f.c r0 = r7.n
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            int r0 = r0.K()
            r1 = 0
            r2 = 1
            if (r0 <= r2) goto L_0x000f
            r3 = 1
            goto L_0x0010
        L_0x000f:
            r3 = 0
        L_0x0010:
            com.ss.android.socialbase.downloader.f.c r4 = r7.n
            boolean r4 = r4.F()
            r5 = 0
            if (r4 == 0) goto L_0x0030
            if (r3 == 0) goto L_0x0029
            if (r8 == 0) goto L_0x0030
            int r3 = r8.size()
            if (r0 != r3) goto L_0x0030
            long r3 = d.k.a.d.a.i.d.b(r8)
            goto L_0x0031
        L_0x0029:
            com.ss.android.socialbase.downloader.f.c r8 = r7.n
            long r3 = r8.q()
            goto L_0x0031
        L_0x0030:
            r3 = r5
        L_0x0031:
            com.ss.android.socialbase.downloader.f.c r8 = r7.n
            r8.a(r3)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x003b
            r1 = 1
        L_0x003b:
            r7.f9904g = r1
            boolean r8 = r7.f9904g
            if (r8 != 0) goto L_0x0051
            com.ss.android.socialbase.downloader.downloader.k r8 = r7.m
            com.ss.android.socialbase.downloader.f.c r0 = r7.n
            int r0 = r0.q0()
            r8.e(r0)
            com.ss.android.socialbase.downloader.f.c r8 = r7.n
            d.k.a.d.a.i.d.a(r8)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.b(java.util.List):void");
    }

    private void a(String str, List<com.ss.android.socialbase.downloader.f.e> list) throws com.ss.android.socialbase.downloader.d.a, C0305c {
        if (this.v == null) {
            try {
                try {
                    this.v = com.ss.android.socialbase.downloader.downloader.b.a(this.n.y0(), this.n.c(), str, list);
                    a(this.v);
                    if (this.v == null) {
                        throw new com.ss.android.socialbase.downloader.d.a(1022, new IOException("download can't continue, firstConnection is null"));
                    }
                } catch (com.ss.android.socialbase.downloader.d.a e2) {
                    throw e2;
                }
            }
        }
    }

    @Override // d.k.a.d.a.h.e
    public void b(com.ss.android.socialbase.downloader.d.a aVar) {
        String str = D;
        d.k.a.d.a.e.a.b(str, "onError:" + aVar.getMessage());
        this.l = d.k.a.d.a.b.k.RUN_STATUS_ERROR;
        this.t = aVar;
        try {
            Iterator it = ((ArrayList) this.f9901d.clone()).iterator();
            while (it.hasNext()) {
                d.k.a.d.a.h.b bVar = (d.k.a.d.a.h.b) it.next();
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private List<com.ss.android.socialbase.downloader.f.e> a(com.ss.android.socialbase.downloader.f.b bVar) {
        return d.k.a.d.a.i.d.a(this.n.b(), this.n.t(), bVar);
    }

    private long a(List<com.ss.android.socialbase.downloader.f.b> list) {
        if (!this.f9904g || list == null || list.isEmpty()) {
            return -1L;
        }
        long j2 = -1;
        for (com.ss.android.socialbase.downloader.f.b bVar : list) {
            if (bVar != null && (bVar.o() <= bVar.q() || bVar.q() == 0)) {
                if (j2 == -1 || j2 > bVar.o()) {
                    j2 = bVar.o();
                }
            }
        }
        return j2;
    }

    private void a(int i2, List<com.ss.android.socialbase.downloader.f.b> list) throws com.ss.android.socialbase.downloader.d.a {
        if (list.size() == i2) {
            a(list, this.n.s());
            return;
        }
        throw new com.ss.android.socialbase.downloader.d.a(1033, new IllegalArgumentException());
    }

    private void a(long j2, int i2) throws com.ss.android.socialbase.downloader.d.a {
        long j3 = j2 / i2;
        int q0 = this.n.q0();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        long j4 = 0;
        while (i3 < i2) {
            com.ss.android.socialbase.downloader.f.b a2 = new b.C0146b(q0).a(i3).a(j4).e(j4).b(j4).c(i3 == i2 + (-1) ? 0L : (j4 + j3) - 1).a();
            arrayList.add(a2);
            this.m.a(a2);
            j4 += j3;
            i3++;
        }
        this.n.b(i2);
        this.m.a(q0, i2);
        a(arrayList, j2);
    }

    private void a(List<com.ss.android.socialbase.downloader.f.b> list, long j2) throws com.ss.android.socialbase.downloader.d.a {
        long j3;
        for (com.ss.android.socialbase.downloader.f.b bVar : list) {
            if (bVar != null) {
                if (bVar.q() == 0) {
                    j3 = j2 - bVar.o();
                } else {
                    j3 = (bVar.q() - bVar.o()) + 1;
                }
                if (j3 > 0) {
                    bVar.a(j3);
                    if (!this.n.j() || this.v == null || this.n.l()) {
                        this.f9901d.add(new d.k.a.d.a.h.b(bVar, this.f9898a, this));
                    } else if (bVar.t() == 0) {
                        this.f9901d.add(new d.k.a.d.a.h.b(bVar, this.f9898a, this.v, this));
                    } else if (bVar.t() > 0) {
                        this.f9901d.add(new d.k.a.d.a.h.b(bVar, this.f9898a, this));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(this.f9901d.size());
        Iterator<d.k.a.d.a.h.b> it = this.f9901d.iterator();
        while (it.hasNext()) {
            d.k.a.d.a.h.b next = it.next();
            if (this.l == d.k.a.d.a.b.k.RUN_STATUS_CANCELED) {
                next.b();
            } else if (this.l == d.k.a.d.a.b.k.RUN_STATUS_PAUSE) {
                next.a();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (!s()) {
            try {
                com.ss.android.socialbase.downloader.impls.e.b(arrayList);
            } catch (InterruptedException e2) {
                throw new com.ss.android.socialbase.downloader.d.a(1020, e2);
            }
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.b bVar, d.k.a.d.a.g.e eVar) throws com.ss.android.socialbase.downloader.d.a {
        bVar.a(this.n.s() - bVar.o());
        this.n.b(1);
        this.m.a(this.n.q0(), 1);
        this.f9902e = new com.ss.android.socialbase.downloader.downloader.d(this.n, eVar, bVar, this);
        q();
    }

    private void a(long j2, String str, String str2) throws com.ss.android.socialbase.downloader.d.a {
        if (!d.k.a.d.a.i.d.a(j2)) {
            f a2 = d.k.a.d.a.i.d.a(str, str2);
            try {
                long length = j2 - new File(str, str2).length();
                long b2 = d.k.a.d.a.i.d.b(str);
                if (b2 >= length) {
                    if (!this.n.w() && length > d.k.a.d.a.i.d.a()) {
                        throw new com.ss.android.socialbase.downloader.d.f(d.k.a.d.a.i.d.a(), length);
                    }
                    try {
                        a2.b(j2);
                        if (a2 != null) {
                            try {
                                a2.b();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    } catch (IOException e3) {
                        throw new com.ss.android.socialbase.downloader.d.a(1040, e3);
                    }
                } else {
                    throw new com.ss.android.socialbase.downloader.d.e(b2, length);
                }
            } catch (Throwable th) {
                if (a2 != null) {
                    try {
                        a2.b();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
    }

    private boolean a(int i2, String str, String str2) {
        if (i2 == 412) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2) || (!this.f9906i && !this.f9905h)) {
            return (i2 == 201 || i2 == 416) && this.n.q() > 0;
        }
        return true;
    }

    private void a(String str, String str2) throws C0305c {
        this.m.e(this.n.q0());
        d.k.a.d.a.i.d.a(this.n);
        this.f9904g = false;
        this.n.f(str);
        this.m.a(this.n);
        throw new C0305c(str2);
    }

    private void a(d.k.a.d.a.g.c cVar, long j2) throws com.ss.android.socialbase.downloader.d.a, C0305c {
        if (cVar != null) {
            try {
                int b2 = cVar.b();
                this.f9905h = d.k.a.d.a.i.d.a(b2);
                this.f9906i = d.k.a.d.a.i.d.b(b2);
                String t = this.n.t();
                String a2 = cVar.a("Etag");
                if (a(b2, t, a2)) {
                    if (cVar instanceof d.k.a.d.a.g.e) {
                        if (!TextUtils.isEmpty(t) && t.equals(a2)) {
                            a2 = "";
                        }
                        a(a2, "eTag of server file changed");
                    } else {
                        throw new com.ss.android.socialbase.downloader.d.c(g.REPORT_ILLEGAL_ID, b2, "");
                    }
                }
                if (!this.f9905h && !this.f9906i) {
                    if (b2 == 403) {
                        throw new com.ss.android.socialbase.downloader.d.a(1047, "response code error : 403");
                    }
                    throw new com.ss.android.socialbase.downloader.d.c(1004, b2, "response code error : " + b2);
                }
                if (this.f9906i && j2 > 0) {
                    if (cVar instanceof d.k.a.d.a.g.e) {
                        a("", "http head request not support");
                    } else {
                        throw new com.ss.android.socialbase.downloader.d.a(1004, "isResponseFromBegin but firstOffset > 0");
                    }
                }
                long a3 = d.k.a.d.a.i.d.a(cVar);
                String a4 = TextUtils.isEmpty(this.n.r0()) ? d.k.a.d.a.i.d.a(cVar, this.n.t0()) : "";
                this.f9907j = d.k.a.d.a.i.d.a(a3);
                if (!this.f9907j && a3 == 0 && !(cVar instanceof d.k.a.d.a.g.e)) {
                    throw new com.ss.android.socialbase.downloader.d.a(1004, "");
                }
                if (!this.f9907j) {
                    a3 += j2;
                }
                if (!s()) {
                    this.r.a(a3, a2, a4);
                }
            } catch (com.ss.android.socialbase.downloader.d.a e2) {
                throw e2;
            } catch (C0305c e3) {
                throw e3;
            } catch (Throwable th) {
                d.k.a.d.a.i.d.a(th, "HandleFirstConnection");
            }
        }
    }

    @Override // d.k.a.d.a.h.e
    public boolean a(long j2) {
        return this.r.a(j2);
    }

    @Override // d.k.a.d.a.h.e
    public void a(d.k.a.d.a.h.b bVar) {
        if (!this.f9903f) {
            synchronized (this) {
                this.f9901d.remove(bVar);
            }
        }
    }

    @Override // d.k.a.d.a.h.e
    public boolean a(com.ss.android.socialbase.downloader.d.a aVar) {
        if (d.k.a.d.a.i.d.b(aVar)) {
            if (this.f9903f && !this.f9899b) {
                d.k.a.d.a.i.d.a(this.n);
                this.f9899b = true;
            }
            return true;
        }
        AtomicInteger atomicInteger = this.f9900c;
        return ((atomicInteger != null && atomicInteger.get() > 0) || this.n.j0() || (aVar != null && aVar.getCause() != null && (aVar.getCause() instanceof SSLHandshakeException) && this.n.k0())) && (aVar == null || !(aVar instanceof com.ss.android.socialbase.downloader.d.g));
    }

    @Override // d.k.a.d.a.h.e
    public void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        d.k.a.d.a.e.a.b(D, "onAllChunkRetryWithReset");
        this.l = d.k.a.d.a.b.k.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET;
        this.t = aVar;
        try {
            Iterator it = ((ArrayList) this.f9901d.clone()).iterator();
            while (it.hasNext()) {
                d.k.a.d.a.h.b bVar = (d.k.a.d.a.h.b) it.next();
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        boolean z2 = false;
        if (z) {
            z2 = c(aVar);
        }
        if (!z2) {
            B();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010d  */
    @Override // d.k.a.d.a.h.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.android.socialbase.downloader.d.h a(com.ss.android.socialbase.downloader.d.a r8, long r9) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.a(com.ss.android.socialbase.downloader.d.a, long):com.ss.android.socialbase.downloader.d.h");
    }

    @Override // d.k.a.d.a.h.e
    public synchronized com.ss.android.socialbase.downloader.f.b a(int i2) {
        com.ss.android.socialbase.downloader.f.b a2;
        if (this.n.K() < 2) {
            return null;
        }
        List<com.ss.android.socialbase.downloader.f.b> i3 = this.m.i(this.n.q0());
        if (i3 != null && !i3.isEmpty()) {
            for (int i4 = 0; i4 < i3.size(); i4++) {
                com.ss.android.socialbase.downloader.f.b bVar = i3.get(i4);
                if (!(bVar == null || (a2 = a(bVar, i2)) == null)) {
                    return a2;
                }
            }
            return null;
        }
        return null;
    }

    @Override // d.k.a.d.a.h.e
    public void a(d.k.a.d.a.g.c cVar) {
        if (cVar != null) {
            try {
                int b2 = cVar.b();
                this.n.d(b2);
                this.n.e(d.k.a.d.a.i.b.a(b2));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
        if (r9.g() != false) goto L_0x006e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ss.android.socialbase.downloader.f.b a(com.ss.android.socialbase.downloader.f.b r9, int r10) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.c.a(com.ss.android.socialbase.downloader.f.b, int):com.ss.android.socialbase.downloader.f.b");
    }
}
