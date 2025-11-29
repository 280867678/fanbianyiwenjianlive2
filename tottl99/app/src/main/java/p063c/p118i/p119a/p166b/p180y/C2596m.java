package p063c.p118i.p119a.p166b.p180y;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p063c.p118i.p119a.p166b.C2541l;

/* renamed from: c.i.a.b.y.m */
/* loaded from: classes.dex */
public class C2596m {

    /* renamed from: a */
    public static final AbstractC2583c f11903a = new C2594k(0.5f);

    /* renamed from: b */
    C2584d f11904b;

    /* renamed from: c */
    C2584d f11905c;

    /* renamed from: d */
    C2584d f11906d;

    /* renamed from: e */
    C2584d f11907e;

    /* renamed from: f */
    AbstractC2583c f11908f;

    /* renamed from: g */
    AbstractC2583c f11909g;

    /* renamed from: h */
    AbstractC2583c f11910h;

    /* renamed from: i */
    AbstractC2583c f11911i;

    /* renamed from: j */
    C2586f f11912j;

    /* renamed from: k */
    C2586f f11913k;

    /* renamed from: l */
    C2586f f11914l;

    /* renamed from: m */
    C2586f f11915m;

    /* renamed from: c.i.a.b.y.m$b */
    /* loaded from: classes.dex */
    public static final class C2598b {

        /* renamed from: a */
        private C2584d f11916a;

        /* renamed from: b */
        private C2584d f11917b;

        /* renamed from: c */
        private C2584d f11918c;

        /* renamed from: d */
        private C2584d f11919d;

        /* renamed from: e */
        private AbstractC2583c f11920e;

        /* renamed from: f */
        private AbstractC2583c f11921f;

        /* renamed from: g */
        private AbstractC2583c f11922g;

        /* renamed from: h */
        private AbstractC2583c f11923h;

        /* renamed from: i */
        private C2586f f11924i;

        /* renamed from: j */
        private C2586f f11925j;

        /* renamed from: k */
        private C2586f f11926k;

        /* renamed from: l */
        private C2586f f11927l;

        public C2598b() {
            this.f11916a = C2592i.m12895b();
            this.f11917b = C2592i.m12895b();
            this.f11918c = C2592i.m12895b();
            this.f11919d = C2592i.m12895b();
            this.f11920e = new C2581a(0.0f);
            this.f11921f = new C2581a(0.0f);
            this.f11922g = new C2581a(0.0f);
            this.f11923h = new C2581a(0.0f);
            this.f11924i = C2592i.m12896c();
            this.f11925j = C2592i.m12896c();
            this.f11926k = C2592i.m12896c();
            this.f11927l = C2592i.m12896c();
        }

        public C2598b(C2596m c2596m) {
            this.f11916a = C2592i.m12895b();
            this.f11917b = C2592i.m12895b();
            this.f11918c = C2592i.m12895b();
            this.f11919d = C2592i.m12895b();
            this.f11920e = new C2581a(0.0f);
            this.f11921f = new C2581a(0.0f);
            this.f11922g = new C2581a(0.0f);
            this.f11923h = new C2581a(0.0f);
            this.f11924i = C2592i.m12896c();
            this.f11925j = C2592i.m12896c();
            this.f11926k = C2592i.m12896c();
            this.f11927l = C2592i.m12896c();
            this.f11916a = c2596m.f11904b;
            this.f11917b = c2596m.f11905c;
            this.f11918c = c2596m.f11906d;
            this.f11919d = c2596m.f11907e;
            this.f11920e = c2596m.f11908f;
            this.f11921f = c2596m.f11909g;
            this.f11922g = c2596m.f11910h;
            this.f11923h = c2596m.f11911i;
            this.f11924i = c2596m.f11912j;
            this.f11925j = c2596m.f11913k;
            this.f11926k = c2596m.f11914l;
            this.f11927l = c2596m.f11915m;
        }

        /* renamed from: n */
        private static float m12941n(C2584d c2584d) {
            if (c2584d instanceof C2595l) {
                return ((C2595l) c2584d).f11902a;
            }
            if (!(c2584d instanceof C2585e)) {
                return -1.0f;
            }
            return ((C2585e) c2584d).f11848a;
        }

        /* renamed from: A */
        public C2598b mo9360A(AbstractC2583c abstractC2583c) {
            this.f11922g = abstractC2583c;
            return this;
        }

        /* renamed from: B */
        public C2598b mo9361B(C2586f c2586f) {
            this.f11924i = c2586f;
            return this;
        }

        /* renamed from: C */
        public C2598b mo9362C(int i, AbstractC2583c abstractC2583c) {
            return mo9363D(C2592i.m12894a(i)).mo9365F(abstractC2583c);
        }

        /* renamed from: D */
        public C2598b mo9363D(C2584d c2584d) {
            this.f11916a = c2584d;
            float m12941n = m12941n(c2584d);
            if (m12941n != -1.0f) {
                mo9364E(m12941n);
            }
            return this;
        }

        /* renamed from: E */
        public C2598b mo9364E(float f) {
            this.f11920e = new C2581a(f);
            return this;
        }

        /* renamed from: F */
        public C2598b mo9365F(AbstractC2583c abstractC2583c) {
            this.f11920e = abstractC2583c;
            return this;
        }

        /* renamed from: G */
        public C2598b mo9366G(int i, AbstractC2583c abstractC2583c) {
            return mo9367H(C2592i.m12894a(i)).mo9369J(abstractC2583c);
        }

        /* renamed from: H */
        public C2598b mo9367H(C2584d c2584d) {
            this.f11917b = c2584d;
            float m12941n = m12941n(c2584d);
            if (m12941n != -1.0f) {
                mo9368I(m12941n);
            }
            return this;
        }

        /* renamed from: I */
        public C2598b mo9368I(float f) {
            this.f11921f = new C2581a(f);
            return this;
        }

        /* renamed from: J */
        public C2598b mo9369J(AbstractC2583c abstractC2583c) {
            this.f11921f = abstractC2583c;
            return this;
        }

        /* renamed from: m */
        public C2596m mo9370m() {
            return new C2596m(this);
        }

        /* renamed from: o */
        public C2598b mo9371o(float f) {
            return mo9364E(f).mo9368I(f).mo9382z(f).mo9378v(f);
        }

        /* renamed from: p */
        public C2598b mo9372p(AbstractC2583c abstractC2583c) {
            return mo9365F(abstractC2583c).mo9369J(abstractC2583c).mo9360A(abstractC2583c).mo9379w(abstractC2583c);
        }

        /* renamed from: q */
        public C2598b mo9373q(int i, float f) {
            return mo9374r(C2592i.m12894a(i)).mo9371o(f);
        }

        /* renamed from: r */
        public C2598b mo9374r(C2584d c2584d) {
            return mo9363D(c2584d).mo9367H(c2584d).mo9381y(c2584d).mo9377u(c2584d);
        }

        /* renamed from: s */
        public C2598b mo9375s(C2586f c2586f) {
            this.f11926k = c2586f;
            return this;
        }

        /* renamed from: t */
        public C2598b mo9376t(int i, AbstractC2583c abstractC2583c) {
            return mo9377u(C2592i.m12894a(i)).mo9379w(abstractC2583c);
        }

        /* renamed from: u */
        public C2598b mo9377u(C2584d c2584d) {
            this.f11919d = c2584d;
            float m12941n = m12941n(c2584d);
            if (m12941n != -1.0f) {
                mo9378v(m12941n);
            }
            return this;
        }

        /* renamed from: v */
        public C2598b mo9378v(float f) {
            this.f11923h = new C2581a(f);
            return this;
        }

        /* renamed from: w */
        public C2598b mo9379w(AbstractC2583c abstractC2583c) {
            this.f11923h = abstractC2583c;
            return this;
        }

        /* renamed from: x */
        public C2598b mo9380x(int i, AbstractC2583c abstractC2583c) {
            return mo9381y(C2592i.m12894a(i)).mo9360A(abstractC2583c);
        }

        /* renamed from: y */
        public C2598b mo9381y(C2584d c2584d) {
            this.f11918c = c2584d;
            float m12941n = m12941n(c2584d);
            if (m12941n != -1.0f) {
                mo9382z(m12941n);
            }
            return this;
        }

        /* renamed from: z */
        public C2598b mo9382z(float f) {
            this.f11922g = new C2581a(f);
            return this;
        }
    }

    /* renamed from: c.i.a.b.y.m$c */
    /* loaded from: classes.dex */
    public interface AbstractC2599c {
        /* renamed from: a */
        AbstractC2583c mo9338a(AbstractC2583c abstractC2583c);
    }

    public C2596m() {
        this.f11904b = C2592i.m12895b();
        this.f11905c = C2592i.m12895b();
        this.f11906d = C2592i.m12895b();
        this.f11907e = C2592i.m12895b();
        this.f11908f = new C2581a(0.0f);
        this.f11909g = new C2581a(0.0f);
        this.f11910h = new C2581a(0.0f);
        this.f11911i = new C2581a(0.0f);
        this.f11912j = C2592i.m12896c();
        this.f11913k = C2592i.m12896c();
        this.f11914l = C2592i.m12896c();
        this.f11915m = C2592i.m12896c();
    }

    private C2596m(C2598b c2598b) {
        this.f11904b = c2598b.f11916a;
        this.f11905c = c2598b.f11917b;
        this.f11906d = c2598b.f11918c;
        this.f11907e = c2598b.f11919d;
        this.f11908f = c2598b.f11920e;
        this.f11909g = c2598b.f11921f;
        this.f11910h = c2598b.f11922g;
        this.f11911i = c2598b.f11923h;
        this.f11912j = c2598b.f11924i;
        this.f11913k = c2598b.f11925j;
        this.f11914l = c2598b.f11926k;
        this.f11915m = c2598b.f11927l;
    }

    /* renamed from: a */
    public static C2598b m12904a() {
        return new C2598b();
    }

    /* renamed from: b */
    public static C2598b m12905b(Context context, int i, int i2) {
        return m12906c(context, i, i2, 0);
    }

    /* renamed from: c */
    private static C2598b m12906c(Context context, int i, int i2, int i3) {
        return m12907d(context, i, i2, new C2581a(i3));
    }

    /* renamed from: d */
    private static C2598b m12907d(Context context, int i, int i2, AbstractC2583c abstractC2583c) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2541l.f11414X5);
        try {
            int i3 = obtainStyledAttributes.getInt(C2541l.f11424Y5, 0);
            int i4 = obtainStyledAttributes.getInt(C2541l.f11456b6, i3);
            int i5 = obtainStyledAttributes.getInt(C2541l.f11467c6, i3);
            int i6 = obtainStyledAttributes.getInt(C2541l.f11445a6, i3);
            int i7 = obtainStyledAttributes.getInt(C2541l.f11434Z5, i3);
            AbstractC2583c m12911m = m12911m(obtainStyledAttributes, C2541l.f11478d6, abstractC2583c);
            AbstractC2583c m12911m2 = m12911m(obtainStyledAttributes, C2541l.f11511g6, m12911m);
            AbstractC2583c m12911m3 = m12911m(obtainStyledAttributes, C2541l.f11522h6, m12911m);
            AbstractC2583c m12911m4 = m12911m(obtainStyledAttributes, C2541l.f11500f6, m12911m);
            return new C2598b().mo9362C(i4, m12911m2).mo9366G(i5, m12911m3).mo9380x(i6, m12911m4).mo9376t(i7, m12911m(obtainStyledAttributes, C2541l.f11489e6, m12911m));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: e */
    public static C2598b m12908e(Context context, AttributeSet attributeSet, int i, int i2) {
        return m12909f(context, attributeSet, i, i2, 0);
    }

    /* renamed from: f */
    public static C2598b m12909f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return m12910g(context, attributeSet, i, i2, new C2581a(i3));
    }

    /* renamed from: g */
    public static C2598b m12910g(Context context, AttributeSet attributeSet, int i, int i2, AbstractC2583c abstractC2583c) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11293L4, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C2541l.f11303M4, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(C2541l.f11313N4, 0);
        obtainStyledAttributes.recycle();
        return m12907d(context, resourceId, resourceId2, abstractC2583c);
    }

    /* renamed from: m */
    private static AbstractC2583c m12911m(TypedArray typedArray, int i, AbstractC2583c abstractC2583c) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return abstractC2583c;
        }
        int i2 = peekValue.type;
        return i2 == 5 ? new C2581a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new C2594k(peekValue.getFraction(1.0f, 1.0f)) : abstractC2583c;
    }

    /* renamed from: h */
    public C2586f mo9343h() {
        return this.f11914l;
    }

    /* renamed from: i */
    public C2584d mo9344i() {
        return this.f11907e;
    }

    /* renamed from: j */
    public AbstractC2583c mo9345j() {
        return this.f11911i;
    }

    /* renamed from: k */
    public C2584d mo9346k() {
        return this.f11906d;
    }

    /* renamed from: l */
    public AbstractC2583c mo9347l() {
        return this.f11910h;
    }

    /* renamed from: n */
    public C2586f mo9348n() {
        return this.f11915m;
    }

    /* renamed from: o */
    public C2586f mo9349o() {
        return this.f11913k;
    }

    /* renamed from: p */
    public C2586f mo9350p() {
        return this.f11912j;
    }

    /* renamed from: q */
    public C2584d mo9351q() {
        return this.f11904b;
    }

    /* renamed from: r */
    public AbstractC2583c mo9352r() {
        return this.f11908f;
    }

    /* renamed from: s */
    public C2584d mo9353s() {
        return this.f11905c;
    }

    /* renamed from: t */
    public AbstractC2583c mo9354t() {
        return this.f11909g;
    }

    /* renamed from: u */
    public boolean mo9355u(RectF rectF) {
        boolean z = this.f11915m.getClass().equals(C2586f.class) && this.f11913k.getClass().equals(C2586f.class) && this.f11912j.getClass().equals(C2586f.class) && this.f11914l.getClass().equals(C2586f.class);
        float mo9276a = this.f11908f.mo9276a(rectF);
        return z && ((this.f11909g.mo9276a(rectF) > mo9276a ? 1 : (this.f11909g.mo9276a(rectF) == mo9276a ? 0 : -1)) == 0 && (this.f11911i.mo9276a(rectF) > mo9276a ? 1 : (this.f11911i.mo9276a(rectF) == mo9276a ? 0 : -1)) == 0 && (this.f11910h.mo9276a(rectF) > mo9276a ? 1 : (this.f11910h.mo9276a(rectF) == mo9276a ? 0 : -1)) == 0) && ((this.f11905c instanceof C2595l) && (this.f11904b instanceof C2595l) && (this.f11906d instanceof C2595l) && (this.f11907e instanceof C2595l));
    }

    /* renamed from: v */
    public C2598b mo9356v() {
        return new C2598b(this);
    }

    /* renamed from: w */
    public C2596m mo9357w(float f) {
        return mo9356v().mo9371o(f).mo9370m();
    }

    /* renamed from: x */
    public C2596m mo9358x(AbstractC2583c abstractC2583c) {
        return mo9356v().mo9372p(abstractC2583c).mo9370m();
    }

    /* renamed from: y */
    public C2596m mo9359y(AbstractC2599c abstractC2599c) {
        return mo9356v().mo9365F(abstractC2599c.mo9338a(mo9352r())).mo9369J(abstractC2599c.mo9338a(mo9354t())).mo9379w(abstractC2599c.mo9338a(mo9345j())).mo9360A(abstractC2599c.mo9338a(mo9347l())).mo9370m();
    }
}
