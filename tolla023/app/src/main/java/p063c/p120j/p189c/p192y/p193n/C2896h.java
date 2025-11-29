package p063c.p120j.p189c.p192y.p193n;

import java.util.ArrayList;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.C2864h;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.h */
/* loaded from: classes.dex */
public final class C2896h extends AbstractC2831v<Object> {

    /* renamed from: a */
    public static final AbstractC2833w f12373a = new C2897a();

    /* renamed from: b */
    private final C2807f f12374b;

    /* renamed from: c.j.c.y.n.h$a */
    /* loaded from: classes.dex */
    static class C2897a implements AbstractC2833w {
        C2897a() {
        }

        @Override // p063c.p120j.p189c.AbstractC2833w
        /* renamed from: a */
        public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
            if (c2954a.m16778c() == Object.class) {
                return new C2896h(c2807f);
            }
            return null;
        }
    }

    /* renamed from: c.j.c.y.n.h$b */
    /* loaded from: classes.dex */
    static /* synthetic */ class C2898b {

        /* renamed from: a */
        static final /* synthetic */ int[] f12375a;

        static {
            int[] iArr = new int[EnumC2794b.values().length];
            f12375a = iArr;
            try {
                iArr[EnumC2794b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12375a[EnumC2794b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12375a[EnumC2794b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12375a[EnumC2794b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12375a[EnumC2794b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12375a[EnumC2794b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    C2896h(C2807f c2807f) {
        this.f12374b = c2807f;
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: d */
    public Object mo16794d(C2792a c2792a) {
        switch (C2898b.f12375a[c2792a.mo16897X().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c2792a.mo16896b();
                while (c2792a.mo16906J()) {
                    arrayList.add(mo16794d(c2792a));
                }
                c2792a.mo16909F();
                return arrayList;
            case 2:
                C2864h c2864h = new C2864h();
                c2792a.mo16895d();
                while (c2792a.mo16906J()) {
                    c2864h.put(c2792a.mo16900R(), mo16794d(c2792a));
                }
                c2792a.mo16908G();
                return c2864h;
            case 3:
                return c2792a.mo16898V();
            case 4:
                return Double.valueOf(c2792a.mo16903O());
            case 5:
                return Boolean.valueOf(c2792a.mo16904N());
            case 6:
                c2792a.mo16899T();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: f */
    public void mo16793f(C2795c c2795c, Object obj) {
        if (obj == null) {
            c2795c.mo16884M();
            return;
        }
        AbstractC2831v m17047l = this.f12374b.m17047l(obj.getClass());
        if (!(m17047l instanceof C2896h)) {
            m17047l.mo16793f(c2795c, obj);
            return;
        }
        c2795c.mo16888D();
        c2795c.mo16886G();
    }
}
