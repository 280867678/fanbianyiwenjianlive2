package tencent.p740x3;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;
import tencent.p740x3.AbstractC6434h3;

/* renamed from: tencent.x3.k3 */
/* loaded from: classes.dex */
public final class C6476k3 implements AbstractC6434h3 {

    /* renamed from: m */
    public final Set<String> f24378m = new HashSet();

    /* renamed from: n */
    public int f24379n = 0;

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final AbstractC6434h3.C6435a mo1575a(AbstractC6642w6 w6Var) {
        if (!w6Var.mo1464a().equals(EnumC6626v6.USER_PROPERTY)) {
            return AbstractC6434h3.f24268a;
        }
        String str = ((C6591s6) w6Var.mo1489f()).f24624d;
        if (TextUtils.isEmpty(str)) {
            return AbstractC6434h3.f24277j;
        }
        int i = this.f24379n;
        this.f24379n = i + 1;
        if (i >= 200) {
            return AbstractC6434h3.f24278k;
        }
        if (!this.f24378m.contains(str) && this.f24378m.size() >= 100) {
            return AbstractC6434h3.f24279l;
        }
        this.f24378m.add(str);
        return AbstractC6434h3.f24268a;
    }

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final void mo1576a() {
        this.f24378m.clear();
        this.f24379n = 0;
    }
}
