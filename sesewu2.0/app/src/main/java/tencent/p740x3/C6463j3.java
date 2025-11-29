package tencent.p740x3;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import tencent.p740x3.AbstractC6434h3;

/* renamed from: tencent.x3.j3 */
/* loaded from: classes.dex */
public final class C6463j3 implements AbstractC6434h3 {

    /* renamed from: m */
    public static final Set<String> f24344m = new HashSet();

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final AbstractC6434h3.C6435a mo1575a(AbstractC6642w6 w6Var) {
        if (!w6Var.mo1464a().equals(EnumC6626v6.SESSION_PROPERTIES_PARAMS)) {
            return AbstractC6434h3.f24268a;
        }
        Objects.requireNonNull((C6477k4) w6Var.mo1489f());
        Set<String> set = f24344m;
        if (set.size() < 10 || set.contains(null)) {
            set.add(null);
            return AbstractC6434h3.f24268a;
        }
        C6483l1.m1574a(5, "SessionPropertiesParamsDropRule", "MaxSessionPropertiesParams exceeded: 10");
        return AbstractC6434h3.f24276i;
    }

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final void mo1576a() {
        f24344m.clear();
    }
}
