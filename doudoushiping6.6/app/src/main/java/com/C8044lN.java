package com;

import arm.h7;
import arm.pe;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۖۖۢۢۢۢۢۖۖۢۖۖۖۢۢۖۖۢۖۢۖۢۢۢۢۖۖۢۖۖ */
/* renamed from: com.lN */
/* loaded from: classes6.dex */
public class C8044lN {

    /* renamed from: a */
    public final List<pe.a<?>> f26182a = new ArrayList();

    /* renamed from: a */
    public synchronized <T> h7<T> m43551a(Class<T> cls) {
        for (C8043lM lMVar : this.f26182a) {
            if (lMVar.f26180a.isAssignableFrom(cls)) {
                return lMVar.f26181b;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized <T> void m43550a(Class<T> cls, h7<T> h7Var) {
        this.f26182a.add(new C8043lM(cls, h7Var));
    }
}
