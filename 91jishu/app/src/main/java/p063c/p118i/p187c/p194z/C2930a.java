package p063c.p118i.p187c.p194z;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p063c.p118i.p187c.p190y.C2815a;
import p063c.p118i.p187c.p190y.C2816b;

/* renamed from: c.i.c.z.a */
/* loaded from: classes.dex */
public class C2930a<T> {

    /* renamed from: a */
    final Class<? super T> f12454a;

    /* renamed from: b */
    final Type f12455b;

    /* renamed from: c */
    final int f12456c;

    /* JADX INFO: Access modifiers changed from: protected */
    public C2930a() {
        Type m15770d = m15770d(getClass());
        this.f12455b = m15770d;
        this.f12454a = (Class<? super T>) C2816b.m15970k(m15770d);
        this.f12456c = m15770d.hashCode();
    }

    C2930a(Type type) {
        Type m15979b = C2816b.m15979b((Type) C2815a.m15981b(type));
        this.f12455b = m15979b;
        this.f12454a = (Class<? super T>) C2816b.m15970k(m15979b);
        this.f12456c = m15979b.hashCode();
    }

    /* renamed from: a */
    public static <T> C2930a<T> m15773a(Class<T> cls) {
        return new C2930a<>(cls);
    }

    /* renamed from: b */
    public static C2930a<?> m15772b(Type type) {
        return new C2930a<>(type);
    }

    /* renamed from: d */
    static Type m15770d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return C2816b.m15979b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    /* renamed from: c */
    public final Class<? super T> m15771c() {
        return this.f12454a;
    }

    /* renamed from: e */
    public final Type m15769e() {
        return this.f12455b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2930a) && C2816b.m15975f(this.f12455b, ((C2930a) obj).f12455b);
    }

    public final int hashCode() {
        return this.f12456c;
    }

    public final String toString() {
        return C2816b.m15960u(this.f12455b);
    }
}
