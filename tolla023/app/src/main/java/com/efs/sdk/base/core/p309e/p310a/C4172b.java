package com.efs.sdk.base.core.p309e.p310a;

import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p304b.AbstractC4136e;
import com.efs.sdk.base.core.p304b.C4129a;
import com.efs.sdk.base.core.p304b.HandlerC4133c;
import com.efs.sdk.base.core.p308d.C4166a;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p311f.C4187f;

/* renamed from: com.efs.sdk.base.core.e.a.b */
/* loaded from: classes.dex */
public final class C4172b extends AbstractC4171a {
    @Override // com.efs.sdk.base.core.p309e.p310a.AbstractC4171a
    /* renamed from: a */
    public final void mo13507a(C4167b c4167b) {
        C4129a c4129a;
        AbstractC4136e m13582a;
        byte[] bArr;
        C4187f c4187f;
        if (c4167b.f15430b.f15433a) {
            m13509b(c4167b);
            return;
        }
        c4129a = C4129a.C4131b.f15340a;
        if ("wa".equals(c4167b.f15429a.f15422a) || HandlerC4133c.m13581a().f15342a) {
            C4166a c4166a = c4167b.f15429a;
            if ((c4166a.f15424c == 0 && ((bArr = c4167b.f15431c) == null || bArr.length == 0)) || (m13582a = c4129a.f15338c.m13582a(c4166a.f15423b)) == null) {
                return;
            }
            m13582a.mo13579a(c4167b);
            return;
        }
        if (!c4129a.f15336a) {
            c4187f = C4187f.C4188a.f15460a;
            int i = C4157c.m13547a().f15399d.f15389a;
            if (c4187f.f15457b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                c4187f.f15457b.send(c4187f.m13496a("disk_limit", i));
            }
        }
        c4129a.f15336a = true;
    }
}
