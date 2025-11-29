package b.b.b.x;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<? super T> f2544a;

    /* renamed from: b  reason: collision with root package name */
    public final Type f2545b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2546c;

    public a() {
        Type genericSuperclass = a.class.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            Type a2 = b.b.b.w.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            this.f2545b = a2;
            this.f2544a = (Class<? super T>) b.b.b.w.a.e(a2);
            this.f2546c = a2.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.b.b.w.a.c(this.f2545b, ((a) obj).f2545b);
    }

    public final int hashCode() {
        return this.f2546c;
    }

    public final String toString() {
        return b.b.b.w.a.g(this.f2545b);
    }

    public a(Type type) {
        type.getClass();
        Type a2 = b.b.b.w.a.a(type);
        this.f2545b = a2;
        this.f2544a = (Class<? super T>) b.b.b.w.a.e(a2);
        this.f2546c = a2.hashCode();
    }
}
