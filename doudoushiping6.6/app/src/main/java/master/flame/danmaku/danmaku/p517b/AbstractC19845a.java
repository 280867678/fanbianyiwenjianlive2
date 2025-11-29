package master.flame.danmaku.danmaku.p517b;

import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19901k;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.C19884e;

/* renamed from: master.flame.danmaku.danmaku.b.a */
/* loaded from: classes.dex */
public interface AbstractC19845a {

    /* renamed from: a */
    public static final int f60623a = 0;

    /* renamed from: b */
    public static final int f60624b = 1;

    /* renamed from: c */
    public static final int f60625c = 2;

    /* renamed from: master.flame.danmaku.danmaku.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC19847b {
        /* renamed from: a */
        void mo9129a(AbstractC19894d dVar);
    }

    /* renamed from: a */
    void mo9149a();

    /* renamed from: a */
    void mo9143a(AbstractC19901k kVar);

    /* renamed from: a */
    void mo9142a(AbstractC19910n nVar, AbstractC19903m mVar, long j, C19848c cVar);

    /* renamed from: a */
    void mo9141a(boolean z);

    /* renamed from: b */
    void mo9148b();

    /* renamed from: b */
    void mo9138b(boolean z);

    /* renamed from: c */
    void mo9137c();

    /* renamed from: d */
    void mo9135d();

    void setOnDanmakuShownListener(AbstractC19847b bVar);

    /* renamed from: master.flame.danmaku.danmaku.b.a$a */
    /* loaded from: classes.dex */
    public static class C19846a {

        /* renamed from: a */
        public final float[] f60626a = new float[4];

        /* renamed from: b */
        private int f60627b;

        /* renamed from: c */
        private int f60628c;

        /* renamed from: a */
        public void m9145a(int i, int i2) {
            this.f60628c = i;
            this.f60627b = i2;
        }

        /* renamed from: a */
        public void m9147a() {
            m9146a(this.f60628c, this.f60627b, 0.0f, 0.0f);
        }

        /* renamed from: b */
        public void m9140b() {
            m9146a(0.0f, 0.0f, this.f60628c, this.f60627b);
        }

        /* renamed from: a */
        public void m9146a(float f, float f2, float f3, float f4) {
            float[] fArr = this.f60626a;
            fArr[0] = f;
            fArr[1] = f2;
            fArr[2] = f3;
            fArr[3] = f4;
        }
    }

    /* renamed from: master.flame.danmaku.danmaku.b.a$c */
    /* loaded from: classes.dex */
    public static class C19848c {

        /* renamed from: a */
        public static final int f60629a = -1;

        /* renamed from: b */
        public boolean f60630b;

        /* renamed from: d */
        public int f60632d;

        /* renamed from: e */
        public int f60633e;

        /* renamed from: f */
        public AbstractC19894d f60634f;

        /* renamed from: g */
        public int f60635g;

        /* renamed from: h */
        public int f60636h;

        /* renamed from: i */
        public int f60637i;

        /* renamed from: j */
        public int f60638j;

        /* renamed from: k */
        public int f60639k;

        /* renamed from: l */
        public int f60640l;

        /* renamed from: m */
        public int f60641m;

        /* renamed from: n */
        public long f60642n;

        /* renamed from: o */
        public long f60643o;

        /* renamed from: p */
        public long f60644p;

        /* renamed from: q */
        public boolean f60645q;

        /* renamed from: r */
        public long f60646r;

        /* renamed from: s */
        public long f60647s;

        /* renamed from: t */
        public long f60648t;

        /* renamed from: v */
        private boolean f60650v;

        /* renamed from: c */
        public C19896f f60631c = new C19896f();

        /* renamed from: u */
        private AbstractC19903m f60649u = new C19884e(4);

        /* renamed from: a */
        public int m9116a(int i) {
            this.f60640l += i;
            return this.f60640l;
        }

        /* renamed from: a */
        public int m9115a(int i, int i2) {
            if (i == 1) {
                this.f60635g += i2;
                return this.f60635g;
            } else if (i == 4) {
                this.f60638j += i2;
                return this.f60638j;
            } else if (i == 5) {
                this.f60637i += i2;
                return this.f60637i;
            } else if (i == 6) {
                this.f60636h += i2;
                return this.f60636h;
            } else if (i != 7) {
                return 0;
            } else {
                this.f60639k += i2;
                return this.f60639k;
            }
        }

        /* renamed from: a */
        public void m9117a() {
            this.f60641m = this.f60640l;
            this.f60640l = 0;
            this.f60639k = 0;
            this.f60638j = 0;
            this.f60637i = 0;
            this.f60636h = 0;
            this.f60635g = 0;
            this.f60642n = 0L;
            this.f60644p = 0L;
            this.f60643o = 0L;
            this.f60646r = 0L;
            this.f60645q = false;
            synchronized (this) {
                this.f60649u.mo8873b();
            }
        }

        /* renamed from: a */
        public void m9114a(C19848c cVar) {
            if (cVar != null) {
                this.f60641m = cVar.f60641m;
                this.f60635g = cVar.f60635g;
                this.f60636h = cVar.f60636h;
                this.f60637i = cVar.f60637i;
                this.f60638j = cVar.f60638j;
                this.f60639k = cVar.f60639k;
                this.f60640l = cVar.f60640l;
                this.f60642n = cVar.f60642n;
                this.f60643o = cVar.f60643o;
                this.f60644p = cVar.f60644p;
                this.f60645q = cVar.f60645q;
                this.f60646r = cVar.f60646r;
                this.f60647s = cVar.f60647s;
                this.f60648t = cVar.f60648t;
            }
        }

        /* renamed from: a */
        public void m9113a(AbstractC19894d dVar) {
            if (!this.f60650v) {
                this.f60649u.mo8876a(dVar);
            }
        }

        /* renamed from: b */
        public AbstractC19903m m9112b() {
            AbstractC19903m mVar;
            this.f60650v = true;
            synchronized (this) {
                mVar = this.f60649u;
                this.f60649u = new C19884e(4);
            }
            this.f60650v = false;
            return mVar;
        }
    }
}
