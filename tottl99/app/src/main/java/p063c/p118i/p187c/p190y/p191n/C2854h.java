package p063c.p118i.p187c.p190y.p191n;

import java.util.ArrayList;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.C2822h;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.h */
/* loaded from: classes.dex */
public final class C2854h extends AbstractC2789v<Object> {

    /* renamed from: a */
    public static final AbstractC2791w f12339a = new C2855a();

    /* renamed from: b */
    private final C2765f f12340b;

    /* renamed from: c.i.c.y.n.h$a */
    /* loaded from: classes.dex */
    static class C2855a implements AbstractC2791w {
        C2855a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2791w
        /* renamed from: a */
        public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
            if (c2912a.mo10110c() == Object.class) {
                return new C2854h(c2765f);
            }
            return null;
        }
    }

    /* renamed from: c.i.c.y.n.h$b */
    /* loaded from: classes.dex */
    static /* synthetic */ class C2856b {

        /* renamed from: a */
        static final /* synthetic */ int[] f12341a;

        static {
            int[] iArr = new int[EnumC2752b.values().length];
            f12341a = iArr;
            try {
                iArr[EnumC2752b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12341a[EnumC2752b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12341a[EnumC2752b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12341a[EnumC2752b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12341a[EnumC2752b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12341a[EnumC2752b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    C2854h(C2765f c2765f) {
        this.f12340b = c2765f;
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: d */
    public Object mo9816d(C2750a c2750a) {
        switch (C2856b.f12341a[c2750a.mo9835V().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c2750a.mo9837b();
                while (c2750a.mo9825H()) {
                    arrayList.add(mo9816d(c2750a));
                }
                c2750a.mo9822D();
                return arrayList;
            case 2:
                C2822h c2822h = new C2822h();
                c2750a.mo9839d();
                while (c2750a.mo9825H()) {
                    c2822h.put(c2750a.mo9832P(), mo9816d(c2750a));
                }
                c2750a.mo9823E();
                return c2822h;
            case 3:
                return c2750a.mo9834T();
            case 4:
                return Double.valueOf(c2750a.mo9829M());
            case 5:
                return Boolean.valueOf(c2750a.mo9828L());
            case 6:
                c2750a.mo9833R();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: f */
    public void mo9817f(C2753c c2753c, Object obj) {
        if (obj == null) {
            c2753c.mo9850K();
            return;
        }
        AbstractC2789v mo9871l = this.f12340b.mo9871l(obj.getClass());
        if (!(mo9871l instanceof C2854h)) {
            mo9871l.mo9817f(c2753c, obj);
            return;
        }
        c2753c.mo9843B();
        c2753c.mo9845E();
    }
}
