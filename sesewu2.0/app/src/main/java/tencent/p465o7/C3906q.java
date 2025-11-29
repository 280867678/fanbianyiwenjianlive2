package tencent.p465o7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.q */
/* loaded from: classes.dex */
public final class C3906q implements AbstractC3891p {

    /* renamed from: a */
    public final String f16023a;

    /* renamed from: b */
    public final ArrayList f16024b;

    public C3906q(String str, List list) {
        this.f16023a = str;
        ArrayList arrayList = new ArrayList();
        this.f16024b = arrayList;
        arrayList.addAll(list);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3906q)) {
            return false;
        }
        C3906q qVar = (C3906q) obj;
        String str = this.f16023a;
        if (str == null ? qVar.f16023a == null : str.equals(qVar.f16023a)) {
            return this.f16024b.equals(qVar.f16024b);
        }
        return false;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        return this;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final int hashCode() {
        String str = this.f16023a;
        return this.f16024b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return null;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public final AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }
}
