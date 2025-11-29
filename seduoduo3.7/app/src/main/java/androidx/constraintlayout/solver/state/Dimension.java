package androidx.constraintlayout.solver.state;

/* loaded from: classes.dex */
public class Dimension {

    /* renamed from: a */
    public static final Object f2223a = new Object();

    /* renamed from: b */
    public static final Object f2224b = new Object();

    /* renamed from: c */
    public static final Object f2225c = new Object();

    /* renamed from: d */
    public static final Object f2226d = new Object();

    /* renamed from: e */
    public static final Object f2227e = new Object();

    /* renamed from: f */
    public final int f2228f;

    /* renamed from: g */
    public int f2229g;

    /* renamed from: h */
    public int f2230h;

    /* renamed from: i */
    public float f2231i;

    /* renamed from: j */
    public int f2232j;

    /* renamed from: k */
    public float f2233k;

    /* renamed from: l */
    public Object f2234l;

    /* renamed from: m */
    public boolean f2235m;

    /* loaded from: classes.dex */
    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    public Dimension() {
        this.f2228f = -2;
        this.f2229g = 0;
        this.f2230h = Integer.MAX_VALUE;
        this.f2231i = 1.0f;
        this.f2232j = 0;
        this.f2233k = 1.0f;
        this.f2234l = f2224b;
        this.f2235m = false;
    }

    /* renamed from: a */
    public static Dimension m40849a(Object obj) {
        Dimension dimension = new Dimension(f2223a);
        dimension.m40848b(obj);
        return dimension;
    }

    /* renamed from: b */
    public Dimension m40848b(Object obj) {
        this.f2234l = obj;
        if (obj instanceof Integer) {
            this.f2232j = ((Integer) obj).intValue();
            this.f2234l = null;
        }
        return this;
    }

    public Dimension(Object obj) {
        this.f2228f = -2;
        this.f2229g = 0;
        this.f2230h = Integer.MAX_VALUE;
        this.f2231i = 1.0f;
        this.f2232j = 0;
        this.f2233k = 1.0f;
        this.f2234l = f2224b;
        this.f2235m = false;
        this.f2234l = obj;
    }
}
