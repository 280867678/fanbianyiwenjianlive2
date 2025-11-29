package tencent.p281i9;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import tencent.p279i7.C2384c;
import tencent.p465o7.BinderC3982v0;
import tencent.p465o7.C3669a2;
import tencent.p465o7.C3818k1;
import tencent.p465o7.C3833l1;
import tencent.p465o7.C3848m1;
import tencent.p465o7.C3879o2;
import tencent.p465o7.C3893p1;
import tencent.p465o7.C3908q1;
import tencent.p465o7.C3938s1;
import tencent.p465o7.C3953t1;
import tencent.p465o7.C3968u1;
import tencent.p465o7.C3983v1;
import tencent.p465o7.C3998w1;
import tencent.p465o7.C4013x1;
import tencent.p558r7.AbstractC4916m7;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
/* renamed from: tencent.i9.a */
/* loaded from: classes.dex */
public final class C2388a implements AbstractC4916m7 {

    /* renamed from: a */
    public final /* synthetic */ C3879o2 f10807a;

    public C2388a(C3879o2 o2Var) {
        this.f10807a = o2Var;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: a */
    public final void mo3579a(String str) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        o2Var.f15972c.execute(new C3893p1(o2Var, str));
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: b */
    public final String mo3578b() {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3953t1(o2Var, v0Var));
        return v0Var.m5655C(50L);
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: c */
    public final void mo3577c(String str, String str2, Bundle bundle) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        o2Var.f15972c.execute(new C3833l1(o2Var, str, str2, bundle));
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: d */
    public final long mo3576d() {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3968u1(o2Var, v0Var));
        Long l = (Long) BinderC3982v0.m5654D(v0Var.m5656B(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nanoTime = System.nanoTime();
        Objects.requireNonNull((C2384c) o2Var.f15971b);
        long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
        int i = o2Var.f15975f + 1;
        o2Var.f15975f = i;
        return nextLong + i;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: e */
    public final List mo3575e(String str, String str2) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3848m1(o2Var, str, str2, v0Var));
        List list = (List) BinderC3982v0.m5654D(v0Var.m5656B(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: f */
    public final Map mo3574f(String str, String str2, boolean z) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C4013x1(o2Var, str, str2, z, v0Var));
        Bundle B = v0Var.m5656B(5000L);
        if (B == null || B.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap(B.size());
        for (String str3 : B.keySet()) {
            Object obj = B.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: g */
    public final void mo3573g(String str) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        o2Var.f15972c.execute(new C3908q1(o2Var, str));
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: h */
    public final String mo3572h() {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3998w1(o2Var, v0Var));
        return v0Var.m5655C(500L);
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: i */
    public final int mo3571i(String str) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3669a2(o2Var, str, v0Var));
        Integer num = (Integer) BinderC3982v0.m5654D(v0Var.m5656B(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: j */
    public final String mo3570j() {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3983v1(o2Var, v0Var));
        return v0Var.m5655C(500L);
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: k */
    public final void mo3569k(Bundle bundle) {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        o2Var.f15972c.execute(new C3818k1(o2Var, bundle));
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: l */
    public final String mo3568l() {
        C3879o2 o2Var = this.f10807a;
        Objects.requireNonNull(o2Var);
        BinderC3982v0 v0Var = new BinderC3982v0();
        o2Var.f15972c.execute(new C3938s1(o2Var, v0Var));
        return v0Var.m5655C(500L);
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: m */
    public final void mo3567m(String str, String str2, Bundle bundle) {
        this.f10807a.m5820b(str, str2, bundle, true, true, null);
    }
}
