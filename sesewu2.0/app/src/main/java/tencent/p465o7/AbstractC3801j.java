package tencent.p465o7;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.j */
/* loaded from: classes.dex */
public abstract class AbstractC3801j implements AbstractC3891p, AbstractC3831l {

    /* renamed from: a */
    public final String f15729a;

    /* renamed from: b */
    public final Map f15730b = new HashMap();

    public AbstractC3801j(String str) {
        this.f15729a = str;
    }

    /* renamed from: a */
    public abstract AbstractC3891p mo5609a(C3806j4 j4Var, List list);

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC3801j)) {
            return false;
        }
        AbstractC3801j jVar = (AbstractC3801j) obj;
        String str = this.f15729a;
        if (str != null) {
            return str.equals(jVar.f15729a);
        }
        return false;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public AbstractC3891p mo5678f() {
        return this;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        return Boolean.TRUE;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        return this.f15729a;
    }

    public final int hashCode() {
        String str = this.f15729a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return new C3816k(this.f15730b.keySet().iterator());
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: j */
    public final boolean mo5985j(String str) {
        return this.f15730b.containsKey(str);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public final AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        if ("toString".equals(str)) {
            return new C3951t(this.f15729a);
        }
        return C5817h0.m2421t0(this, new C3951t(str), j4Var, list);
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: m */
    public final AbstractC3891p mo5984m(String str) {
        return this.f15730b.containsKey(str) ? (AbstractC3891p) this.f15730b.get(str) : AbstractC3891p.f15993G;
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: o */
    public final void mo5983o(String str, AbstractC3891p pVar) {
        if (pVar == null) {
            this.f15730b.remove(str);
        } else {
            this.f15730b.put(str, pVar);
        }
    }
}
