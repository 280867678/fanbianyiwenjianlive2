package com;

import android.util.Log;
import arm.ag;
import arm.y;

/* compiled from: ۖۢۖۖۖۖۢۢۢۢۖۢۖۖۖۖۖۖۖۖۖۢۖۖۢۢۢۢۢۖ */
/* renamed from: com.X */
/* loaded from: classes6.dex */
public final class C2036X<T> implements y<T> {

    /* renamed from: a */
    public final ag.b<T> f4019a;

    /* renamed from: b */
    public final ag.e<T> f4020b;

    /* renamed from: c */
    public final y<T> f4021c;

    public C2036X(y<T> yVar, ag.b<T> bVar, ag.e<T> eVar) {
        this.f4021c = yVar;
        this.f4019a = bVar;
        this.f4020b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: a */
    public T m68435a() {
        T t = (T) this.f4021c.m44028a();
        if (t == null) {
            t = (T) this.f4019a.m68436a();
            if (Log.isLoggable("FactoryPools", 2)) {
                StringBuilder a = C7565hQ.m44562a("Created new ");
                a.append(t.getClass());
                a.toString();
            }
        }
        if (t instanceof AbstractC2037Y) {
            ((C3956cW) t.mo45067a()).f11635a = false;
        }
        return t;
    }

    /* renamed from: a */
    public boolean m68434a(T t) {
        if (t instanceof AbstractC2037Y) {
            ((C3956cW) ((AbstractC2037Y) t).mo45067a()).f11635a = true;
        }
        this.f4020b.m68438a(t);
        return this.f4021c.m44027a(t);
    }
}
