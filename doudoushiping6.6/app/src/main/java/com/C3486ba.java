package com;

import arm.eh;
import arm.gj;
import arm.og;

/* compiled from: ۖۢۖۖۖۢۖۢۢۖۢۖۢۖۢۖۖۖۖۖۖۖۢۖۖۢۖۖۢۢ */
/* renamed from: com.ba */
/* loaded from: classes6.dex */
public class C3486ba implements AbstractC2409ac {

    /* renamed from: a */
    public final /* synthetic */ Class f10389a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2405aY f10390b;

    public C3486ba(Class cls, AbstractC2405aY aYVar) {
        this.f10389a = cls;
        this.f10390b = aYVar;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T2> eh<T2> mo31479a(og ogVar, gj<T2> gjVar) {
        Class<?> cls = gjVar.f15153a;
        if (!this.f10389a.isAssignableFrom(cls)) {
            return null;
        }
        return new C2406aZ(this, cls);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Factory[typeHierarchy=");
        a.append(this.f10389a.getName());
        a.append(",adapter=");
        a.append(this.f10390b);
        a.append("]");
        return a.toString();
    }
}
