package com;

import arm.eh;
import arm.gj;
import arm.og;
import org.slf4j.Marker;

/* compiled from: ۖۢۖۖۢۢۢۢۖۢۖۖۢۢۢۖۢۢۖۢۢۢۖۢۢۖۢۖۢۢ */
/* renamed from: com.tJ */
/* loaded from: classes6.dex */
public class C12067tJ implements AbstractC2409ac {

    /* renamed from: a */
    public final /* synthetic */ Class f40980a;

    /* renamed from: b */
    public final /* synthetic */ Class f40981b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC2405aY f40982c;

    public C12067tJ(Class cls, Class cls2, AbstractC2405aY aYVar) {
        this.f40980a = cls;
        this.f40981b = cls2;
        this.f40982c = aYVar;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Class<? super T> cls = gjVar.f15153a;
        if (cls == this.f40980a || cls == this.f40981b) {
            return this.f40982c;
        }
        return null;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Factory[type=");
        a.append(this.f40981b.getName());
        a.append(Marker.ANY_NON_NULL_MARKER);
        a.append(this.f40980a.getName());
        a.append(",adapter=");
        a.append(this.f40982c);
        a.append("]");
        return a.toString();
    }
}
