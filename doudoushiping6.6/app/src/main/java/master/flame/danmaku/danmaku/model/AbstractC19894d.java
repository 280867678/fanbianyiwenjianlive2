package master.flame.danmaku.danmaku.model;

import android.util.SparseArray;

/* renamed from: master.flame.danmaku.danmaku.model.d */
/* loaded from: classes.dex */
public abstract class AbstractC19894d {

    /* renamed from: a */
    public static final String f60851a = "/n";

    /* renamed from: b */
    public static final int f60852b = 1;

    /* renamed from: c */
    public static final int f60853c = 6;

    /* renamed from: d */
    public static final int f60854d = 5;

    /* renamed from: e */
    public static final int f60855e = 4;

    /* renamed from: f */
    public static final int f60856f = 7;

    /* renamed from: g */
    public static final int f60857g = 0;

    /* renamed from: h */
    public static final int f60858h = 0;

    /* renamed from: i */
    public static final int f60859i = 1;

    /* renamed from: j */
    public static final int f60860j = 1;

    /* renamed from: k */
    public static final int f60861k = 2;

    /* renamed from: B */
    public C19897g f60863B;

    /* renamed from: C */
    public int f60864C;

    /* renamed from: D */
    public int f60865D;

    /* renamed from: H */
    public AbstractC19911o<?> f60869H;

    /* renamed from: I */
    public boolean f60870I;

    /* renamed from: J */
    public boolean f60871J;

    /* renamed from: L */
    public String f60873L;

    /* renamed from: M */
    public boolean f60874M;

    /* renamed from: N */
    protected C19896f f60875N;

    /* renamed from: U */
    private long f60882U;

    /* renamed from: l */
    public long f60885l;

    /* renamed from: m */
    public CharSequence f60886m;

    /* renamed from: n */
    public String[] f60887n;

    /* renamed from: o */
    public Object f60888o;

    /* renamed from: p */
    public Object f60889p;

    /* renamed from: q */
    public int f60890q;

    /* renamed from: r */
    public float f60891r;

    /* renamed from: s */
    public float f60892s;

    /* renamed from: t */
    public int f60893t;

    /* renamed from: u */
    public int f60894u = 0;

    /* renamed from: v */
    public float f60895v = -1.0f;

    /* renamed from: w */
    public int f60896w = 0;

    /* renamed from: x */
    public int f60897x = 0;

    /* renamed from: y */
    public byte f60898y = 0;

    /* renamed from: z */
    public float f60899z = -1.0f;

    /* renamed from: A */
    public float f60862A = -1.0f;

    /* renamed from: V */
    private int f60883V = 0;

    /* renamed from: E */
    public int f60866E = 0;

    /* renamed from: F */
    public int f60867F = 0;

    /* renamed from: G */
    public int f60868G = -1;

    /* renamed from: K */
    public int f60872K = 0;

    /* renamed from: O */
    protected int f60876O = C19893c.f60849a;

    /* renamed from: P */
    public int f60877P = 0;

    /* renamed from: Q */
    public int f60878Q = -1;

    /* renamed from: R */
    public C19900j f60879R = null;

    /* renamed from: S */
    public int f60880S = 0;

    /* renamed from: T */
    public int f60881T = -1;

    /* renamed from: W */
    private SparseArray<Object> f60884W = new SparseArray<>();

    /* renamed from: a */
    public abstract void mo8821a(AbstractC19910n nVar, float f, float f2);

    /* renamed from: a */
    public abstract float[] mo8820a(AbstractC19910n nVar, long j);

    /* renamed from: k */
    public abstract float mo8816k();

    /* renamed from: l */
    public abstract float mo8815l();

    /* renamed from: m */
    public abstract float mo8814m();

    /* renamed from: n */
    public abstract float mo8813n();

    /* renamed from: o */
    public abstract int mo8812o();

    /* renamed from: a */
    public long m8925a() {
        return this.f60863B.f60902a;
    }

    /* renamed from: a */
    public void m8919a(C19897g gVar) {
        this.f60863B = gVar;
    }

    /* renamed from: a */
    public int m8918a(AbstractC19910n nVar) {
        return nVar.mo8855a(this);
    }

    /* renamed from: b */
    public boolean m8916b() {
        return this.f60899z > -1.0f && this.f60862A > -1.0f && this.f60866E == this.f60879R.f60911a;
    }

    /* renamed from: a */
    public void mo8819a(AbstractC19910n nVar, boolean z) {
        nVar.mo8849b(this, z);
        this.f60866E = this.f60879R.f60911a;
    }

    /* renamed from: c */
    public boolean m8912c() {
        return this.f60868G == this.f60879R.f60916f;
    }

    /* renamed from: b */
    public void m8913b(AbstractC19910n nVar, boolean z) {
        nVar.mo8854a(this, z);
        this.f60868G = this.f60879R.f60916f;
    }

    /* renamed from: d */
    public AbstractC19911o<?> m8910d() {
        return this.f60869H;
    }

    /* renamed from: e */
    public boolean mo8898e() {
        return this.f60865D == 1 && this.f60883V == this.f60879R.f60912b;
    }

    /* renamed from: f */
    public boolean m8908f() {
        C19896f fVar = this.f60875N;
        return fVar == null || m8922a(fVar.f60900a);
    }

    /* renamed from: a */
    public boolean m8922a(long j) {
        return j - m8900s() >= this.f60863B.f60902a;
    }

    /* renamed from: g */
    public boolean m8907g() {
        C19896f fVar = this.f60875N;
        return fVar == null || m8914b(fVar.f60900a);
    }

    /* renamed from: b */
    public boolean m8914b(long j) {
        long s = j - m8900s();
        return s <= 0 || s >= this.f60863B.f60902a;
    }

    /* renamed from: h */
    public boolean m8906h() {
        C19896f fVar = this.f60875N;
        return fVar == null || fVar.f60900a < m8900s();
    }

    /* renamed from: i */
    public boolean m8905i() {
        if (this.f60878Q == this.f60879R.f60913c) {
            return true;
        }
        this.f60877P = 0;
        return false;
    }

    /* renamed from: j */
    public boolean m8904j() {
        return this.f60878Q == this.f60879R.f60913c && this.f60877P != 0;
    }

    /* renamed from: a */
    public boolean m8924a(int i) {
        return this.f60878Q == this.f60879R.f60913c && (this.f60877P & i) == i;
    }

    /* renamed from: a */
    public void m8917a(boolean z) {
        if (z) {
            this.f60883V = this.f60879R.f60912b;
            this.f60865D = 1;
            return;
        }
        this.f60865D = 0;
    }

    /* renamed from: p */
    public C19896f m8903p() {
        return this.f60875N;
    }

    /* renamed from: a */
    public void m8920a(C19896f fVar) {
        this.f60875N = fVar;
    }

    /* renamed from: q */
    public int m8902q() {
        return this.f60876O;
    }

    /* renamed from: a */
    public void m8921a(Object obj) {
        this.f60889p = obj;
    }

    /* renamed from: a */
    public void m8923a(int i, Object obj) {
        this.f60884W.put(i, obj);
    }

    /* renamed from: b */
    public Object m8915b(int i) {
        SparseArray<Object> sparseArray = this.f60884W;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    /* renamed from: c */
    public void m8911c(long j) {
        this.f60885l = j;
        this.f60867F = this.f60879R.f60915e;
    }

    /* renamed from: d */
    public void m8909d(long j) {
        this.f60882U = j;
        this.f60885l = 0L;
    }

    /* renamed from: r */
    public long m8901r() {
        return this.f60882U;
    }

    /* renamed from: s */
    public long m8900s() {
        C19900j jVar = this.f60879R;
        if (jVar != null && jVar.f60915e == this.f60867F) {
            return this.f60882U + this.f60885l;
        }
        this.f60885l = 0L;
        return this.f60882U;
    }

    /* renamed from: t */
    public boolean m8899t() {
        C19900j jVar = this.f60879R;
        if (jVar != null && jVar.f60915e == this.f60867F) {
            return this.f60885l != 0;
        }
        this.f60885l = 0L;
        return false;
    }
}
