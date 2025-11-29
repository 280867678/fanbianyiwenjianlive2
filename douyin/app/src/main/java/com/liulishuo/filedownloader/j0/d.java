package com.liulishuo.filedownloader.j0;

import com.liulishuo.filedownloader.c0;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.j0.a;
import com.liulishuo.filedownloader.j0.b;
import com.liulishuo.filedownloader.j0.e;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.f;
import com.liulishuo.filedownloader.n0.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DownloadLaunchRunnable.java */
/* loaded from: classes2.dex */
public class d implements Runnable, h {
    private static final int P0 = 416;
    private static final int Q0 = -1;
    private static final ThreadPoolExecutor R0 = com.liulishuo.filedownloader.n0.c.a("ConnectionBlock");
    private final ArrayList<e> A0;
    private e B0;
    private boolean C0;
    private boolean D0;
    private boolean E0;
    private boolean F0;
    private final AtomicBoolean G0;
    private volatile boolean H0;
    private volatile boolean I0;
    private volatile Exception J0;
    private String K0;
    private long L0;
    private long M0;
    private long N0;
    private long O0;
    private final f o0;
    private final int p0;
    private final FileDownloadModel q0;
    private final FileDownloadHeader r0;
    private final boolean s0;
    private final boolean t0;
    private final com.liulishuo.filedownloader.i0.a u0;
    private final c0 v0;
    private boolean w0;
    int x0;
    private boolean y0;
    private final boolean z0;

    /* compiled from: DownloadLaunchRunnable.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private FileDownloadModel f7905a;

        /* renamed from: b  reason: collision with root package name */
        private FileDownloadHeader f7906b;

        /* renamed from: c  reason: collision with root package name */
        private c0 f7907c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f7908d;
        private Integer e;
        private Boolean f;
        private Boolean g;
        private Integer h;

        public b a(FileDownloadModel fileDownloadModel) {
            this.f7905a = fileDownloadModel;
            return this;
        }

        public b b(Boolean bool) {
            this.g = bool;
            return this;
        }

        public b c(Integer num) {
            this.f7908d = num;
            return this;
        }

        public b a(FileDownloadHeader fileDownloadHeader) {
            this.f7906b = fileDownloadHeader;
            return this;
        }

        public b b(Integer num) {
            this.h = num;
            return this;
        }

        public b a(c0 c0Var) {
            this.f7907c = c0Var;
            return this;
        }

        public b a(Integer num) {
            this.e = num;
            return this;
        }

        public b a(Boolean bool) {
            this.f = bool;
            return this;
        }

        public d a() {
            c0 c0Var;
            Integer num;
            FileDownloadModel fileDownloadModel = this.f7905a;
            if (fileDownloadModel != null && (c0Var = this.f7907c) != null && (num = this.f7908d) != null && this.e != null && this.f != null && this.g != null && this.h != null) {
                return new d(fileDownloadModel, this.f7906b, c0Var, num.intValue(), this.e.intValue(), this.f.booleanValue(), this.g.booleanValue(), this.h.intValue());
            }
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadLaunchRunnable.java */
    /* loaded from: classes2.dex */
    public class c extends Throwable {
        c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.j0.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0264d extends Throwable {
        C0264d() {
        }
    }

    static d a(f fVar, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, c0 c0Var, int i, int i2, boolean z, boolean z2, int i3) {
        return new d(fVar, fileDownloadModel, fileDownloadHeader, c0Var, i, i2, z, z2, i3);
    }

    private int b(long j) {
        if (!j()) {
            return 1;
        }
        if (this.D0) {
            return this.q0.d();
        }
        return com.liulishuo.filedownloader.j0.c.i().a(this.q0.h(), this.q0.o(), this.q0.i(), j);
    }

    private void c(long j) throws IOException, IllegalAccessException {
        com.liulishuo.filedownloader.j0.b bVar;
        if (!this.E0) {
            this.q0.b(0L);
            bVar = b.C0263b.a(j);
        } else {
            bVar = b.C0263b.a(this.q0.j(), this.q0.j(), j - this.q0.j());
        }
        this.B0 = new e.b().a(this.q0.h()).a((Integer) (-1)).a(this).c(this.q0.o()).a(this.q0.e()).a(this.r0).a(this.t0).a(bVar).b(this.q0.m()).a();
        this.q0.a(1);
        this.u0.a(this.q0.h(), 1);
        if (this.H0) {
            this.q0.a((byte) -2);
            this.B0.b();
            return;
        }
        this.B0.run();
    }

    private void g() throws C0264d, c {
        int h = this.q0.h();
        if (this.q0.r()) {
            String l = this.q0.l();
            int c2 = h.c(this.q0.o(), l);
            if (!com.liulishuo.filedownloader.n0.d.a(h, l, this.s0, false)) {
                FileDownloadModel e = this.u0.e(c2);
                if (e != null) {
                    if (!com.liulishuo.filedownloader.n0.d.a(h, e, this.v0, false)) {
                        List<com.liulishuo.filedownloader.model.a> d2 = this.u0.d(c2);
                        this.u0.remove(c2);
                        this.u0.b(c2);
                        h.e(this.q0.l());
                        if (h.a(c2, e)) {
                            this.q0.b(e.j());
                            this.q0.c(e.n());
                            this.q0.a(e.e());
                            this.q0.a(e.d());
                            this.u0.b(this.q0);
                            if (d2 != null) {
                                for (com.liulishuo.filedownloader.model.a aVar : d2) {
                                    aVar.a(h);
                                    this.u0.a(aVar);
                                }
                            }
                            throw new C0264d();
                        }
                    } else {
                        this.u0.remove(h);
                        this.u0.b(h);
                        throw new c();
                    }
                }
                if (com.liulishuo.filedownloader.n0.d.a(h, this.q0.j(), this.q0.m(), l, this.v0)) {
                    this.u0.remove(h);
                    this.u0.b(h);
                    throw new c();
                }
                return;
            }
            this.u0.remove(h);
            this.u0.b(h);
            throw new c();
        }
    }

    private void h() throws FileDownloadGiveUpRetryException {
        if (this.t0 && !h.a("android.permission.ACCESS_NETWORK_STATE")) {
            throw new FileDownloadGiveUpRetryException(h.a("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.q0.h()), "android.permission.ACCESS_NETWORK_STATE"));
        } else if (this.t0 && h.f()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    private int i() {
        return 5;
    }

    private boolean j() {
        return (!this.D0 || this.q0.d() > 1) && this.E0 && this.z0 && !this.F0;
    }

    private void k() throws IOException, C0264d, IllegalAccessException, FileDownloadSecurityException {
        com.liulishuo.filedownloader.j0.b bVar;
        com.liulishuo.filedownloader.h0.b bVar2 = null;
        try {
            if (this.y0) {
                bVar = b.C0263b.b();
            } else {
                bVar = b.C0263b.a();
            }
            com.liulishuo.filedownloader.j0.a a2 = new a.b().a(this.q0.h()).b(this.q0.o()).a(this.q0.e()).a(this.r0).a(bVar).a();
            bVar2 = a2.a();
            a(a2.d(), a2, bVar2);
        } finally {
            if (bVar2 != null) {
                bVar2.e();
            }
        }
    }

    public boolean d() {
        return this.G0.get() || this.o0.b();
    }

    public void e() {
        this.H0 = true;
        e eVar = this.B0;
        if (eVar != null) {
            eVar.b();
        }
        Iterator it = ((ArrayList) this.A0.clone()).iterator();
        while (it.hasNext()) {
            e eVar2 = (e) it.next();
            if (eVar2 != null) {
                eVar2.b();
            }
        }
    }

    public void f() {
        a(this.u0.d(this.q0.h()));
        this.o0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c3 A[Catch: all -> 0x01f8, TryCatch #13 {all -> 0x01f8, blocks: (B:3:0x0003, B:6:0x0012, B:8:0x001a, B:10:0x001e, B:11:0x0030, B:23:0x008d, B:25:0x0091, B:26:0x0096, B:28:0x009a, B:30:0x009e, B:37:0x00c6, B:39:0x00e2, B:46:0x0100, B:56:0x0136, B:58:0x013a, B:68:0x015f, B:70:0x0165, B:71:0x0169, B:73:0x0172, B:74:0x0176, B:75:0x017a, B:76:0x018d, B:77:0x018e, B:90:0x01bd, B:92:0x01c3, B:93:0x01c8), top: B:131:0x0003, inners: #16, #12, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01da  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.d.run():void");
    }

    private d(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, c0 c0Var, int i, int i2, boolean z, boolean z2, int i3) {
        this.p0 = 5;
        this.y0 = false;
        this.A0 = new ArrayList<>(5);
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.G0 = new AtomicBoolean(true);
        this.H0 = false;
        this.w0 = false;
        this.q0 = fileDownloadModel;
        this.r0 = fileDownloadHeader;
        this.s0 = z;
        this.t0 = z2;
        this.u0 = com.liulishuo.filedownloader.j0.c.i().a();
        this.z0 = com.liulishuo.filedownloader.j0.c.i().e();
        this.v0 = c0Var;
        this.x0 = i3;
        this.o0 = new f(fileDownloadModel, i3, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(java.util.List<com.liulishuo.filedownloader.model.a> r11) {
        /*
            r10 = this;
            com.liulishuo.filedownloader.model.FileDownloadModel r0 = r10.q0
            int r0 = r0.d()
            com.liulishuo.filedownloader.model.FileDownloadModel r1 = r10.q0
            java.lang.String r1 = r1.m()
            com.liulishuo.filedownloader.model.FileDownloadModel r2 = r10.q0
            java.lang.String r2 = r2.l()
            r3 = 0
            r4 = 1
            if (r0 <= r4) goto L_0x0018
            r5 = 1
            goto L_0x0019
        L_0x0018:
            r5 = 0
        L_0x0019:
            boolean r6 = r10.y0
            r7 = 0
            if (r6 == 0) goto L_0x0021
        L_0x001f:
            r5 = r7
            goto L_0x0058
        L_0x0021:
            if (r5 == 0) goto L_0x0028
            boolean r6 = r10.z0
            if (r6 != 0) goto L_0x0028
            goto L_0x001f
        L_0x0028:
            com.liulishuo.filedownloader.model.FileDownloadModel r6 = r10.q0
            int r6 = r6.h()
            com.liulishuo.filedownloader.model.FileDownloadModel r9 = r10.q0
            boolean r6 = com.liulishuo.filedownloader.n0.h.a(r6, r9)
            if (r6 == 0) goto L_0x001f
            boolean r6 = r10.z0
            if (r6 != 0) goto L_0x0044
            java.io.File r11 = new java.io.File
            r11.<init>(r1)
            long r5 = r11.length()
            goto L_0x0058
        L_0x0044:
            if (r5 == 0) goto L_0x0052
            int r5 = r11.size()
            if (r0 == r5) goto L_0x004d
            goto L_0x001f
        L_0x004d:
            long r5 = com.liulishuo.filedownloader.model.a.a(r11)
            goto L_0x0058
        L_0x0052:
            com.liulishuo.filedownloader.model.FileDownloadModel r11 = r10.q0
            long r5 = r11.j()
        L_0x0058:
            com.liulishuo.filedownloader.model.FileDownloadModel r11 = r10.q0
            r11.b(r5)
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 <= 0) goto L_0x0062
            r3 = 1
        L_0x0062:
            r10.D0 = r3
            boolean r11 = r10.D0
            if (r11 != 0) goto L_0x0076
            com.liulishuo.filedownloader.i0.a r11 = r10.u0
            com.liulishuo.filedownloader.model.FileDownloadModel r0 = r10.q0
            int r0 = r0.h()
            r11.b(r0)
            com.liulishuo.filedownloader.n0.h.a(r2, r1)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.d.a(java.util.List):void");
    }

    @Override // com.liulishuo.filedownloader.j0.h
    public void b(Exception exc) {
        if (!this.H0) {
            int i = this.x0;
            this.x0 = i - 1;
            if (i < 0) {
                com.liulishuo.filedownloader.n0.e.b(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(this.x0), Integer.valueOf(this.q0.h()));
            }
            this.o0.a(exc, this.x0);
        } else if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.q0.h()));
        }
    }

    public int b() {
        return this.q0.h();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r18, com.liulishuo.filedownloader.j0.a r19, com.liulishuo.filedownloader.h0.b r20) throws java.io.IOException, com.liulishuo.filedownloader.j0.d.C0264d, java.lang.IllegalArgumentException, com.liulishuo.filedownloader.exception.FileDownloadSecurityException {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.d.a(java.util.Map, com.liulishuo.filedownloader.j0.a, com.liulishuo.filedownloader.h0.b):void");
    }

    private d(f fVar, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, c0 c0Var, int i, int i2, boolean z, boolean z2, int i3) {
        this.p0 = 5;
        this.y0 = false;
        this.A0 = new ArrayList<>(5);
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.G0 = new AtomicBoolean(true);
        this.H0 = false;
        this.w0 = false;
        this.q0 = fileDownloadModel;
        this.r0 = fileDownloadHeader;
        this.s0 = z;
        this.t0 = z2;
        this.u0 = com.liulishuo.filedownloader.j0.c.i().a();
        this.z0 = com.liulishuo.filedownloader.j0.c.i().e();
        this.v0 = c0Var;
        this.x0 = i3;
        this.o0 = fVar;
    }

    @Override // com.liulishuo.filedownloader.j0.h
    public boolean c(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.C0 && code == P0 && !this.w0) {
                h.a(this.q0.l(), this.q0.m());
                this.w0 = true;
                return true;
            }
        }
        return this.x0 > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    public String c() {
        return this.q0.m();
    }

    private void a(int i, List<com.liulishuo.filedownloader.model.a> list) throws InterruptedException {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        a(list, this.q0.n());
    }

    private void a(long j, int i) throws InterruptedException {
        long j2 = j / i;
        int h = this.q0.h();
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? -1L : (j3 + j2) - 1;
            com.liulishuo.filedownloader.model.a aVar = new com.liulishuo.filedownloader.model.a();
            aVar.a(h);
            aVar.b(i2);
            aVar.c(j3);
            aVar.a(j3);
            aVar.b(j4);
            arrayList.add(aVar);
            this.u0.a(aVar);
            j3 += j2;
            i2++;
        }
        this.q0.a(i);
        this.u0.a(h, i);
        a(arrayList, j);
    }

    private void a(List<com.liulishuo.filedownloader.model.a> list, long j) throws InterruptedException {
        long j2;
        int h = this.q0.h();
        String str = this.q0.e();
        String str2 = this.K0;
        if (str2 == null) {
            str2 = this.q0.o();
        }
        String m = this.q0.m();
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(h), Long.valueOf(j));
        }
        boolean z = this.D0;
        long j3 = 0;
        long j4 = 0;
        for (com.liulishuo.filedownloader.model.a aVar : list) {
            if (aVar.b() == -1) {
                j2 = j - aVar.a();
            } else {
                j2 = (aVar.b() - aVar.a()) + 1;
            }
            j4 += aVar.a() - aVar.e();
            if (j2 != j3) {
                e.b bVar = new e.b();
                com.liulishuo.filedownloader.j0.b a2 = b.C0263b.a(aVar.e(), aVar.a(), aVar.b(), j2);
                e.b c2 = bVar.a(h).a(Integer.valueOf(aVar.d())).a(this).c(str2);
                if (!z) {
                    str = null;
                }
                e a3 = c2.a(str).a(this.r0).a(this.t0).a(a2).b(m).a();
                if (com.liulishuo.filedownloader.n0.e.f7971a) {
                    com.liulishuo.filedownloader.n0.e.a(this, "enable multiple connection: %s", aVar);
                }
                if (a3 != null) {
                    this.A0.add(a3);
                } else {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
            } else if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(aVar.c()), Integer.valueOf(aVar.d()));
            }
            j3 = 0;
        }
        if (j4 != this.q0.j()) {
            com.liulishuo.filedownloader.n0.e.e(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.q0.j()), Long.valueOf(j4));
            this.q0.b(j4);
        }
        ArrayList arrayList = new ArrayList(this.A0.size());
        Iterator<e> it = this.A0.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (this.H0) {
                next.b();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (this.H0) {
            this.q0.a((byte) -2);
            return;
        }
        List<Future> invokeAll = R0.invokeAll(arrayList);
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            for (Future future : invokeAll) {
                com.liulishuo.filedownloader.n0.e.a(this, "finish sub-task for [%d] %B %B", Integer.valueOf(h), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    private void a(long j, String str) throws IOException, IllegalAccessException {
        com.liulishuo.filedownloader.m0.a aVar = null;
        if (j != -1) {
            try {
                aVar = h.d(this.q0.m());
                long length = new File(str).length();
                long j2 = j - length;
                long i = h.i(str);
                if (i < j2) {
                    throw new FileDownloadOutOfSpaceException(i, j2, length);
                } else if (!f.a().f) {
                    aVar.a(j);
                }
            } finally {
                if (0 != 0) {
                    aVar.close();
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.j0.h
    public void a(long j) {
        if (!this.H0) {
            this.o0.a(j);
        }
    }

    @Override // com.liulishuo.filedownloader.j0.h
    public void a(e eVar, long j, long j2) {
        if (!this.H0) {
            int i = eVar.v0;
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.q0.n()));
            }
            if (!this.C0) {
                synchronized (this.A0) {
                    this.A0.remove(eVar);
                }
            } else if (j != 0 && j2 != this.q0.n()) {
                com.liulishuo.filedownloader.n0.e.b(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.q0.n()), Integer.valueOf(this.q0.h()));
            }
        } else if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.q0.h()));
        }
    }

    @Override // com.liulishuo.filedownloader.j0.h
    public void a(Exception exc) {
        this.I0 = true;
        this.J0 = exc;
        if (!this.H0) {
            Iterator it = ((ArrayList) this.A0.clone()).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                if (eVar != null) {
                    eVar.a();
                }
            }
        } else if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.q0.h()));
        }
    }

    @Override // com.liulishuo.filedownloader.j0.h
    public void a() {
        this.u0.b(this.q0.h(), this.q0.j());
    }
}
