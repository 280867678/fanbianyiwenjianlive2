package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.C2816b;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.a */
/* loaded from: classes.dex */
public final class C2859a<E> extends AbstractC2807v<Object> {

    /* renamed from: a */
    public static final AbstractC2809w f12319a = new C2860a();

    /* renamed from: b */
    private final Class<E> f12320b;

    /* renamed from: c */
    private final AbstractC2807v<E> f12321c;

    /* renamed from: c.i.c.y.n.a$a */
    /* loaded from: classes.dex */
    static class C2860a implements AbstractC2809w {
        C2860a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2809w
        /* renamed from: a */
        public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
            Type m15769e = c2930a.m15769e();
            if ((m15769e instanceof GenericArrayType) || ((m15769e instanceof Class) && ((Class) m15769e).isArray())) {
                Type m15974g = C2816b.m15974g(m15769e);
                return new C2859a(c2783f, c2783f.m16041k(C2930a.m15772b(m15974g)), C2816b.m15970k(m15974g));
            }
            return null;
        }
    }

    public C2859a(C2783f c2783f, AbstractC2807v<E> abstractC2807v, Class<E> cls) {
        this.f12321c = new C2886m(c2783f, abstractC2807v, cls);
        this.f12320b = cls;
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: d */
    public Object mo15787d(C2768a c2768a) {
        if (c2768a.mo15890V() == EnumC2770b.NULL) {
            c2768a.mo15892R();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c2768a.mo15889b();
        while (c2768a.mo15899H()) {
            arrayList.add(this.f12321c.mo15787d(c2768a));
        }
        c2768a.mo15902D();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f12320b, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: f */
    public void mo15786f(C2771c c2771c, Object obj) {
        if (obj == null) {
            c2771c.mo15877K();
            return;
        }
        c2771c.mo15868l();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f12321c.mo15786f(c2771c, Array.get(obj, i));
        }
        c2771c.mo15880D();
    }
}
