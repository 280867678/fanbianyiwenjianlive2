package p063c.p118i.p187c.p190y.p191n;

import java.util.ArrayList;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.C2840h;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.h */
/* loaded from: classes.dex */
public final class C2872h extends AbstractC2807v<Object> {

    /* renamed from: a */
    public static final AbstractC2809w f12345a = new C2873a();

    /* renamed from: b */
    private final C2783f f12346b;

    /* renamed from: c.i.c.y.n.h$a */
    /* loaded from: classes.dex */
    static class C2873a implements AbstractC2809w {
        C2873a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2809w
        /* renamed from: a */
        public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
            if (c2930a.m15771c() == Object.class) {
                return new C2872h(c2783f);
            }
            return null;
        }
    }

    /* renamed from: c.i.c.y.n.h$b */
    /* loaded from: classes.dex */
    static /* synthetic */ class C2874b {

        /* renamed from: a */
        static final /* synthetic */ int[] f12347a;

        static {
            int[] iArr = new int[EnumC2770b.values().length];
            f12347a = iArr;
            try {
                iArr[EnumC2770b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12347a[EnumC2770b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12347a[EnumC2770b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12347a[EnumC2770b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12347a[EnumC2770b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12347a[EnumC2770b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    C2872h(C2783f c2783f) {
        this.f12346b = c2783f;
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: d */
    public Object mo15787d(C2768a c2768a) {
        switch (C2874b.f12347a[c2768a.mo15890V().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c2768a.mo15889b();
                while (c2768a.mo15899H()) {
                    arrayList.add(mo15787d(c2768a));
                }
                c2768a.mo15902D();
                return arrayList;
            case 2:
                C2840h c2840h = new C2840h();
                c2768a.mo15888d();
                while (c2768a.mo15899H()) {
                    c2840h.put(c2768a.mo15893P(), mo15787d(c2768a));
                }
                c2768a.mo15901E();
                return c2840h;
            case 3:
                return c2768a.mo15891T();
            case 4:
                return Double.valueOf(c2768a.mo15896M());
            case 5:
                return Boolean.valueOf(c2768a.mo15897L());
            case 6:
                c2768a.mo15892R();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: f */
    public void mo15786f(C2771c c2771c, Object obj) {
        if (obj == null) {
            c2771c.mo15877K();
            return;
        }
        AbstractC2807v m16040l = this.f12346b.m16040l(obj.getClass());
        if (!(m16040l instanceof C2872h)) {
            m16040l.mo15786f(c2771c, obj);
            return;
        }
        c2771c.mo15881B();
        c2771c.mo15879E();
    }
}
