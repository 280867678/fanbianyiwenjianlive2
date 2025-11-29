package defpackage;

import master.flame.danmaku.danmaku.model.android.e;

/* compiled from: IRenderer.java */
/* renamed from: bw  reason: default package */
/* loaded from: classes2.dex */
public interface bw {

    /* compiled from: IRenderer.java */
    /* renamed from: bw$a */
    /* loaded from: classes2.dex */
    public interface a {
        void a(gv gvVar);
    }

    void a();

    void a(nv nvVar);

    void a(pv pvVar, ov ovVar, long j, b bVar);

    void a(boolean z);

    void b(boolean z);

    void clear();

    void release();

    void setOnDanmakuShownListener(a aVar);

    /* compiled from: IRenderer.java */
    /* renamed from: bw$b */
    /* loaded from: classes2.dex */
    public static class b {
        public boolean a;
        public int c;
        public int d;
        public gv e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public long m;
        public long n;
        public long o;
        public boolean p;

        /* renamed from: q  reason: collision with root package name */
        public long f17q;
        public long r;
        public long s;
        private boolean u;
        public iv b = new iv();
        private ov t = new e(4);

        public int a(int i) {
            this.k += i;
            return this.k;
        }

        public void b() {
            this.l = this.k;
            this.k = 0;
            this.j = 0;
            this.i = 0;
            this.h = 0;
            this.g = 0;
            this.f = 0;
            this.m = 0L;
            this.o = 0L;
            this.n = 0L;
            this.f17q = 0L;
            this.p = false;
            synchronized (this) {
                this.t.clear();
            }
        }

        public int a(int i, int i2) {
            if (i == 1) {
                this.f += i2;
                return this.f;
            } else if (i == 4) {
                this.i += i2;
                return this.i;
            } else if (i == 5) {
                this.h += i2;
                return this.h;
            } else if (i == 6) {
                this.g += i2;
                return this.g;
            } else if (i != 7) {
                return 0;
            } else {
                this.j += i2;
                return this.j;
            }
        }

        public void a(b bVar) {
            if (bVar != null) {
                this.l = bVar.l;
                this.f = bVar.f;
                this.g = bVar.g;
                this.h = bVar.h;
                this.i = bVar.i;
                this.j = bVar.j;
                this.k = bVar.k;
                this.m = bVar.m;
                this.n = bVar.n;
                this.o = bVar.o;
                this.p = bVar.p;
                this.f17q = bVar.f17q;
                this.r = bVar.r;
                this.s = bVar.s;
            }
        }

        public void a(gv gvVar) {
            if (!this.u) {
                this.t.b(gvVar);
            }
        }

        public ov a() {
            ov ovVar;
            this.u = true;
            synchronized (this) {
                ovVar = this.t;
                this.t = new e(4);
            }
            this.u = false;
            return ovVar;
        }
    }
}
