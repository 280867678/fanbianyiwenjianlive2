package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p187c.AbstractC2782e;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2803t;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p189x.AbstractC2811b;
import p063c.p118i.p187c.p189x.AbstractC2812c;
import p063c.p118i.p187c.p190y.AbstractC2848i;
import p063c.p118i.p187c.p190y.C2816b;
import p063c.p118i.p187c.p190y.C2820c;
import p063c.p118i.p187c.p190y.C2835d;
import p063c.p118i.p187c.p190y.C2850k;
import p063c.p118i.p187c.p190y.p193o.AbstractC2928b;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.i */
/* loaded from: classes.dex */
public final class C2875i implements AbstractC2809w {

    /* renamed from: a */
    private final C2820c f12348a;

    /* renamed from: b */
    private final AbstractC2782e f12349b;

    /* renamed from: c */
    private final C2835d f12350c;

    /* renamed from: d */
    private final C2865d f12351d;

    /* renamed from: e */
    private final AbstractC2928b f12352e = AbstractC2928b.m15778a();

    /* renamed from: c.i.c.y.n.i$a */
    /* loaded from: classes.dex */
    public class C2876a extends AbstractC2878c {

        /* renamed from: d */
        final /* synthetic */ Field f12353d;

        /* renamed from: e */
        final /* synthetic */ boolean f12354e;

        /* renamed from: f */
        final /* synthetic */ AbstractC2807v f12355f;

        /* renamed from: g */
        final /* synthetic */ C2783f f12356g;

        /* renamed from: h */
        final /* synthetic */ C2930a f12357h;

        /* renamed from: i */
        final /* synthetic */ boolean f12358i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2876a(String str, boolean z, boolean z2, Field field, boolean z3, AbstractC2807v abstractC2807v, C2783f c2783f, C2930a c2930a, boolean z4) {
            super(str, z, z2);
            C2875i.this = r1;
            this.f12353d = field;
            this.f12354e = z3;
            this.f12355f = abstractC2807v;
            this.f12356g = c2783f;
            this.f12357h = c2930a;
            this.f12358i = z4;
        }

        @Override // p063c.p118i.p187c.p190y.p191n.C2875i.AbstractC2878c
        /* renamed from: a */
        void mo15858a(C2768a c2768a, Object obj) {
            Object mo15787d = this.f12355f.mo15787d(c2768a);
            if (mo15787d != null || !this.f12358i) {
                this.f12353d.set(obj, mo15787d);
            }
        }

        @Override // p063c.p118i.p187c.p190y.p191n.C2875i.AbstractC2878c
        /* renamed from: b */
        void mo15857b(C2771c c2771c, Object obj) {
            (this.f12354e ? this.f12355f : new C2886m(this.f12356g, this.f12355f, this.f12357h.m15769e())).mo15786f(c2771c, this.f12353d.get(obj));
        }

        @Override // p063c.p118i.p187c.p190y.p191n.C2875i.AbstractC2878c
        /* renamed from: c */
        public boolean mo15856c(Object obj) {
            return this.f12363b && this.f12353d.get(obj) != obj;
        }
    }

    /* renamed from: c.i.c.y.n.i$b */
    /* loaded from: classes.dex */
    public static final class C2877b<T> extends AbstractC2807v<T> {

        /* renamed from: a */
        private final AbstractC2848i<T> f12360a;

        /* renamed from: b */
        private final Map<String, AbstractC2878c> f12361b;

        C2877b(AbstractC2848i<T> abstractC2848i, Map<String, AbstractC2878c> map) {
            this.f12360a = abstractC2848i;
            this.f12361b = map;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: d */
        public T mo15787d(C2768a c2768a) {
            if (c2768a.mo15890V() == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            T mo15921a = this.f12360a.mo15921a();
            try {
                c2768a.mo15888d();
                while (c2768a.mo15899H()) {
                    AbstractC2878c abstractC2878c = this.f12361b.get(c2768a.mo15893P());
                    if (abstractC2878c != null && abstractC2878c.f12364c) {
                        abstractC2878c.mo15858a(c2768a, mo15921a);
                    }
                    c2768a.mo15887f0();
                }
                c2768a.mo15901E();
                return mo15921a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new C2803t(e2);
            }
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: f */
        public void mo15786f(C2771c c2771c, T t) {
            if (t == null) {
                c2771c.mo15877K();
                return;
            }
            c2771c.mo15881B();
            try {
                for (AbstractC2878c abstractC2878c : this.f12361b.values()) {
                    if (abstractC2878c.mo15856c(t)) {
                        c2771c.mo15878I(abstractC2878c.f12362a);
                        abstractC2878c.mo15857b(c2771c, t);
                    }
                }
                c2771c.mo15879E();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* renamed from: c.i.c.y.n.i$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2878c {

        /* renamed from: a */
        final String f12362a;

        /* renamed from: b */
        final boolean f12363b;

        /* renamed from: c */
        final boolean f12364c;

        protected AbstractC2878c(String str, boolean z, boolean z2) {
            this.f12362a = str;
            this.f12363b = z;
            this.f12364c = z2;
        }

        /* renamed from: a */
        abstract void mo15858a(C2768a c2768a, Object obj);

        /* renamed from: b */
        abstract void mo15857b(C2771c c2771c, Object obj);

        /* renamed from: c */
        abstract boolean mo15856c(Object obj);
    }

    public C2875i(C2820c c2820c, AbstractC2782e abstractC2782e, C2835d c2835d, C2865d c2865d) {
        this.f12348a = c2820c;
        this.f12349b = abstractC2782e;
        this.f12350c = c2835d;
        this.f12351d = c2865d;
    }

    /* renamed from: b */
    private AbstractC2878c m15863b(C2783f c2783f, Field field, String str, C2930a<?> c2930a, boolean z, boolean z2) {
        boolean m15916b = C2850k.m15916b(c2930a.m15771c());
        AbstractC2811b abstractC2811b = (AbstractC2811b) field.getAnnotation(AbstractC2811b.class);
        AbstractC2807v<?> m15903b = abstractC2811b != null ? this.f12351d.m15903b(this.f12348a, c2783f, c2930a, abstractC2811b) : null;
        boolean z3 = m15903b != null;
        if (m15903b == null) {
            m15903b = c2783f.m16041k(c2930a);
        }
        return new C2876a(str, z, z2, field, z3, m15903b, c2783f, c2930a, m15916b);
    }

    /* renamed from: d */
    static boolean m15861d(Field field, boolean z, C2835d c2835d) {
        return !c2835d.m15954c(field.getType(), z) && !c2835d.m15951f(field, z);
    }

    /* renamed from: e */
    private Map<String, AbstractC2878c> m15860e(C2783f c2783f, C2930a<?> c2930a, Class<?> cls) {
        AbstractC2878c abstractC2878c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type m15769e = c2930a.m15769e();
        C2930a<?> c2930a2 = c2930a;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean m15862c = m15862c(field, true);
                boolean m15862c2 = m15862c(field, z);
                if (m15862c || m15862c2) {
                    this.f12352e.mo15777b(field);
                    Type m15965p = C2816b.m15965p(c2930a2.m15769e(), cls2, field.getGenericType());
                    List<String> m15859f = m15859f(field);
                    int size = m15859f.size();
                    AbstractC2878c abstractC2878c2 = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = m15859f.get(i2);
                        boolean z2 = i2 != 0 ? false : m15862c;
                        int i3 = i2;
                        AbstractC2878c abstractC2878c3 = abstractC2878c2;
                        int i4 = size;
                        List<String> list = m15859f;
                        Field field2 = field;
                        abstractC2878c2 = abstractC2878c3 == null ? (AbstractC2878c) linkedHashMap.put(str, m15863b(c2783f, field, str, C2930a.m15772b(m15965p), z2, m15862c2)) : abstractC2878c3;
                        i2 = i3 + 1;
                        m15862c = z2;
                        m15859f = list;
                        size = i4;
                        field = field2;
                    }
                    if (abstractC2878c2 != null) {
                        throw new IllegalArgumentException(m15769e + " declares multiple JSON fields named " + abstractC2878c.f12362a);
                    }
                }
                i++;
                z = false;
            }
            c2930a2 = C2930a.m15772b(C2816b.m15965p(c2930a2.m15769e(), cls2, cls2.getGenericSuperclass()));
            cls2 = c2930a2.m15771c();
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    private List<String> m15859f(Field field) {
        AbstractC2812c abstractC2812c = (AbstractC2812c) field.getAnnotation(AbstractC2812c.class);
        if (abstractC2812c == null) {
            return Collections.singletonList(this.f12349b.translateName(field));
        }
        String value = abstractC2812c.value();
        String[] alternate = abstractC2812c.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String str : alternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // p063c.p118i.p187c.AbstractC2809w
    /* renamed from: a */
    public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
        Class<? super T> m15771c = c2930a.m15771c();
        if (!Object.class.isAssignableFrom(m15771c)) {
            return null;
        }
        return new C2877b(this.f12348a.m15959a(c2930a), m15860e(c2783f, c2930a, m15771c));
    }

    /* renamed from: c */
    public boolean m15862c(Field field, boolean z) {
        return m15861d(field, z, this.f12350c);
    }
}
