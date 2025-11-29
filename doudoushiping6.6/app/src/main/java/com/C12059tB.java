package com;

import arm.xa;
import arm.y;
import arm.ya;
import java.util.Collections;
import java.util.List;

/* compiled from: ۖۖۖۖۢۢۖۖۢۖۖۖۖۖۢۢۢۢۢۖۖۖۢۖۢۖۢۖۖۖ */
/* renamed from: com.tB */
/* loaded from: classes6.dex */
public class C12059tB {

    /* renamed from: a */
    public final C2387aG f40972a;

    /* renamed from: b */
    public final C12058tA f40973b = new C12058tA();

    public C12059tB(y<List<Throwable>> yVar) {
        C2387aG aGVar = new C2387aG(yVar);
        this.f40972a = aGVar;
    }

    /* renamed from: a */
    public synchronized List<Class<?>> m31500a(Class<?> cls) {
        return this.f40972a.m67806b(cls);
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m31499a(Class<Model> cls, Class<Data> cls2, ya<? extends Model, ? extends Data> yaVar) {
        this.f40972a.m67807a(cls, cls2, yaVar);
        this.f40973b.f40971a.clear();
    }

    /* renamed from: b */
    public final synchronized <A> List<xa<A, ?>> m31498b(Class<A> cls) {
        List<xa<A, ?>> list;
        C15956tz tzVar = this.f40973b.f40971a.get(cls);
        list = tzVar == null ? null : (List<xa<A, ?>>) tzVar.f49489a;
        if (list == null) {
            list = Collections.unmodifiableList(this.f40972a.m67809a(cls));
            if (this.f40973b.f40971a.put(cls, new C15956tz(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }
        return list;
    }
}
