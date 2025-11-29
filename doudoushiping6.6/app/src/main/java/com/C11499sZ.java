package com;

import arm.eh;
import arm.gj;
import arm.og;

/* compiled from: ۖۢۢۖۢۢۖۖۢۢۢۖۖۢۖۢۢۖۢۖۢۖۖۖۢۢۖۢۢۢ */
/* renamed from: com.sZ */
/* loaded from: classes6.dex */
public class C11499sZ implements AbstractC2409ac {

    /* renamed from: a */
    public final /* synthetic */ Class f39342a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2405aY f39343b;

    public C11499sZ(Class cls, AbstractC2405aY aYVar) {
        this.f39342a = cls;
        this.f39343b = aYVar;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        if (gjVar.f15153a == this.f39342a) {
            return this.f39343b;
        }
        return null;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Factory[type=");
        a.append(this.f39342a.getName());
        a.append(",adapter=");
        a.append(this.f39343b);
        a.append("]");
        return a.toString();
    }
}
