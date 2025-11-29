package com;

import arm.eh;
import arm.hj;
import arm.jj;

/* compiled from: ۖۖۖۢۖۢۖۢۢۖۖۢۖۖۖۖۖۖۖۖۖۖۢۢۖۖۢۢۢۖ */
/* renamed from: com.aZ */
/* loaded from: classes6.dex */
public class C2406aZ extends eh<T1> {

    /* renamed from: a */
    public final /* synthetic */ Class f4531a;

    /* renamed from: b */
    public final /* synthetic */ C3486ba f4532b;

    public C2406aZ(C3486ba baVar, Class cls) {
        this.f4532b = baVar;
        this.f4531a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, T1] */
    /* renamed from: a */
    public T1 m67777a(hj hjVar) {
        ?? a = this.f4532b.f10390b.m67779a(hjVar);
        if (a == 0 || this.f4531a.isInstance(a)) {
            return a;
        }
        StringBuilder a2 = C7565hQ.m44562a("Expected a ");
        a2.append(this.f4531a.getName());
        a2.append(" but was ");
        a2.append(a.getClass().getName());
        throw new C2403aW(a2.toString());
    }

    /* renamed from: a */
    public void m67776a(jj jjVar, T1 t1) {
        this.f4532b.f10390b.m67778a(jjVar, t1);
    }
}
