package tencent.p465o7;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.j4 */
/* loaded from: classes.dex */
public final class C3806j4 {

    /* renamed from: a */
    public final C3806j4 f15732a;

    /* renamed from: b */
    public final C4011x f15733b;

    /* renamed from: c */
    public final Map f15734c = new HashMap();

    /* renamed from: d */
    public final Map f15735d = new HashMap();

    public C3806j4(C3806j4 j4Var, C4011x xVar) {
        this.f15732a = j4Var;
        this.f15733b = xVar;
    }

    /* renamed from: a */
    public final C3806j4 m6108a() {
        return new C3806j4(this, this.f15733b);
    }

    /* renamed from: b */
    public final AbstractC3891p m6107b(AbstractC3891p pVar) {
        return this.f15733b.m5586a(this, pVar);
    }

    /* renamed from: c */
    public final AbstractC3891p m6106c(C3741f fVar) {
        AbstractC3891p pVar = AbstractC3891p.f15993G;
        Iterator s = fVar.m6244s();
        while (s.hasNext()) {
            pVar = this.f15733b.m5586a(this, fVar.m6246q(((Integer) s.next()).intValue()));
            if (pVar instanceof C3771h) {
                break;
            }
        }
        return pVar;
    }

    /* renamed from: d */
    public final AbstractC3891p m6105d(String str) {
        if (this.f15734c.containsKey(str)) {
            return (AbstractC3891p) this.f15734c.get(str);
        }
        C3806j4 j4Var = this.f15732a;
        if (j4Var != null) {
            return j4Var.m6105d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    /* renamed from: e */
    public final void m6104e(String str, AbstractC3891p pVar) {
        if (!this.f15735d.containsKey(str)) {
            if (pVar == null) {
                this.f15734c.remove(str);
            } else {
                this.f15734c.put(str, pVar);
            }
        }
    }

    /* renamed from: f */
    public final void m6103f(String str, AbstractC3891p pVar) {
        C3806j4 j4Var;
        if (!this.f15734c.containsKey(str) && (j4Var = this.f15732a) != null && j4Var.m6102g(str)) {
            this.f15732a.m6103f(str, pVar);
        } else if (!this.f15735d.containsKey(str)) {
            if (pVar == null) {
                this.f15734c.remove(str);
            } else {
                this.f15734c.put(str, pVar);
            }
        }
    }

    /* renamed from: g */
    public final boolean m6102g(String str) {
        if (this.f15734c.containsKey(str)) {
            return true;
        }
        C3806j4 j4Var = this.f15732a;
        if (j4Var != null) {
            return j4Var.m6102g(str);
        }
        return false;
    }
}
