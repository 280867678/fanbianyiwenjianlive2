package p063c.p120j.p189c.p192y.p193n;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.C2840b;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.a */
/* loaded from: classes.dex */
public final class C2883a<E> extends AbstractC2831v<Object> {

    /* renamed from: a */
    public static final AbstractC2833w f12347a = new C2884a();

    /* renamed from: b */
    private final Class<E> f12348b;

    /* renamed from: c */
    private final AbstractC2831v<E> f12349c;

    /* renamed from: c.j.c.y.n.a$a */
    /* loaded from: classes.dex */
    static class C2884a implements AbstractC2833w {
        C2884a() {
        }

        @Override // p063c.p120j.p189c.AbstractC2833w
        /* renamed from: a */
        public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
            Type m16776e = c2954a.m16776e();
            if ((m16776e instanceof GenericArrayType) || ((m16776e instanceof Class) && ((Class) m16776e).isArray())) {
                Type m16981g = C2840b.m16981g(m16776e);
                return new C2883a(c2807f, c2807f.m17048k(C2954a.m16779b(m16981g)), C2840b.m16977k(m16981g));
            }
            return null;
        }
    }

    public C2883a(C2807f c2807f, AbstractC2831v<E> abstractC2831v, Class<E> cls) {
        this.f12349c = new C2910m(c2807f, abstractC2831v, cls);
        this.f12348b = cls;
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: d */
    public Object mo16794d(C2792a c2792a) {
        if (c2792a.mo16897X() == EnumC2794b.NULL) {
            c2792a.mo16899T();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c2792a.mo16896b();
        while (c2792a.mo16906J()) {
            arrayList.add(this.f12349c.mo16794d(c2792a));
        }
        c2792a.mo16909F();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f12348b, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: f */
    public void mo16793f(C2795c c2795c, Object obj) {
        if (obj == null) {
            c2795c.mo16884M();
            return;
        }
        c2795c.mo16875n();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f12349c.mo16793f(c2795c, Array.get(obj, i));
        }
        c2795c.mo16887F();
    }
}
