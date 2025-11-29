package com.liulishuo.filedownloader;

import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.b0;
import com.liulishuo.filedownloader.e;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.n0.h;
import java.io.File;
import java.util.ArrayList;

/* compiled from: DownloadTask.java */
/* loaded from: classes2.dex */
public class d implements com.liulishuo.filedownloader.a, a.b, e.a {
    public static final int y = 10;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f7826b;

    /* renamed from: c  reason: collision with root package name */
    private final b0.a f7827c;

    /* renamed from: d  reason: collision with root package name */
    private int f7828d;
    private ArrayList<a.AbstractC0258a> e;
    private final String f;
    private String g;
    private String h;
    private boolean i;
    private FileDownloadHeader j;
    private l k;
    private SparseArray<Object> l;
    private Object m;
    private int n = 0;
    private boolean o = false;
    private boolean p = false;
    private int q = 100;
    private int r = 10;
    private boolean s = false;
    volatile int t = 0;
    private boolean u = false;
    private final Object w = new Object();
    private volatile boolean x = false;
    private final Object v = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadTask.java */
    /* loaded from: classes2.dex */
    public static final class b implements a.c {

        /* renamed from: a  reason: collision with root package name */
        private final d f7829a;

        @Override // com.liulishuo.filedownloader.a.c
        public int a() {
            int a2 = this.f7829a.a();
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "add the task[%d] to the queue", Integer.valueOf(a2));
            }
            k.d().b(this.f7829a);
            return a2;
        }

        private b(d dVar) {
            this.f7829a = dVar;
            this.f7829a.u = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str) {
        this.f = str;
        e eVar = new e(this, this.v);
        this.f7826b = eVar;
        this.f7827c = eVar;
    }

    private void Z() {
        if (this.j == null) {
            synchronized (this.w) {
                if (this.j == null) {
                    this.j = new FileDownloadHeader();
                }
            }
        }
    }

    private int a0() {
        if (!m()) {
            if (!y()) {
                I();
            }
            this.f7826b.k();
            return a();
        } else if (isRunning()) {
            throw new IllegalStateException(h.a("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", Integer.valueOf(a())));
        } else {
            throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.f7826b.toString());
        }
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean A() {
        return c();
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean B() {
        return this.p;
    }

    @Override // com.liulishuo.filedownloader.e.a
    public a.b C() {
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public int D() {
        return this.n;
    }

    @Override // com.liulishuo.filedownloader.a
    public int E() {
        return F();
    }

    @Override // com.liulishuo.filedownloader.a
    public int F() {
        if (this.f7826b.l() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f7826b.l();
    }

    @Override // com.liulishuo.filedownloader.e.a
    public ArrayList<a.AbstractC0258a> G() {
        return this.e;
    }

    @Override // com.liulishuo.filedownloader.a
    public long H() {
        return this.f7826b.i();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public void I() {
        int i;
        if (K() != null) {
            i = K().hashCode();
        } else {
            i = hashCode();
        }
        this.t = i;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a J() {
        return f(-1);
    }

    @Override // com.liulishuo.filedownloader.a
    public l K() {
        return this.k;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public boolean L() {
        return this.x;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public Object M() {
        return this.v;
    }

    @Override // com.liulishuo.filedownloader.a
    public int N() {
        return this.q;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public void O() {
        a0();
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean P() {
        return this.s;
    }

    @Override // com.liulishuo.filedownloader.e.a
    public FileDownloadHeader Q() {
        return this.j;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public boolean R() {
        return com.liulishuo.filedownloader.model.b.b(U());
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean S() {
        return this.i;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public com.liulishuo.filedownloader.a T() {
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public byte U() {
        return this.f7826b.U();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public boolean V() {
        ArrayList<a.AbstractC0258a> arrayList = this.e;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public void W() {
        this.x = true;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean X() {
        return this.o;
    }

    @Override // com.liulishuo.filedownloader.a
    public String Y() {
        return this.h;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a b(String str) {
        return a(str, false);
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a c(a.AbstractC0258a aVar) {
        a(aVar);
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean cancel() {
        return pause();
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a d(String str) {
        Z();
        this.j.a(str);
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a e(int i) {
        this.n = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a f(int i) {
        this.q = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a g(int i) {
        this.r = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public Object getTag() {
        return this.m;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean h() {
        return this.f7826b.h();
    }

    @Override // com.liulishuo.filedownloader.a
    public int i() {
        return k();
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean isRunning() {
        if (v.m().c().a(this)) {
            return true;
        }
        return com.liulishuo.filedownloader.model.b.a(U());
    }

    @Override // com.liulishuo.filedownloader.a
    public Throwable j() {
        return this.f7826b.j();
    }

    @Override // com.liulishuo.filedownloader.a
    public int k() {
        if (this.f7826b.i() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f7826b.i();
    }

    @Override // com.liulishuo.filedownloader.a
    public int l() {
        return a();
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean m() {
        return this.f7826b.U() != 0;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean n() {
        if (isRunning()) {
            com.liulishuo.filedownloader.n0.e.e(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", Integer.valueOf(a()));
            return false;
        }
        this.t = 0;
        this.u = false;
        this.x = false;
        this.f7826b.a();
        return true;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public void o() {
        a0();
    }

    @Override // com.liulishuo.filedownloader.a
    public String p() {
        return h.a(t(), S(), Y());
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean pause() {
        boolean pause;
        synchronized (this.v) {
            pause = this.f7826b.pause();
        }
        return pause;
    }

    @Override // com.liulishuo.filedownloader.a
    public int q() {
        return u().a();
    }

    @Override // com.liulishuo.filedownloader.a
    public Throwable r() {
        return j();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public int s() {
        return this.t;
    }

    @Override // com.liulishuo.filedownloader.a
    public int start() {
        if (!this.u) {
            return a0();
        }
        throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
    }

    @Override // com.liulishuo.filedownloader.a
    public String t() {
        return this.g;
    }

    public String toString() {
        return h.a("%d@%s", Integer.valueOf(a()), super.toString());
    }

    @Override // com.liulishuo.filedownloader.a
    public a.c u() {
        return new b();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public b0.a v() {
        return this.f7827c;
    }

    @Override // com.liulishuo.filedownloader.a
    public String w() {
        return this.f;
    }

    @Override // com.liulishuo.filedownloader.a
    public long x() {
        return this.f7826b.l();
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean y() {
        return this.t != 0;
    }

    @Override // com.liulishuo.filedownloader.a
    public int z() {
        return this.r;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(int i) {
        this.f7826b.a(i);
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a b(l lVar) {
        this.k = lVar;
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "setListener %s", lVar);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a c(String str) {
        if (this.j == null) {
            synchronized (this.w) {
                if (this.j == null) {
                    return this;
                }
            }
        }
        this.j.b(str);
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public String e() {
        return this.f7826b.e();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public void f() {
        this.f7826b.f();
        if (k.d().c(this)) {
            this.x = false;
        }
    }

    @Override // com.liulishuo.filedownloader.a
    public int g() {
        return this.f7826b.g();
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(String str, boolean z) {
        this.g = str;
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "setPath %s", str);
        }
        this.i = z;
        if (z) {
            this.h = null;
        } else {
            this.h = new File(str).getName();
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean d() {
        return this.f7826b.d();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public void d(int i) {
        this.t = i;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean b(a.AbstractC0258a aVar) {
        ArrayList<a.AbstractC0258a> arrayList = this.e;
        return arrayList != null && arrayList.remove(aVar);
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a b(boolean z) {
        this.p = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public Object b(int i) {
        SparseArray<Object> sparseArray = this.l;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    @Override // com.liulishuo.filedownloader.a
    public int b() {
        return this.f7826b.b();
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a c(boolean z) {
        this.o = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(Object obj) {
        this.m = obj;
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "setTag %s", obj);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public boolean c() {
        return this.f7826b.c();
    }

    @Override // com.liulishuo.filedownloader.a.b
    public boolean c(int i) {
        return a() == i;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(int i, Object obj) {
        if (this.l == null) {
            this.l = new SparseArray<>(2);
        }
        this.l.put(i, obj);
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(boolean z) {
        this.s = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(a.AbstractC0258a aVar) {
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        if (!this.e.contains(aVar)) {
            this.e.add(aVar);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public com.liulishuo.filedownloader.a a(String str, String str2) {
        Z();
        this.j.a(str, str2);
        return this;
    }

    @Override // com.liulishuo.filedownloader.a
    public int a() {
        int i = this.f7828d;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.g) || TextUtils.isEmpty(this.f)) {
            return 0;
        }
        int a2 = h.a(this.f, this.g, this.i);
        this.f7828d = a2;
        return a2;
    }

    @Override // com.liulishuo.filedownloader.e.a
    public void a(String str) {
        this.h = str;
    }

    @Override // com.liulishuo.filedownloader.a.b
    public boolean a(l lVar) {
        return K() == lVar;
    }
}
