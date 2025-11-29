package p063c.p118i.p119a.p166b.p180y;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p063c.p118i.p119a.p166b.C2559l;

/* renamed from: c.i.a.b.y.m */
/* loaded from: classes.dex */
public class C2614m {

    /* renamed from: a */
    public static final AbstractC2601c f11909a = new C2612k(0.5f);

    /* renamed from: b */
    C2602d f11910b;

    /* renamed from: c */
    C2602d f11911c;

    /* renamed from: d */
    C2602d f11912d;

    /* renamed from: e */
    C2602d f11913e;

    /* renamed from: f */
    AbstractC2601c f11914f;

    /* renamed from: g */
    AbstractC2601c f11915g;

    /* renamed from: h */
    AbstractC2601c f11916h;

    /* renamed from: i */
    AbstractC2601c f11917i;

    /* renamed from: j */
    C2604f f11918j;

    /* renamed from: k */
    C2604f f11919k;

    /* renamed from: l */
    C2604f f11920l;

    /* renamed from: m */
    C2604f f11921m;

    /* renamed from: c.i.a.b.y.m$b */
    /* loaded from: classes.dex */
    public static final class C2616b {

        /* renamed from: a */
        private C2602d f11922a;

        /* renamed from: b */
        private C2602d f11923b;

        /* renamed from: c */
        private C2602d f11924c;

        /* renamed from: d */
        private C2602d f11925d;

        /* renamed from: e */
        private AbstractC2601c f11926e;

        /* renamed from: f */
        private AbstractC2601c f11927f;

        /* renamed from: g */
        private AbstractC2601c f11928g;

        /* renamed from: h */
        private AbstractC2601c f11929h;

        /* renamed from: i */
        private C2604f f11930i;

        /* renamed from: j */
        private C2604f f11931j;

        /* renamed from: k */
        private C2604f f11932k;

        /* renamed from: l */
        private C2604f f11933l;

        public C2616b() {
            this.f11922a = C2610i.m16543b();
            this.f11923b = C2610i.m16543b();
            this.f11924c = C2610i.m16543b();
            this.f11925d = C2610i.m16543b();
            this.f11926e = new C2599a(0.0f);
            this.f11927f = new C2599a(0.0f);
            this.f11928g = new C2599a(0.0f);
            this.f11929h = new C2599a(0.0f);
            this.f11930i = C2610i.m16542c();
            this.f11931j = C2610i.m16542c();
            this.f11932k = C2610i.m16542c();
            this.f11933l = C2610i.m16542c();
        }

        public C2616b(C2614m c2614m) {
            this.f11922a = C2610i.m16543b();
            this.f11923b = C2610i.m16543b();
            this.f11924c = C2610i.m16543b();
            this.f11925d = C2610i.m16543b();
            this.f11926e = new C2599a(0.0f);
            this.f11927f = new C2599a(0.0f);
            this.f11928g = new C2599a(0.0f);
            this.f11929h = new C2599a(0.0f);
            this.f11930i = C2610i.m16542c();
            this.f11931j = C2610i.m16542c();
            this.f11932k = C2610i.m16542c();
            this.f11933l = C2610i.m16542c();
            this.f11922a = c2614m.f11910b;
            this.f11923b = c2614m.f11911c;
            this.f11924c = c2614m.f11912d;
            this.f11925d = c2614m.f11913e;
            this.f11926e = c2614m.f11914f;
            this.f11927f = c2614m.f11915g;
            this.f11928g = c2614m.f11916h;
            this.f11929h = c2614m.f11917i;
            this.f11930i = c2614m.f11918j;
            this.f11931j = c2614m.f11919k;
            this.f11932k = c2614m.f11920l;
            this.f11933l = c2614m.f11921m;
        }

        /* renamed from: n */
        private static float m16487n(C2602d c2602d) {
            if (c2602d instanceof C2613l) {
                return ((C2613l) c2602d).f11908a;
            }
            if (!(c2602d instanceof C2603e)) {
                return -1.0f;
            }
            return ((C2603e) c2602d).f11854a;
        }

        /* renamed from: A */
        public C2616b m16510A(AbstractC2601c abstractC2601c) {
            this.f11928g = abstractC2601c;
            return this;
        }

        /* renamed from: B */
        public C2616b m16509B(C2604f c2604f) {
            this.f11930i = c2604f;
            return this;
        }

        /* renamed from: C */
        public C2616b m16508C(int i, AbstractC2601c abstractC2601c) {
            return m16507D(C2610i.m16544a(i)).m16505F(abstractC2601c);
        }

        /* renamed from: D */
        public C2616b m16507D(C2602d c2602d) {
            this.f11922a = c2602d;
            float m16487n = m16487n(c2602d);
            if (m16487n != -1.0f) {
                m16506E(m16487n);
            }
            return this;
        }

        /* renamed from: E */
        public C2616b m16506E(float f) {
            this.f11926e = new C2599a(f);
            return this;
        }

        /* renamed from: F */
        public C2616b m16505F(AbstractC2601c abstractC2601c) {
            this.f11926e = abstractC2601c;
            return this;
        }

        /* renamed from: G */
        public C2616b m16504G(int i, AbstractC2601c abstractC2601c) {
            return m16503H(C2610i.m16544a(i)).m16501J(abstractC2601c);
        }

        /* renamed from: H */
        public C2616b m16503H(C2602d c2602d) {
            this.f11923b = c2602d;
            float m16487n = m16487n(c2602d);
            if (m16487n != -1.0f) {
                m16502I(m16487n);
            }
            return this;
        }

        /* renamed from: I */
        public C2616b m16502I(float f) {
            this.f11927f = new C2599a(f);
            return this;
        }

        /* renamed from: J */
        public C2616b m16501J(AbstractC2601c abstractC2601c) {
            this.f11927f = abstractC2601c;
            return this;
        }

        /* renamed from: m */
        public C2614m m16488m() {
            return new C2614m(this);
        }

        /* renamed from: o */
        public C2616b m16486o(float f) {
            return m16506E(f).m16502I(f).m16475z(f).m16479v(f);
        }

        /* renamed from: p */
        public C2616b m16485p(AbstractC2601c abstractC2601c) {
            return m16505F(abstractC2601c).m16501J(abstractC2601c).m16510A(abstractC2601c).m16478w(abstractC2601c);
        }

        /* renamed from: q */
        public C2616b m16484q(int i, float f) {
            return m16483r(C2610i.m16544a(i)).m16486o(f);
        }

        /* renamed from: r */
        public C2616b m16483r(C2602d c2602d) {
            return m16507D(c2602d).m16503H(c2602d).m16476y(c2602d).m16480u(c2602d);
        }

        /* renamed from: s */
        public C2616b m16482s(C2604f c2604f) {
            this.f11932k = c2604f;
            return this;
        }

        /* renamed from: t */
        public C2616b m16481t(int i, AbstractC2601c abstractC2601c) {
            return m16480u(C2610i.m16544a(i)).m16478w(abstractC2601c);
        }

        /* renamed from: u */
        public C2616b m16480u(C2602d c2602d) {
            this.f11925d = c2602d;
            float m16487n = m16487n(c2602d);
            if (m16487n != -1.0f) {
                m16479v(m16487n);
            }
            return this;
        }

        /* renamed from: v */
        public C2616b m16479v(float f) {
            this.f11929h = new C2599a(f);
            return this;
        }

        /* renamed from: w */
        public C2616b m16478w(AbstractC2601c abstractC2601c) {
            this.f11929h = abstractC2601c;
            return this;
        }

        /* renamed from: x */
        public C2616b m16477x(int i, AbstractC2601c abstractC2601c) {
            return m16476y(C2610i.m16544a(i)).m16510A(abstractC2601c);
        }

        /* renamed from: y */
        public C2616b m16476y(C2602d c2602d) {
            this.f11924c = c2602d;
            float m16487n = m16487n(c2602d);
            if (m16487n != -1.0f) {
                m16475z(m16487n);
            }
            return this;
        }

        /* renamed from: z */
        public C2616b m16475z(float f) {
            this.f11928g = new C2599a(f);
            return this;
        }
    }

    /* renamed from: c.i.a.b.y.m$c */
    /* loaded from: classes.dex */
    public interface AbstractC2617c {
        /* renamed from: a */
        AbstractC2601c mo16474a(AbstractC2601c abstractC2601c);
    }

    public C2614m() {
        this.f11910b = C2610i.m16543b();
        this.f11911c = C2610i.m16543b();
        this.f11912d = C2610i.m16543b();
        this.f11913e = C2610i.m16543b();
        this.f11914f = new C2599a(0.0f);
        this.f11915g = new C2599a(0.0f);
        this.f11916h = new C2599a(0.0f);
        this.f11917i = new C2599a(0.0f);
        this.f11918j = C2610i.m16542c();
        this.f11919k = C2610i.m16542c();
        this.f11920l = C2610i.m16542c();
        this.f11921m = C2610i.m16542c();
    }

    private C2614m(C2616b c2616b) {
        this.f11910b = c2616b.f11922a;
        this.f11911c = c2616b.f11923b;
        this.f11912d = c2616b.f11924c;
        this.f11913e = c2616b.f11925d;
        this.f11914f = c2616b.f11926e;
        this.f11915g = c2616b.f11927f;
        this.f11916h = c2616b.f11928g;
        this.f11917i = c2616b.f11929h;
        this.f11918j = c2616b.f11930i;
        this.f11919k = c2616b.f11931j;
        this.f11920l = c2616b.f11932k;
        this.f11921m = c2616b.f11933l;
    }

    /* renamed from: a */
    public static C2616b m16535a() {
        return new C2616b();
    }

    /* renamed from: b */
    public static C2616b m16534b(Context context, int i, int i2) {
        return m16533c(context, i, i2, 0);
    }

    /* renamed from: c */
    private static C2616b m16533c(Context context, int i, int i2, int i3) {
        return m16532d(context, i, i2, new C2599a(i3));
    }

    /* renamed from: d */
    private static C2616b m16532d(Context context, int i, int i2, AbstractC2601c abstractC2601c) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2559l.f11420X5);
        try {
            int i3 = obtainStyledAttributes.getInt(C2559l.f11430Y5, 0);
            int i4 = obtainStyledAttributes.getInt(C2559l.f11462b6, i3);
            int i5 = obtainStyledAttributes.getInt(C2559l.f11473c6, i3);
            int i6 = obtainStyledAttributes.getInt(C2559l.f11451a6, i3);
            int i7 = obtainStyledAttributes.getInt(C2559l.f11440Z5, i3);
            AbstractC2601c m16523m = m16523m(obtainStyledAttributes, C2559l.f11484d6, abstractC2601c);
            AbstractC2601c m16523m2 = m16523m(obtainStyledAttributes, C2559l.f11517g6, m16523m);
            AbstractC2601c m16523m3 = m16523m(obtainStyledAttributes, C2559l.f11528h6, m16523m);
            AbstractC2601c m16523m4 = m16523m(obtainStyledAttributes, C2559l.f11506f6, m16523m);
            return new C2616b().m16508C(i4, m16523m2).m16504G(i5, m16523m3).m16477x(i6, m16523m4).m16481t(i7, m16523m(obtainStyledAttributes, C2559l.f11495e6, m16523m));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: e */
    public static C2616b m16531e(Context context, AttributeSet attributeSet, int i, int i2) {
        return m16530f(context, attributeSet, i, i2, 0);
    }

    /* renamed from: f */
    public static C2616b m16530f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return m16529g(context, attributeSet, i, i2, new C2599a(i3));
    }

    /* renamed from: g */
    public static C2616b m16529g(Context context, AttributeSet attributeSet, int i, int i2, AbstractC2601c abstractC2601c) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11299L4, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C2559l.f11309M4, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(C2559l.f11319N4, 0);
        obtainStyledAttributes.recycle();
        return m16532d(context, resourceId, resourceId2, abstractC2601c);
    }

    /* renamed from: m */
    private static AbstractC2601c m16523m(TypedArray typedArray, int i, AbstractC2601c abstractC2601c) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return abstractC2601c;
        }
        int i2 = peekValue.type;
        return i2 == 5 ? new C2599a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new C2612k(peekValue.getFraction(1.0f, 1.0f)) : abstractC2601c;
    }

    /* renamed from: h */
    public C2604f m16528h() {
        return this.f11920l;
    }

    /* renamed from: i */
    public C2602d m16527i() {
        return this.f11913e;
    }

    /* renamed from: j */
    public AbstractC2601c m16526j() {
        return this.f11917i;
    }

    /* renamed from: k */
    public C2602d m16525k() {
        return this.f11912d;
    }

    /* renamed from: l */
    public AbstractC2601c m16524l() {
        return this.f11916h;
    }

    /* renamed from: n */
    public C2604f m16522n() {
        return this.f11921m;
    }

    /* renamed from: o */
    public C2604f m16521o() {
        return this.f11919k;
    }

    /* renamed from: p */
    public C2604f m16520p() {
        return this.f11918j;
    }

    /* renamed from: q */
    public C2602d m16519q() {
        return this.f11910b;
    }

    /* renamed from: r */
    public AbstractC2601c m16518r() {
        return this.f11914f;
    }

    /* renamed from: s */
    public C2602d m16517s() {
        return this.f11911c;
    }

    /* renamed from: t */
    public AbstractC2601c m16516t() {
        return this.f11915g;
    }

    /* renamed from: u */
    public boolean m16515u(RectF rectF) {
        boolean z = this.f11921m.getClass().equals(C2604f.class) && this.f11919k.getClass().equals(C2604f.class) && this.f11918j.getClass().equals(C2604f.class) && this.f11920l.getClass().equals(C2604f.class);
        float mo16537a = this.f11914f.mo16537a(rectF);
        return z && ((this.f11915g.mo16537a(rectF) > mo16537a ? 1 : (this.f11915g.mo16537a(rectF) == mo16537a ? 0 : -1)) == 0 && (this.f11917i.mo16537a(rectF) > mo16537a ? 1 : (this.f11917i.mo16537a(rectF) == mo16537a ? 0 : -1)) == 0 && (this.f11916h.mo16537a(rectF) > mo16537a ? 1 : (this.f11916h.mo16537a(rectF) == mo16537a ? 0 : -1)) == 0) && ((this.f11911c instanceof C2613l) && (this.f11910b instanceof C2613l) && (this.f11912d instanceof C2613l) && (this.f11913e instanceof C2613l));
    }

    /* renamed from: v */
    public C2616b m16514v() {
        return new C2616b(this);
    }

    /* renamed from: w */
    public C2614m m16513w(float f) {
        return m16514v().m16486o(f).m16488m();
    }

    /* renamed from: x */
    public C2614m m16512x(AbstractC2601c abstractC2601c) {
        return m16514v().m16485p(abstractC2601c).m16488m();
    }

    /* renamed from: y */
    public C2614m m16511y(AbstractC2617c abstractC2617c) {
        return m16514v().m16505F(abstractC2617c.mo16474a(m16518r())).m16501J(abstractC2617c.mo16474a(m16516t())).m16478w(abstractC2617c.mo16474a(m16526j())).m16510A(abstractC2617c.mo16474a(m16524l())).m16488m();
    }
}
