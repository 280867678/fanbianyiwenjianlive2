package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public class Dimension {

    /* renamed from: a */
    public static final Object f2863a = new Object();

    /* renamed from: b */
    public static final Object f2864b = new Object();

    /* renamed from: c */
    public static final Object f2865c = new Object();

    /* renamed from: d */
    public static final Object f2866d = new Object();

    /* renamed from: e */
    public static final Object f2867e = new Object();

    /* renamed from: f */
    int f2868f;

    /* renamed from: g */
    int f2869g;

    /* renamed from: h */
    float f2870h;

    /* renamed from: i */
    int f2871i;

    /* renamed from: j */
    float f2872j;

    /* renamed from: k */
    Object f2873k;

    /* renamed from: l */
    boolean f2874l;

    /* renamed from: m */
    private final int f2875m;

    /* loaded from: classes.dex */
    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    /* renamed from: a */
    public Dimension m41314a(float f) {
        return this;
    }

    private Dimension() {
        this.f2875m = -2;
        this.f2868f = 0;
        this.f2869g = Integer.MAX_VALUE;
        this.f2870h = 1.0f;
        this.f2871i = 0;
        this.f2872j = 1.0f;
        this.f2873k = f2864b;
        this.f2874l = false;
    }

    private Dimension(Object obj) {
        this.f2875m = -2;
        this.f2868f = 0;
        this.f2869g = Integer.MAX_VALUE;
        this.f2870h = 1.0f;
        this.f2871i = 0;
        this.f2872j = 1.0f;
        this.f2873k = f2864b;
        this.f2874l = false;
        this.f2873k = obj;
    }

    /* renamed from: a */
    public static Dimension m41313a(int i) {
        Dimension dimension = new Dimension();
        dimension.m41297e(i);
        return dimension;
    }

    /* renamed from: a */
    public static Dimension m41311a(Object obj) {
        Dimension dimension = new Dimension();
        dimension.m41296e(obj);
        return dimension;
    }

    /* renamed from: b */
    public static Dimension m41307b(int i) {
        Dimension dimension = new Dimension(f2863a);
        dimension.m41295f(i);
        return dimension;
    }

    /* renamed from: b */
    public static Dimension m41306b(Object obj) {
        Dimension dimension = new Dimension(f2863a);
        dimension.m41294f(obj);
        return dimension;
    }

    /* renamed from: a */
    public static Dimension m41310a(Object obj, float f) {
        Dimension dimension = new Dimension(f2867e);
        dimension.m41305b(obj, f);
        return dimension;
    }

    /* renamed from: a */
    public static Dimension m41315a() {
        return new Dimension(f2866d);
    }

    /* renamed from: b */
    public static Dimension m41309b() {
        return new Dimension(f2864b);
    }

    /* renamed from: c */
    public static Dimension m41304c() {
        return new Dimension(f2865c);
    }

    /* renamed from: b */
    public Dimension m41305b(Object obj, float f) {
        this.f2870h = f;
        return this;
    }

    /* renamed from: c */
    public Dimension m41303c(int i) {
        if (i >= 0) {
            this.f2868f = i;
        }
        return this;
    }

    /* renamed from: c */
    public Dimension m41302c(Object obj) {
        if (obj == f2864b) {
            this.f2868f = -2;
        }
        return this;
    }

    /* renamed from: d */
    public Dimension m41300d(int i) {
        if (this.f2869g >= 0) {
            this.f2869g = i;
        }
        return this;
    }

    /* renamed from: d */
    public Dimension m41299d(Object obj) {
        Object obj2 = f2864b;
        if (obj == obj2 && this.f2874l) {
            this.f2873k = obj2;
            this.f2869g = Integer.MAX_VALUE;
        }
        return this;
    }

    /* renamed from: e */
    public Dimension m41297e(int i) {
        this.f2874l = true;
        return this;
    }

    /* renamed from: e */
    public Dimension m41296e(Object obj) {
        this.f2873k = obj;
        this.f2874l = true;
        return this;
    }

    /* renamed from: f */
    public Dimension m41294f(Object obj) {
        this.f2873k = obj;
        if (obj instanceof Integer) {
            this.f2871i = ((Integer) obj).intValue();
            this.f2873k = null;
        }
        return this;
    }

    /* renamed from: f */
    public Dimension m41295f(int i) {
        this.f2873k = null;
        this.f2871i = i;
        return this;
    }

    /* renamed from: g */
    void m41293g(int i) {
        this.f2874l = false;
        this.f2873k = null;
        this.f2871i = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m41301d() {
        return this.f2871i;
    }

    /* renamed from: b */
    void m41308b(float f) {
        this.f2872j = f;
    }

    /* renamed from: e */
    float m41298e() {
        return this.f2872j;
    }

    /* renamed from: a */
    public void m41312a(State state, ConstraintWidget constraintWidget, int i) {
        int i2 = 2;
        if (i == 0) {
            if (this.f2874l) {
                constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                Object obj = this.f2873k;
                if (obj == f2864b) {
                    i2 = 1;
                } else if (obj != f2867e) {
                    i2 = 0;
                }
                constraintWidget.m41119a(i2, this.f2868f, this.f2869g, this.f2870h);
                return;
            }
            int i3 = this.f2868f;
            if (i3 > 0) {
                constraintWidget.m41037r(i3);
            }
            int i4 = this.f2869g;
            if (i4 < Integer.MAX_VALUE) {
                constraintWidget.m41058h(i4);
            }
            Object obj2 = this.f2873k;
            if (obj2 == f2864b) {
                constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            } else if (obj2 == f2866d) {
                constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            } else if (obj2 == null) {
                constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.m41041p(this.f2871i);
            }
        } else if (this.f2874l) {
            constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            Object obj3 = this.f2873k;
            if (obj3 == f2864b) {
                i2 = 1;
            } else if (obj3 != f2867e) {
                i2 = 0;
            }
            constraintWidget.m41080b(i2, this.f2868f, this.f2869g, this.f2870h);
        } else {
            int i5 = this.f2868f;
            if (i5 > 0) {
                constraintWidget.m41035s(i5);
            }
            int i6 = this.f2869g;
            if (i6 < Integer.MAX_VALUE) {
                constraintWidget.m41056i(i6);
            }
            Object obj4 = this.f2873k;
            if (obj4 == f2864b) {
                constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            } else if (obj4 == f2866d) {
                constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            } else if (obj4 == null) {
                constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.m41039q(this.f2871i);
            }
        }
    }
}
