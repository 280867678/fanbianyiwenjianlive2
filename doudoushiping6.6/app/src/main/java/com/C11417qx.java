package com;

import java.util.concurrent.Executor;

/* compiled from: ۖۖۖۖۢۢۖۖۢۢۢۢۢۖۢۖۢۖۖۖۖۖۖۢۖۖۖۖۖۖ */
/* renamed from: com.qx */
/* loaded from: classes6.dex */
public final class C11417qx {

    /* renamed from: a */
    public final AbstractC2032T f39074a;

    /* renamed from: b */
    public final Executor f39075b;

    public C11417qx(AbstractC2032T t, Executor executor) {
        this.f39074a = t;
        this.f39075b = executor;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C11417qx) {
            return this.f39074a.equals(((C11417qx) obj).f39074a);
        }
        return false;
    }

    public int hashCode() {
        return this.f39074a.hashCode();
    }
}
