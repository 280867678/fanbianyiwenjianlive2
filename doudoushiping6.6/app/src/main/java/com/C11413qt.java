package com;

import arm.u7;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۖۢۢۖۖۢۖۖۖۢۖۖۢۖۖۖۖۢۢۖۖۢۖۖۖۖۖۢۢۖ */
/* renamed from: com.qt */
/* loaded from: classes6.dex */
public class C11413qt {

    /* renamed from: b */
    public static final u7.a<?> f39068b = new C11411qr();

    /* renamed from: a */
    public final Map<Class<?>, u7.a<?>> f39069a = new HashMap();

    /* renamed from: a */
    public synchronized <T> u7<T> m33658a(T t) {
        AbstractC16587v vVar;
        C11458rl.m33503a(t, "Argument must not be null");
        vVar = this.f39069a.get(t.getClass());
        if (vVar == null) {
            Iterator<u7.a<?>> it2 = this.f39069a.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbstractC16587v next = it2.next();
                if (next.m22312a().isAssignableFrom(t.getClass())) {
                    vVar = next;
                    break;
                }
            }
        }
        if (vVar == null) {
            vVar = f39068b;
        }
        return vVar.m22311a(t);
    }

    /* renamed from: a */
    public synchronized void m33659a(u7.a<?> aVar) {
        this.f39069a.put(aVar.m22312a(), aVar);
    }
}
