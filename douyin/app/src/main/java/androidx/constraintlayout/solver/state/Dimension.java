package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public class Dimension {
    public static final Object i = new Object();
    public static final Object j = new Object();
    public static final Object k = new Object();
    public static final Object l = new Object();
    public static final Object m = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final int f456a;

    /* renamed from: b  reason: collision with root package name */
    int f457b;

    /* renamed from: c  reason: collision with root package name */
    int f458c;

    /* renamed from: d  reason: collision with root package name */
    float f459d;
    int e;
    float f;
    Object g;
    boolean h;

    /* loaded from: classes.dex */
    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    private Dimension() {
        this.f456a = -2;
        this.f457b = 0;
        this.f458c = Integer.MAX_VALUE;
        this.f459d = 1.0f;
        this.e = 0;
        this.f = 1.0f;
        this.g = j;
        this.h = false;
    }

    public static Dimension b(Object obj, float f) {
        Dimension dimension = new Dimension(m);
        dimension.a(obj, f);
        return dimension;
    }

    public static Dimension c() {
        return new Dimension(l);
    }

    public static Dimension d() {
        return new Dimension(k);
    }

    public static Dimension e(Object obj) {
        Dimension dimension = new Dimension(i);
        dimension.a(obj);
        return dimension;
    }

    public static Dimension f(Object obj) {
        Dimension dimension = new Dimension();
        dimension.d(obj);
        return dimension;
    }

    public static Dimension g(int i2) {
        Dimension dimension = new Dimension();
        dimension.e(i2);
        return dimension;
    }

    public Dimension a(float f) {
        return this;
    }

    public Dimension a(Object obj, float f) {
        this.f459d = f;
        return this;
    }

    public Dimension a(Object obj) {
        this.g = obj;
        if (obj instanceof Integer) {
            this.e = ((Integer) obj).intValue();
            this.g = null;
        }
        return this;
    }

    public Dimension c(int i2) {
        if (i2 >= 0) {
            this.f457b = i2;
        }
        return this;
    }

    public Dimension d(Object obj) {
        this.g = obj;
        this.h = true;
        return this;
    }

    public static Dimension e() {
        return new Dimension(j);
    }

    public static Dimension f(int i2) {
        Dimension dimension = new Dimension(i);
        dimension.a(i2);
        return dimension;
    }

    public Dimension b(int i2) {
        if (this.f458c >= 0) {
            this.f458c = i2;
        }
        return this;
    }

    public Dimension c(Object obj) {
        if (obj == j) {
            this.f457b = -2;
        }
        return this;
    }

    void d(int i2) {
        this.h = false;
        this.g = null;
        this.e = i2;
    }

    public Dimension e(int i2) {
        this.h = true;
        return this;
    }

    public Dimension b(Object obj) {
        Object obj2 = j;
        if (obj == obj2 && this.h) {
            this.g = obj2;
            this.f458c = Integer.MAX_VALUE;
        }
        return this;
    }

    public Dimension a(int i2) {
        this.g = null;
        this.e = i2;
        return this;
    }

    float a() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.e;
    }

    public void a(State state, ConstraintWidget constraintWidget, int i2) {
        int i3 = 2;
        if (i2 == 0) {
            if (this.h) {
                constraintWidget.a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                Object obj = this.g;
                if (obj == j) {
                    i3 = 1;
                } else if (obj != m) {
                    i3 = 0;
                }
                constraintWidget.a(i3, this.f457b, this.f458c, this.f459d);
                return;
            }
            int i4 = this.f457b;
            if (i4 > 0) {
                constraintWidget.t(i4);
            }
            int i5 = this.f458c;
            if (i5 < Integer.MAX_VALUE) {
                constraintWidget.r(i5);
            }
            Object obj2 = this.g;
            if (obj2 == j) {
                constraintWidget.a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            } else if (obj2 == l) {
                constraintWidget.a(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            } else if (obj2 == null) {
                constraintWidget.a(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.w(this.e);
            }
        } else if (this.h) {
            constraintWidget.b(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            Object obj3 = this.g;
            if (obj3 == j) {
                i3 = 1;
            } else if (obj3 != m) {
                i3 = 0;
            }
            constraintWidget.b(i3, this.f457b, this.f458c, this.f459d);
        } else {
            int i6 = this.f457b;
            if (i6 > 0) {
                constraintWidget.s(i6);
            }
            int i7 = this.f458c;
            if (i7 < Integer.MAX_VALUE) {
                constraintWidget.q(i7);
            }
            Object obj4 = this.g;
            if (obj4 == j) {
                constraintWidget.b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            } else if (obj4 == l) {
                constraintWidget.b(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            } else if (obj4 == null) {
                constraintWidget.b(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.o(this.e);
            }
        }
    }

    void b(float f) {
        this.f = f;
    }

    private Dimension(Object obj) {
        this.f456a = -2;
        this.f457b = 0;
        this.f458c = Integer.MAX_VALUE;
        this.f459d = 1.0f;
        this.e = 0;
        this.f = 1.0f;
        this.g = j;
        this.h = false;
        this.g = obj;
    }
}
