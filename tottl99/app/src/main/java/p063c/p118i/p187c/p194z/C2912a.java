package p063c.p118i.p187c.p194z;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p063c.p118i.p187c.p190y.C2797a;
import p063c.p118i.p187c.p190y.C2798b;

/* renamed from: c.i.c.z.a */
/* loaded from: classes.dex */
public class C2912a<T> {

    /* renamed from: a */
    final Class<? super T> f12448a;

    /* renamed from: b */
    final Type f12449b;

    /* renamed from: c */
    final int f12450c;

    /* JADX INFO: Access modifiers changed from: protected */
    public C2912a() {
        Type m13935d = m13935d(getClass());
        this.f12449b = m13935d;
        this.f12448a = (Class<? super T>) C2798b.m13616k(m13935d);
        this.f12450c = m13935d.hashCode();
    }

    C2912a(Type type) {
        Type m13607b = C2798b.m13607b((Type) C2797a.m13605b(type));
        this.f12449b = m13607b;
        this.f12448a = (Class<? super T>) C2798b.m13616k(m13607b);
        this.f12450c = m13607b.hashCode();
    }

    /* renamed from: a */
    public static <T> C2912a<T> m13933a(Class<T> cls) {
        return new C2912a<>(cls);
    }

    /* renamed from: b */
    public static C2912a<?> m13934b(Type type) {
        return new C2912a<>(type);
    }

    /* renamed from: d */
    static Type m13935d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return C2798b.m13607b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    /* renamed from: c */
    public final Class<? super T> mo10110c() {
        return this.f12448a;
    }

    /* renamed from: e */
    public final Type mo10111e() {
        return this.f12449b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2912a) && C2798b.m13611f(this.f12449b, ((C2912a) obj).f12449b);
    }

    public final int hashCode() {
        return this.f12450c;
    }

    public final String toString() {
        return C2798b.m13626u(this.f12449b);
    }
}
