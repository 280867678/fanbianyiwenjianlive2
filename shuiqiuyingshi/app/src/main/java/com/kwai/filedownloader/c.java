package com.kwai.filedownloader;

import android.text.TextUtils;
import com.kwai.filedownloader.a;
import com.kwai.filedownloader.d;
import com.kwai.filedownloader.x;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c implements com.kwai.filedownloader.a, a.AbstractC0326a, d.a {

    /* renamed from: b  reason: collision with root package name */
    private final x f3845b;
    private final x.a c;
    private int d;
    private ArrayList<Object> e;
    private final String f;
    private String g;
    private String h;
    private boolean i;
    private com.kwai.filedownloader.c.b j;
    private i k;
    private Object l;
    private final Object t;
    private int m = 0;
    private boolean n = false;
    private boolean o = false;
    private int p = 100;
    private int q = 10;
    private boolean r = false;

    /* renamed from: a  reason: collision with root package name */
    volatile int f3844a = 0;
    private boolean s = false;
    private final Object u = new Object();
    private volatile boolean v = false;

    /* loaded from: classes6.dex */
    static final class a implements a.b {

        /* renamed from: a  reason: collision with root package name */
        private final c f3846a;

        private a(c cVar) {
            this.f3846a = cVar;
            cVar.s = true;
        }

        /* synthetic */ a(c cVar, byte b2) {
            this(cVar);
        }

        @Override // com.kwai.filedownloader.a.b
        public final int a() {
            int h = this.f3846a.h();
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "add the task[%d] to the queue", Integer.valueOf(h));
            }
            h.a().c(this.f3846a);
            return h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        this.f = str;
        Object obj = new Object();
        this.t = obj;
        d dVar = new d(this, obj);
        this.f3845b = dVar;
        this.c = dVar;
    }

    private boolean S() {
        return this.f3845b.f() != 0;
    }

    private int T() {
        if (!S()) {
            if (!d()) {
                J();
            }
            this.f3845b.d();
            return h();
        } else if (c()) {
            throw new IllegalStateException(com.kwai.filedownloader.e.f.a("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", Integer.valueOf(h())));
        } else {
            throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.f3845b.toString());
        }
    }

    private void U() {
        if (this.j == null) {
            synchronized (this.u) {
                if (this.j == null) {
                    this.j = new com.kwai.filedownloader.c.b();
                }
            }
        }
    }

    @Override // com.kwai.filedownloader.a
    public final int A() {
        return this.m;
    }

    @Override // com.kwai.filedownloader.a
    public final int B() {
        return this.f3845b.l();
    }

    @Override // com.kwai.filedownloader.a
    public final boolean C() {
        return this.n;
    }

    @Override // com.kwai.filedownloader.a
    public final boolean D() {
        return this.f3845b.m();
    }

    @Override // com.kwai.filedownloader.a
    public final boolean E() {
        return this.o;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final com.kwai.filedownloader.a F() {
        return this;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final x.a G() {
        return this.c;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final boolean H() {
        return com.kwai.filedownloader.c.d.a(v());
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final int I() {
        return this.f3844a;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final void J() {
        this.f3844a = p() != null ? p().hashCode() : hashCode();
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final boolean K() {
        return this.v;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final void L() {
        this.v = true;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final void M() {
        this.f3845b.n();
        if (h.a().a(this)) {
            this.v = false;
        }
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final void N() {
        T();
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final boolean O() {
        ArrayList<Object> arrayList = this.e;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // com.kwai.filedownloader.d.a
    public final com.kwai.filedownloader.c.b P() {
        return this.j;
    }

    @Override // com.kwai.filedownloader.d.a
    public final a.AbstractC0326a Q() {
        return this;
    }

    @Override // com.kwai.filedownloader.d.a
    public final ArrayList<Object> R() {
        return this.e;
    }

    @Override // com.kwai.filedownloader.a
    public final a.b a() {
        return new a(this, (byte) 0);
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(int i) {
        this.m = 3;
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(i iVar) {
        this.k = iVar;
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "setListener %s", iVar);
        }
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(Object obj) {
        this.l = obj;
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "setTag %s", obj);
        }
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(String str) {
        return a(str, false);
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(String str, String str2) {
        U();
        this.j.a(str, str2);
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(String str, boolean z) {
        this.g = str;
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "setPath %s", str);
        }
        this.i = z;
        this.h = z ? null : new File(str).getName();
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a a(boolean z) {
        this.r = true;
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a b(String str) {
        if (this.j == null) {
            synchronized (this.u) {
                if (this.j == null) {
                    return this;
                }
            }
        }
        this.j.a(str);
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final com.kwai.filedownloader.a b(boolean z) {
        this.o = z;
        return this;
    }

    @Override // com.kwai.filedownloader.a
    public final boolean b() {
        if (c()) {
            com.kwai.filedownloader.e.d.d(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", Integer.valueOf(h()));
            return false;
        }
        this.f3844a = 0;
        this.s = false;
        this.v = false;
        this.f3845b.h();
        return true;
    }

    @Override // com.kwai.filedownloader.a.AbstractC0326a
    public final boolean b(int i) {
        return h() == i;
    }

    @Override // com.kwai.filedownloader.d.a
    public final void c(String str) {
        this.h = str;
    }

    @Override // com.kwai.filedownloader.a
    public final boolean c() {
        if (r.a().e().a(this)) {
            return true;
        }
        return com.kwai.filedownloader.c.d.b(v());
    }

    @Override // com.kwai.filedownloader.a
    public final boolean d() {
        return this.f3844a != 0;
    }

    @Override // com.kwai.filedownloader.a
    public final int e() {
        if (!this.s) {
            return T();
        }
        throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
    }

    @Override // com.kwai.filedownloader.a
    public final boolean f() {
        boolean e;
        synchronized (this.t) {
            e = this.f3845b.e();
        }
        return e;
    }

    @Override // com.kwai.filedownloader.a
    public final boolean g() {
        return f();
    }

    @Override // com.kwai.filedownloader.a
    public final int h() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.g) || TextUtils.isEmpty(this.f)) {
            return 0;
        }
        int a2 = com.kwai.filedownloader.e.f.a(this.f, this.g, this.i);
        this.d = a2;
        return a2;
    }

    @Override // com.kwai.filedownloader.a
    public final String i() {
        return this.f;
    }

    @Override // com.kwai.filedownloader.a
    public final int j() {
        return this.p;
    }

    @Override // com.kwai.filedownloader.a
    public final int k() {
        return this.q;
    }

    @Override // com.kwai.filedownloader.a
    public final String l() {
        return this.g;
    }

    @Override // com.kwai.filedownloader.a
    public final boolean m() {
        return this.i;
    }

    @Override // com.kwai.filedownloader.a
    public final String n() {
        return this.h;
    }

    @Override // com.kwai.filedownloader.a
    public final String o() {
        return com.kwai.filedownloader.e.f.a(l(), m(), n());
    }

    @Override // com.kwai.filedownloader.a
    public final i p() {
        return this.k;
    }

    @Override // com.kwai.filedownloader.a
    public final int q() {
        if (this.f3845b.i() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f3845b.i();
    }

    @Override // com.kwai.filedownloader.a
    public final long r() {
        return this.f3845b.i();
    }

    @Override // com.kwai.filedownloader.a
    public final int s() {
        if (this.f3845b.j() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f3845b.j();
    }

    @Override // com.kwai.filedownloader.a
    public final long t() {
        return this.f3845b.j();
    }

    public final String toString() {
        return com.kwai.filedownloader.e.f.a("%d@%s", Integer.valueOf(h()), super.toString());
    }

    @Override // com.kwai.filedownloader.a
    public final int u() {
        return this.f3845b.b();
    }

    @Override // com.kwai.filedownloader.a
    public final byte v() {
        return this.f3845b.f();
    }

    @Override // com.kwai.filedownloader.a
    public final long w() {
        return this.f3845b.g();
    }

    @Override // com.kwai.filedownloader.a
    public final boolean x() {
        return this.r;
    }

    @Override // com.kwai.filedownloader.a
    public final Throwable y() {
        return this.f3845b.k();
    }

    @Override // com.kwai.filedownloader.a
    public final Object z() {
        return this.l;
    }
}
