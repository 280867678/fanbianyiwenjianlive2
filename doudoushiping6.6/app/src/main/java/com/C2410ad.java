package com;

import arm.eh;
import arm.gj;
import arm.og;
import org.slf4j.Marker;

/* compiled from: ۢۢۖۢۢۖۢۖۢۖۢۢۖۢۖۖۖۢۢۖۖۢۢۢۖۢۖۢۖۖ */
/* renamed from: com.ad */
/* loaded from: classes6.dex */
public class C2410ad implements AbstractC2409ac {

    /* renamed from: a */
    public final /* synthetic */ Class f4534a;

    /* renamed from: b */
    public final /* synthetic */ Class f4535b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC2405aY f4536c;

    public C2410ad(Class cls, Class cls2, AbstractC2405aY aYVar) {
        this.f4534a = cls;
        this.f4535b = cls2;
        this.f4536c = aYVar;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Class<? super T> cls = gjVar.f15153a;
        if (cls == this.f4534a || cls == this.f4535b) {
            return this.f4536c;
        }
        return null;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Factory[type=");
        a.append(this.f4534a.getName());
        a.append(Marker.ANY_NON_NULL_MARKER);
        a.append(this.f4535b.getName());
        a.append(",adapter=");
        a.append(this.f4536c);
        a.append("]");
        return a.toString();
    }
}
