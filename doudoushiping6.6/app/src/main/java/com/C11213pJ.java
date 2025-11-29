package com;

import arm.o7;
import arm.ue;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۖۢۖۢۢۖۢۖۖۖۖۖۢۖۖۖۖۢۖۖۢۖۖۢۖۖۢۢۢۖ */
/* renamed from: com.pJ */
/* loaded from: classes6.dex */
public class C11213pJ {

    /* renamed from: a */
    public final List<ue.a<?>> f38358a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z> o7<Z> m34224a(Class<Z> cls) {
        int size = this.f38358a.size();
        for (int i = 0; i < size; i++) {
            C11212pI pIVar = this.f38358a.get(i);
            if (pIVar.f38356a.isAssignableFrom(cls)) {
                return (o7<Z>) pIVar.f38357b;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized <Z> void m34223a(Class<Z> cls, o7<Z> o7Var) {
        this.f38358a.add(new C11212pI(cls, o7Var));
    }
}
