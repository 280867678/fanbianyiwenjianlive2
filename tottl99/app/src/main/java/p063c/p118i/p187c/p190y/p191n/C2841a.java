package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.C2798b;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.a */
/* loaded from: classes.dex */
public final class C2841a<E> extends AbstractC2789v<Object> {

    /* renamed from: a */
    public static final AbstractC2791w f12313a = new C2842a();

    /* renamed from: b */
    private final Class<E> f12314b;

    /* renamed from: c */
    private final AbstractC2789v<E> f12315c;

    /* renamed from: c.i.c.y.n.a$a */
    /* loaded from: classes.dex */
    static class C2842a implements AbstractC2791w {
        C2842a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2791w
        /* renamed from: a */
        public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
            Type mo10111e = c2912a.mo10111e();
            if ((mo10111e instanceof GenericArrayType) || ((mo10111e instanceof Class) && ((Class) mo10111e).isArray())) {
                Type m13612g = C2798b.m13612g(mo10111e);
                return new C2841a(c2765f, c2765f.mo9870k(C2912a.m13934b(m13612g)), C2798b.m13616k(m13612g));
            }
            return null;
        }
    }

    public C2841a(C2765f c2765f, AbstractC2789v<E> abstractC2789v, Class<E> cls) {
        this.f12315c = new C2868m(c2765f, abstractC2789v, cls);
        this.f12314b = cls;
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: d */
    public Object mo9816d(C2750a c2750a) {
        if (c2750a.mo9835V() == EnumC2752b.NULL) {
            c2750a.mo9833R();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c2750a.mo9837b();
        while (c2750a.mo9825H()) {
            arrayList.add(this.f12315c.mo9816d(c2750a));
        }
        c2750a.mo9822D();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f12314b, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: f */
    public void mo9817f(C2753c c2753c, Object obj) {
        if (obj == null) {
            c2753c.mo9850K();
            return;
        }
        c2753c.mo9862l();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f12315c.mo9817f(c2753c, Array.get(obj, i));
        }
        c2753c.mo9844D();
    }
}
