package tencent.p465o7;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.m */
/* loaded from: classes.dex */
public class C3846m implements AbstractC3891p, AbstractC3831l {

    /* renamed from: a */
    public final Map f15874a = new HashMap();

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3846m)) {
            return false;
        }
        return this.f15874a.equals(((C3846m) obj).f15874a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        C3846m mVar = new C3846m();
        for (Map.Entry entry : this.f15874a.entrySet()) {
            if (entry.getValue() instanceof AbstractC3831l) {
                mVar.f15874a.put((String) entry.getKey(), (AbstractC3891p) entry.getValue());
            } else {
                mVar.f15874a.put((String) entry.getKey(), ((AbstractC3891p) entry.getValue()).mo5678f());
            }
        }
        return mVar;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        return Boolean.TRUE;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        return "[object Object]";
    }

    public final int hashCode() {
        return this.f15874a.hashCode();
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return new C3816k(this.f15874a.keySet().iterator());
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: j */
    public final boolean mo5985j(String str) {
        return this.f15874a.containsKey(str);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        if ("toString".equals(str)) {
            return new C3951t(toString());
        }
        return C5817h0.m2421t0(this, new C3951t(str), j4Var, list);
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: m */
    public final AbstractC3891p mo5984m(String str) {
        return this.f15874a.containsKey(str) ? (AbstractC3891p) this.f15874a.get(str) : AbstractC3891p.f15993G;
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: o */
    public final void mo5983o(String str, AbstractC3891p pVar) {
        if (pVar == null) {
            this.f15874a.remove(str);
        } else {
            this.f15874a.put(str, pVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.f15874a.isEmpty()) {
            for (String str : this.f15874a.keySet()) {
                sb.append(String.format("%s: %s,", str, this.f15874a.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
