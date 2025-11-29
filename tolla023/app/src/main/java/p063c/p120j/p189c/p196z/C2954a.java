package p063c.p120j.p189c.p196z;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p063c.p120j.p189c.p192y.C2839a;
import p063c.p120j.p189c.p192y.C2840b;

/* renamed from: c.j.c.z.a */
/* loaded from: classes.dex */
public class C2954a<T> {

    /* renamed from: a */
    final Class<? super T> f12482a;

    /* renamed from: b */
    final Type f12483b;

    /* renamed from: c */
    final int f12484c;

    /* JADX INFO: Access modifiers changed from: protected */
    public C2954a() {
        Type m16777d = m16777d(getClass());
        this.f12483b = m16777d;
        this.f12482a = (Class<? super T>) C2840b.m16977k(m16777d);
        this.f12484c = m16777d.hashCode();
    }

    C2954a(Type type) {
        Type m16986b = C2840b.m16986b((Type) C2839a.m16988b(type));
        this.f12483b = m16986b;
        this.f12482a = (Class<? super T>) C2840b.m16977k(m16986b);
        this.f12484c = m16986b.hashCode();
    }

    /* renamed from: a */
    public static <T> C2954a<T> m16780a(Class<T> cls) {
        return new C2954a<>(cls);
    }

    /* renamed from: b */
    public static C2954a<?> m16779b(Type type) {
        return new C2954a<>(type);
    }

    /* renamed from: d */
    static Type m16777d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return C2840b.m16986b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    /* renamed from: c */
    public final Class<? super T> m16778c() {
        return this.f12482a;
    }

    /* renamed from: e */
    public final Type m16776e() {
        return this.f12483b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2954a) && C2840b.m16982f(this.f12483b, ((C2954a) obj).f12483b);
    }

    public final int hashCode() {
        return this.f12484c;
    }

    public final String toString() {
        return C2840b.m16967u(this.f12483b);
    }
}
