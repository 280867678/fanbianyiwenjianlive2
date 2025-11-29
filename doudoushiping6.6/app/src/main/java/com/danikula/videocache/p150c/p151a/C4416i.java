package com.danikula.videocache.p150c.p151a;

/* renamed from: com.danikula.videocache.c.a.i */
/* loaded from: classes2.dex */
public class C4416i {

    /* renamed from: a */
    public static final int f12912a = 1;

    /* renamed from: b */
    public static final int f12913b = 2;

    /* renamed from: c */
    public static final int f12914c = 3;

    /* renamed from: d */
    public static final int f12915d = 4;

    /* renamed from: e */
    public static final int f12916e = 5;

    /* renamed from: f */
    public static final int f12917f = 6;

    /* renamed from: g */
    public static final int f12918g = 7;

    /* renamed from: h */
    public static final int f12919h = 8;

    /* renamed from: i */
    private int f12920i;

    /* renamed from: j */
    private long f12921j;

    /* renamed from: k */
    private long f12922k;

    /* renamed from: l */
    private C4413f<Long> f12923l;

    public C4416i(int i, long j, long j2) {
        this.f12920i = i;
        this.f12921j = j;
        this.f12922k = j;
        this.f12923l = new C4413f<>(Long.valueOf(j), Long.valueOf(j2));
    }

    /* renamed from: a */
    public int m55870a() {
        return this.f12920i;
    }

    /* renamed from: a */
    public void m55869a(int i) {
        this.f12920i = i;
    }

    /* renamed from: b */
    public long m55866b() {
        return this.f12921j;
    }

    /* renamed from: a */
    public void m55868a(long j) {
        this.f12921j = j;
    }

    /* renamed from: c */
    public long m55864c() {
        return this.f12922k;
    }

    /* renamed from: b */
    public void m55865b(long j) {
        this.f12922k = j;
    }

    /* renamed from: d */
    public C4413f<Long> m55863d() {
        return this.f12923l;
    }

    /* renamed from: a */
    public void m55867a(C4413f<Long> fVar) {
        this.f12923l = fVar;
    }

    /* renamed from: com.danikula.videocache.c.a.i$a */
    /* loaded from: classes2.dex */
    public static class C4417a {

        /* renamed from: a */
        private int f12924a;

        /* renamed from: b */
        private C4424p f12925b;

        /* renamed from: c */
        private C4425q f12926c;

        public C4417a(int i, C4424p pVar, C4425q qVar) {
            this.f12924a = i;
            this.f12925b = pVar;
            this.f12926c = qVar;
        }

        /* renamed from: a */
        public AbstractC4410c m55862a() {
            switch (this.f12924a) {
                case 1:
                    return new C4411d(this.f12925b, this.f12926c);
                case 2:
                    return new C4421m(this.f12925b, this.f12926c);
                case 3:
                    return new C4418j(this.f12925b, this.f12926c);
                case 4:
                    return new C4419k(this.f12925b, this.f12926c);
                case 5:
                    return new C4420l(this.f12925b, this.f12926c);
                case 6:
                    return new C4422n(this.f12925b, this.f12926c);
                case 7:
                    return new C4423o(this.f12925b, this.f12926c);
                case 8:
                    return new C4412e(this.f12925b, this.f12926c);
                default:
                    return new C4411d(this.f12925b, this.f12926c);
            }
        }
    }
}
