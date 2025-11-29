package e.a.a.d.d;

import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.d;
import e.a.a.d.b.f;
import e.a.a.d.b.k;
import e.a.a.d.b.m;
import e.a.a.d.b.n;

/* compiled from: IRenderer.java */
/* loaded from: classes.dex */
public interface a {
    public static final int CACHE_RENDERING = 1;
    public static final int NOTHING_RENDERING = 0;
    public static final int TEXT_RENDERING = 2;

    /* compiled from: IRenderer.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(d dVar);
    }

    void a();

    void a(k kVar);

    void a(n nVar, m mVar, long j2, c cVar);

    void a(b bVar);

    void a(boolean z);

    void b();

    void b(boolean z);

    void c();

    void clear();

    /* compiled from: IRenderer.java */
    /* renamed from: e.a.a.d.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0320a {

        /* renamed from: a  reason: collision with root package name */
        public final float[] f11350a = new float[4];

        /* renamed from: b  reason: collision with root package name */
        private int f11351b;

        /* renamed from: c  reason: collision with root package name */
        private int f11352c;

        public void a(int i2, int i3) {
            this.f11352c = i2;
            this.f11351b = i3;
        }

        public void b() {
            a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, this.f11352c, this.f11351b);
        }

        public void a() {
            a(this.f11352c, this.f11351b, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        }

        public void a(float f2, float f3, float f4, float f5) {
            float[] fArr = this.f11350a;
            fArr[0] = f2;
            fArr[1] = f3;
            fArr[2] = f4;
            fArr[3] = f5;
        }
    }

    /* compiled from: IRenderer.java */
    /* loaded from: classes.dex */
    public static class c {
        public static final int UNKNOWN_TIME = -1;

        /* renamed from: a  reason: collision with root package name */
        public boolean f11353a;

        /* renamed from: c  reason: collision with root package name */
        public int f11355c;

        /* renamed from: d  reason: collision with root package name */
        public int f11356d;

        /* renamed from: e  reason: collision with root package name */
        public d f11357e;

        /* renamed from: f  reason: collision with root package name */
        public int f11358f;

        /* renamed from: g  reason: collision with root package name */
        public int f11359g;

        /* renamed from: h  reason: collision with root package name */
        public int f11360h;

        /* renamed from: i  reason: collision with root package name */
        public int f11361i;

        /* renamed from: j  reason: collision with root package name */
        public int f11362j;

        /* renamed from: k  reason: collision with root package name */
        public int f11363k;
        public int l;
        public long m;
        public long n;
        public long o;
        public boolean p;
        public long q;
        public long r;
        public long s;
        private boolean u;

        /* renamed from: b  reason: collision with root package name */
        public f f11354b = new f();
        private m t = new e.a.a.d.b.s.f(4);

        public int a(int i2) {
            this.f11363k += i2;
            return this.f11363k;
        }

        public void b() {
            this.l = this.f11363k;
            this.f11363k = 0;
            this.f11362j = 0;
            this.f11361i = 0;
            this.f11360h = 0;
            this.f11359g = 0;
            this.f11358f = 0;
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
                this.f11358f += i3;
                return this.f11358f;
            } else if (i2 == 4) {
                this.f11361i += i3;
                return this.f11361i;
            } else if (i2 == 5) {
                this.f11360h += i3;
                return this.f11360h;
            } else if (i2 == 6) {
                this.f11359g += i3;
                return this.f11359g;
            } else if (i2 != 7) {
                return 0;
            } else {
                this.f11362j += i3;
                return this.f11362j;
            }
        }

        public void a(c cVar) {
            if (cVar != null) {
                this.l = cVar.l;
                this.f11358f = cVar.f11358f;
                this.f11359g = cVar.f11359g;
                this.f11360h = cVar.f11360h;
                this.f11361i = cVar.f11361i;
                this.f11362j = cVar.f11362j;
                this.f11363k = cVar.f11363k;
                this.m = cVar.m;
                this.n = cVar.n;
                this.o = cVar.o;
                this.p = cVar.p;
                this.q = cVar.q;
                this.r = cVar.r;
                this.s = cVar.s;
            }
        }

        public void a(d dVar) {
            if (!this.u) {
                this.t.b(dVar);
            }
        }

        public m a() {
            m mVar;
            this.u = true;
            synchronized (this) {
                mVar = this.t;
                this.t = new e.a.a.d.b.s.f(4);
            }
            this.u = false;
            return mVar;
        }
    }
}
