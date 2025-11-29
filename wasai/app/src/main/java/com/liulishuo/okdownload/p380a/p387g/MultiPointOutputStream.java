package com.liulishuo.okdownload.p380a.p387g;

import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BlockInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p386f.PreAllocateException;
import com.zhihu.matisse.filter.Filter;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* renamed from: com.liulishuo.okdownload.a.g.d */
/* loaded from: classes.dex */
public class MultiPointOutputStream {

    /* renamed from: n */
    private static final ExecutorService f16877n = new ThreadPoolExecutor(0, (int) Filter.MAX, 60, TimeUnit.SECONDS, new SynchronousQueue(), C3609c.m7264a("OkDownload file io", false));

    /* renamed from: a */
    final SparseArray<DownloadOutputStream> f16878a;

    /* renamed from: b */
    final SparseArray<AtomicLong> f16879b;

    /* renamed from: c */
    final AtomicLong f16880c;

    /* renamed from: d */
    final AtomicLong f16881d;

    /* renamed from: e */
    boolean f16882e;

    /* renamed from: f */
    volatile Future f16883f;

    /* renamed from: g */
    volatile Thread f16884g;

    /* renamed from: h */
    final SparseArray<Thread> f16885h;

    /* renamed from: i */
    IOException f16886i;

    /* renamed from: j */
    ArrayList<Integer> f16887j;
    @SuppressFBWarnings({"IS2_INCONSISTENT_SYNC"})

    /* renamed from: k */
    List<Integer> f16888k;

    /* renamed from: l */
    final C3639a f16889l;

    /* renamed from: m */
    C3639a f16890m;

    /* renamed from: o */
    private final int f16891o;

    /* renamed from: p */
    private final int f16892p;

    /* renamed from: q */
    private final int f16893q;

    /* renamed from: r */
    private final BreakpointInfo f16894r;

    /* renamed from: s */
    private final DownloadTask f16895s;

    /* renamed from: t */
    private final DownloadStore f16896t;

    /* renamed from: u */
    private final boolean f16897u;

    /* renamed from: v */
    private final boolean f16898v;

    /* renamed from: w */
    private final Runnable f16899w;

    /* renamed from: x */
    private String f16900x;

    /* renamed from: y */
    private volatile boolean f16901y;

    MultiPointOutputStream(DownloadTask cVar, BreakpointInfo bVar, DownloadStore eVar, Runnable runnable) {
        this.f16878a = new SparseArray<>();
        this.f16879b = new SparseArray<>();
        this.f16880c = new AtomicLong();
        this.f16881d = new AtomicLong();
        this.f16882e = false;
        this.f16885h = new SparseArray<>();
        this.f16889l = new C3639a();
        this.f16890m = new C3639a();
        this.f16901y = true;
        this.f16895s = cVar;
        this.f16891o = cVar.m7050o();
        this.f16892p = cVar.m7049p();
        this.f16893q = cVar.m7048q();
        this.f16894r = bVar;
        this.f16896t = eVar;
        this.f16897u = OkDownload.m7017j().m7022e().mo7108a();
        this.f16898v = OkDownload.m7017j().m7021f().m7076b(cVar);
        this.f16887j = new ArrayList<>();
        if (runnable == null) {
            this.f16899w = new Runnable() { // from class: com.liulishuo.okdownload.a.g.d.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiPointOutputStream.this.m7088e();
                }
            };
        } else {
            this.f16899w = runnable;
        }
        File m = cVar.m7052m();
        if (m != null) {
            this.f16900x = m.getAbsolutePath();
        }
    }

    public MultiPointOutputStream(DownloadTask cVar, BreakpointInfo bVar, DownloadStore eVar) {
        this(cVar, bVar, eVar, null);
    }

    /* renamed from: a */
    public synchronized void m7101a(int i, byte[] bArr, int i2) throws IOException {
        if (!this.f16882e) {
            m7087e(i).mo7111a(bArr, 0, i2);
            long j = i2;
            this.f16880c.addAndGet(j);
            this.f16879b.get(i).addAndGet(j);
            m7094b();
        }
    }

    /* renamed from: a */
    public void m7102a(int i) throws IOException {
        this.f16887j.add(Integer.valueOf(i));
        try {
            if (this.f16886i == null) {
                if (this.f16883f != null && !this.f16883f.isDone()) {
                    AtomicLong atomicLong = this.f16879b.get(i);
                    if (atomicLong != null && atomicLong.get() > 0) {
                        m7098a(this.f16889l);
                        m7095a(this.f16889l.f16903a, i);
                    }
                } else if (this.f16883f == null) {
                    C3609c.m7258b("MultiPointOutputStream", "OutputStream done but no need to ensure sync, because the sync job not run yet. task[" + this.f16895s.mo7037c() + "] block[" + i + "]");
                } else {
                    C3609c.m7258b("MultiPointOutputStream", "OutputStream done but no need to ensure sync, because the syncFuture.isDone[" + this.f16883f.isDone() + "] task[" + this.f16895s.mo7037c() + "] block[" + i + "]");
                }
                return;
            }
            throw this.f16886i;
        } finally {
            m7091c(i);
        }
    }

    /* renamed from: a */
    void m7095a(boolean z, int i) {
        if (this.f16883f != null && !this.f16883f.isDone()) {
            if (!z) {
                this.f16885h.put(i, Thread.currentThread());
            }
            if (this.f16884g != null) {
                m7097a(this.f16884g);
            } else {
                while (!m7103a()) {
                    m7100a(25L);
                }
                m7097a(this.f16884g);
            }
            if (z) {
                m7097a(this.f16884g);
                try {
                    this.f16883f.get();
                } catch (InterruptedException | ExecutionException unused) {
                }
            } else {
                m7092c();
            }
        }
    }

    /* renamed from: a */
    boolean m7103a() {
        return this.f16884g != null;
    }

    /* renamed from: b */
    public void m7093b(int i) throws IOException {
        BlockInfo a = this.f16894r.m7316a(i);
        if (!C3609c.m7277a(a.m7324a(), a.m7321c())) {
            throw new IOException("The current offset on block-info isn't update correct, " + a.m7324a() + " != " + a.m7321c() + " on " + i);
        }
    }

    /* renamed from: b */
    void m7094b() throws IOException {
        IOException iOException = this.f16886i;
        if (iOException != null) {
            throw iOException;
        } else if (this.f16883f == null) {
            synchronized (this.f16899w) {
                if (this.f16883f == null) {
                    this.f16883f = m7090d();
                }
            }
        }
    }

    /* renamed from: c */
    synchronized void m7091c(int i) throws IOException {
        DownloadOutputStream aVar = this.f16878a.get(i);
        if (aVar != null) {
            aVar.mo7113a();
            this.f16878a.remove(i);
            C3609c.m7258b("MultiPointOutputStream", "OutputStream close task[" + this.f16895s.mo7037c() + "] block[" + i + "]");
        }
    }

    /* renamed from: a */
    void m7100a(long j) {
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(j));
    }

    /* renamed from: c */
    void m7092c() {
        LockSupport.park();
    }

    /* renamed from: a */
    void m7097a(Thread thread) {
        LockSupport.unpark(thread);
    }

    /* renamed from: d */
    Future m7090d() {
        return f16877n.submit(this.f16899w);
    }

    /* renamed from: a */
    void m7098a(C3639a aVar) {
        aVar.f16905c.clear();
        int size = new HashSet((List) this.f16887j.clone()).size();
        if (size != this.f16888k.size()) {
            C3609c.m7258b("MultiPointOutputStream", "task[" + this.f16895s.mo7037c() + "] current need fetching block count " + this.f16888k.size() + " is not equal to no more stream block count " + size);
            aVar.f16903a = false;
        } else {
            C3609c.m7258b("MultiPointOutputStream", "task[" + this.f16895s.mo7037c() + "] current need fetching block count " + this.f16888k.size() + " is equal to no more stream block count " + size);
            aVar.f16903a = true;
        }
        SparseArray<DownloadOutputStream> clone = this.f16878a.clone();
        int size2 = clone.size();
        for (int i = 0; i < size2; i++) {
            int keyAt = clone.keyAt(i);
            if (this.f16887j.contains(Integer.valueOf(keyAt)) && !aVar.f16904b.contains(Integer.valueOf(keyAt))) {
                aVar.f16904b.add(Integer.valueOf(keyAt));
                aVar.f16905c.add(Integer.valueOf(keyAt));
            }
        }
    }

    /* renamed from: a */
    public void m7096a(List<Integer> list) {
        this.f16888k = list;
    }

    /* renamed from: d */
    public void m7089d(int i) {
        this.f16887j.add(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiPointOutputStream.java */
    /* renamed from: com.liulishuo.okdownload.a.g.d$a */
    /* loaded from: classes.dex */
    public static class C3639a {

        /* renamed from: a */
        boolean f16903a;

        /* renamed from: b */
        List<Integer> f16904b = new ArrayList();

        /* renamed from: c */
        List<Integer> f16905c = new ArrayList();

        C3639a() {
        }

        /* renamed from: a */
        boolean m7081a() {
            return this.f16903a || this.f16905c.size() > 0;
        }
    }

    /* renamed from: e */
    void m7088e() {
        try {
            m7086f();
        } catch (IOException e) {
            this.f16886i = e;
            C3609c.m7265a("MultiPointOutputStream", "Sync to breakpoint-store for task[" + this.f16895s.mo7037c() + "] failed with cause: " + e);
        }
    }

    /* renamed from: f */
    void m7086f() throws IOException {
        C3609c.m7258b("MultiPointOutputStream", "OutputStream start flush looper task[" + this.f16895s.mo7037c() + "] with syncBufferIntervalMills[" + this.f16893q + "] syncBufferSize[" + this.f16892p + "]");
        this.f16884g = Thread.currentThread();
        long j = (long) this.f16893q;
        m7082j();
        while (true) {
            m7100a(j);
            m7098a(this.f16890m);
            if (this.f16890m.m7081a()) {
                C3609c.m7258b("MultiPointOutputStream", "runSync state change isNoMoreStream[" + this.f16890m.f16903a + "] newNoMoreStreamBlockList[" + this.f16890m.f16905c + "]");
                if (this.f16880c.get() > 0) {
                    m7082j();
                }
                for (Integer num : this.f16890m.f16905c) {
                    Thread thread = this.f16885h.get(num.intValue());
                    this.f16885h.remove(num.intValue());
                    if (thread != null) {
                        m7097a(thread);
                    }
                }
                if (this.f16890m.f16903a) {
                    break;
                }
            } else if (m7085g()) {
                j = this.f16893q;
            } else {
                j = m7084h();
                if (j <= 0) {
                    m7082j();
                    j = this.f16893q;
                }
            }
        }
        int size = this.f16885h.size();
        for (int i = 0; i < size; i++) {
            Thread valueAt = this.f16885h.valueAt(i);
            if (valueAt != null) {
                m7097a(valueAt);
            }
        }
        this.f16885h.clear();
        C3609c.m7258b("MultiPointOutputStream", "OutputStream stop flush looper task[" + this.f16895s.mo7037c() + "]");
    }

    /* renamed from: g */
    boolean m7085g() {
        return this.f16880c.get() < ((long) this.f16892p);
    }

    /* renamed from: h */
    long m7084h() {
        return this.f16893q - (m7083i() - this.f16881d.get());
    }

    /* renamed from: i */
    long m7083i() {
        return SystemClock.uptimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m7082j() throws java.io.IOException {
        /*
            r11 = this;
            android.util.SparseArray<java.util.concurrent.atomic.AtomicLong> r0 = r11.f16879b
            monitor-enter(r0)
            android.util.SparseArray<java.util.concurrent.atomic.AtomicLong> r1 = r11.f16879b     // Catch: all -> 0x00da
            int r1 = r1.size()     // Catch: all -> 0x00da
            monitor-exit(r0)     // Catch: all -> 0x00da
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L_0x0011:
            r4 = 0
            if (r3 >= r1) goto L_0x0059
            android.util.SparseArray<com.liulishuo.okdownload.a.g.a> r6 = r11.f16878a     // Catch: IOException -> 0x0040
            int r6 = r6.keyAt(r3)     // Catch: IOException -> 0x0040
            android.util.SparseArray<java.util.concurrent.atomic.AtomicLong> r7 = r11.f16879b     // Catch: IOException -> 0x0040
            java.lang.Object r7 = r7.get(r6)     // Catch: IOException -> 0x0040
            java.util.concurrent.atomic.AtomicLong r7 = (java.util.concurrent.atomic.AtomicLong) r7     // Catch: IOException -> 0x0040
            long r7 = r7.get()     // Catch: IOException -> 0x0040
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r9 <= 0) goto L_0x003d
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: IOException -> 0x0040
            r0.put(r6, r7)     // Catch: IOException -> 0x0040
            android.util.SparseArray<com.liulishuo.okdownload.a.g.a> r7 = r11.f16878a     // Catch: IOException -> 0x0040
            java.lang.Object r6 = r7.get(r6)     // Catch: IOException -> 0x0040
            com.liulishuo.okdownload.a.g.a r6 = (com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream) r6     // Catch: IOException -> 0x0040
            r6.mo7110b()     // Catch: IOException -> 0x0040
        L_0x003d:
            int r3 = r3 + 1
            goto L_0x0011
        L_0x0040:
            r1 = move-exception
            java.lang.String r3 = "MultiPointOutputStream"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "OutputStream flush and sync data to filesystem failed "
            r6.append(r7)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            com.liulishuo.okdownload.p380a.C3609c.m7265a(r3, r1)
            r1 = 0
            goto L_0x005a
        L_0x0059:
            r1 = 1
        L_0x005a:
            if (r1 == 0) goto L_0x00d9
            int r1 = r0.size()
        L_0x0060:
            if (r2 >= r1) goto L_0x00ca
            int r3 = r0.keyAt(r2)
            java.lang.Object r6 = r0.valueAt(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            com.liulishuo.okdownload.a.a.e r8 = r11.f16896t
            com.liulishuo.okdownload.a.a.b r9 = r11.f16894r
            r8.mo7287a(r9, r3, r6)
            long r4 = r4 + r6
            android.util.SparseArray<java.util.concurrent.atomic.AtomicLong> r8 = r11.f16879b
            java.lang.Object r8 = r8.get(r3)
            java.util.concurrent.atomic.AtomicLong r8 = (java.util.concurrent.atomic.AtomicLong) r8
            long r9 = -r6
            r8.addAndGet(r9)
            java.lang.String r8 = "MultiPointOutputStream"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "OutputStream sync success ("
            r9.append(r10)
            com.liulishuo.okdownload.c r10 = r11.f16895s
            int r10 = r10.mo7037c()
            r9.append(r10)
            java.lang.String r10 = ") block("
            r9.append(r10)
            r9.append(r3)
            java.lang.String r10 = ")  syncLength("
            r9.append(r10)
            r9.append(r6)
            java.lang.String r6 = ") currentOffset("
            r9.append(r6)
            com.liulishuo.okdownload.a.a.b r6 = r11.f16894r
            com.liulishuo.okdownload.a.a.a r3 = r6.m7316a(r3)
            long r6 = r3.m7324a()
            r9.append(r6)
            java.lang.String r3 = ")"
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            com.liulishuo.okdownload.p380a.C3609c.m7258b(r8, r3)
            int r2 = r2 + 1
            goto L_0x0060
        L_0x00ca:
            java.util.concurrent.atomic.AtomicLong r0 = r11.f16880c
            long r1 = -r4
            r0.addAndGet(r1)
            java.util.concurrent.atomic.AtomicLong r0 = r11.f16881d
            long r1 = android.os.SystemClock.uptimeMillis()
            r0.set(r1)
        L_0x00d9:
            return
        L_0x00da:
            r1 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x00da
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.p380a.p387g.MultiPointOutputStream.m7082j():void");
    }

    /* renamed from: e */
    synchronized DownloadOutputStream m7087e(int i) throws IOException {
        DownloadOutputStream aVar;
        Uri uri;
        aVar = this.f16878a.get(i);
        if (aVar == null) {
            boolean b = C3609c.m7260b(this.f16895s.m7054h());
            if (b) {
                File m = this.f16895s.m7052m();
                if (m != null) {
                    File l = this.f16895s.mo7033l();
                    if (!l.exists() && !l.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (m.createNewFile()) {
                        C3609c.m7258b("MultiPointOutputStream", "Create new file: " + m.getName());
                    }
                    uri = Uri.fromFile(m);
                } else {
                    throw new FileNotFoundException("Filename is not ready!");
                }
            } else {
                uri = this.f16895s.m7054h();
            }
            DownloadOutputStream a = OkDownload.m7017j().m7022e().mo7107a(OkDownload.m7017j().m7019h(), uri, this.f16891o);
            if (this.f16897u) {
                long b2 = this.f16894r.m7316a(i).m7322b();
                if (b2 > 0) {
                    a.mo7112a(b2);
                    C3609c.m7258b("MultiPointOutputStream", "Create output stream write from (" + this.f16895s.mo7037c() + ") block(" + i + ") " + b2);
                }
            }
            if (this.f16901y) {
                this.f16896t.mo7284f(this.f16895s.mo7037c());
            }
            if (!this.f16894r.m7310b() && this.f16901y && this.f16898v) {
                long g = this.f16894r.m7305g();
                if (b) {
                    File m2 = this.f16895s.m7052m();
                    long length = g - m2.length();
                    if (length > 0) {
                        m7099a(new StatFs(m2.getAbsolutePath()), length);
                        a.mo7109b(g);
                    }
                } else {
                    a.mo7109b(g);
                }
            }
            synchronized (this.f16879b) {
                this.f16878a.put(i, a);
                this.f16879b.put(i, new AtomicLong());
            }
            this.f16901y = false;
            aVar = a;
        }
        return aVar;
    }

    /* renamed from: a */
    void m7099a(StatFs statFs, long j) throws PreAllocateException {
        long a = C3609c.m7273a(statFs);
        if (a < j) {
            throw new PreAllocateException(j, a);
        }
    }
}
