package tencent.p740x3;

import java.util.HashSet;
import java.util.Set;
import tencent.p740x3.AbstractC6434h3;

/* renamed from: tencent.x3.i3 */
/* loaded from: classes.dex */
public final class C6448i3 implements AbstractC6434h3 {

    /* renamed from: m */
    public static final Set<String> f24314m = new HashSet();

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final AbstractC6434h3.C6435a mo1575a(AbstractC6642w6 w6Var) {
        if (!w6Var.mo1464a().equals(EnumC6626v6.ORIGIN_ATTRIBUTE)) {
            return AbstractC6434h3.f24268a;
        }
        String str = ((C6412f6) w6Var.mo1489f()).f24233b;
        Set<String> set = f24314m;
        if (set.size() < 10 || set.contains(str)) {
            set.add(str);
            return AbstractC6434h3.f24268a;
        }
        C6483l1.m1574a(5, "OriginAttributeDropRule", "MaxOrigins exceeded: " + set.size());
        return AbstractC6434h3.f24275h;
    }

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final void mo1576a() {
    }
}
