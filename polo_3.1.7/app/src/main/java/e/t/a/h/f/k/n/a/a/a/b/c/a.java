package e.t.a.h.f.k.n.a.a.a.b.c;

import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.k;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.m;
import e.t.a.h.f.k.n.a.a.a.b.a.r.e;

/* compiled from: IRenderer.java */
/* loaded from: classes2.dex */
public interface a {

    /* compiled from: IRenderer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0150a {
        void a(d dVar);
    }

    void a();

    void a(k kVar);

    void a(m mVar, l lVar, long j, b bVar);

    void a(boolean z);

    void b(boolean z);

    void clear();

    void release();

    void setOnDanmakuShownListener(AbstractC0150a aVar);

    /* compiled from: IRenderer.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13461a;

        /* renamed from: c  reason: collision with root package name */
        public int f13463c;

        /* renamed from: d  reason: collision with root package name */
        public int f13464d;

        /* renamed from: e  reason: collision with root package name */
        public d f13465e;

        /* renamed from: f  reason: collision with root package name */
        public int f13466f;

        /* renamed from: g  reason: collision with root package name */
        public int f13467g;

        /* renamed from: h  reason: collision with root package name */
        public int f13468h;

        /* renamed from: i  reason: collision with root package name */
        public int f13469i;
        public int j;
        public int k;
        public int l;
        public long m;
        public long n;
        public long o;
        public boolean p;
        public long q;
        public long r;
        public long s;
        public boolean u;

        /* renamed from: b  reason: collision with root package name */
        public f f13462b = new f();
        public l t = new e(4);

        public int a(int i2) {
            this.k += i2;
            return this.k;
        }

        public void b() {
            this.l = this.k;
            this.k = 0;
            this.j = 0;
            this.f13469i = 0;
            this.f13468h = 0;
            this.f13467g = 0;
            this.f13466f = 0;
            this.m = 0L;
            this.o = 0L;
            this.n = 0L;
            this.q = 0L;
            this.p = false;
            synchronized (this) {
                this.t.clear();
            }
        }

        public int a(int i2, int i3) {
            if (i2 == 1) {
                this.f13466f += i3;
                return this.f13466f;
            } else if (i2 == 4) {
                this.f13469i += i3;
                return this.f13469i;
            } else if (i2 == 5) {
                this.f13468h += i3;
                return this.f13468h;
            } else if (i2 == 6) {
                this.f13467g += i3;
                return this.f13467g;
            } else if (i2 != 7) {
                return 0;
            } else {
                this.j += i3;
                return this.j;
            }
        }

        public void a(b bVar) {
            if (bVar != null) {
                this.l = bVar.l;
                this.f13466f = bVar.f13466f;
                this.f13467g = bVar.f13467g;
                this.f13468h = bVar.f13468h;
                this.f13469i = bVar.f13469i;
                this.j = bVar.j;
                this.k = bVar.k;
                this.m = bVar.m;
                this.n = bVar.n;
                this.o = bVar.o;
                this.p = bVar.p;
                this.q = bVar.q;
                this.r = bVar.r;
                this.s = bVar.s;
            }
        }

        public void a(d dVar) {
            if (!this.u) {
                this.t.c(dVar);
            }
        }

        public l a() {
            l lVar;
            this.u = true;
            synchronized (this) {
                lVar = this.t;
                this.t = new e(4);
            }
            this.u = false;
            return lVar;
        }
    }
}
