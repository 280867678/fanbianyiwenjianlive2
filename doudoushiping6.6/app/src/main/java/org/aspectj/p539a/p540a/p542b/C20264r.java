package org.aspectj.p539a.p540a.p542b;

import org.aspectj.lang.reflect.AbstractC20330aa;
import org.aspectj.lang.reflect.AbstractC20331ab;
import org.aspectj.lang.reflect.PerClauseKind;

/* renamed from: org.aspectj.a.a.b.r */
/* loaded from: classes.dex */
public class C20264r extends C20256l implements AbstractC20331ab {

    /* renamed from: a */
    private AbstractC20330aa f62563a;

    public C20264r(PerClauseKind perClauseKind, String str) {
        super(perClauseKind);
        this.f62563a = new C20265s(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20331ab
    /* renamed from: b */
    public AbstractC20330aa mo7016b() {
        return this.f62563a;
    }

    @Override // org.aspectj.p539a.p540a.p542b.C20256l
    public String toString() {
        return "pertypewithin(" + this.f62563a.mo7017a() + ")";
    }
}
