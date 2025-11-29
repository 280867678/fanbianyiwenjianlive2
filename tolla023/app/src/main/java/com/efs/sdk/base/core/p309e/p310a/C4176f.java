package com.efs.sdk.base.core.p309e.p310a;

import com.efs.sdk.base.core.config.p306a.C4156b;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.p308d.C4167b;

/* renamed from: com.efs.sdk.base.core.e.a.f */
/* loaded from: classes.dex */
public final class C4176f extends AbstractC4171a {
    @Override // com.efs.sdk.base.core.p309e.p310a.AbstractC4171a
    /* renamed from: a */
    public final void mo13507a(C4167b c4167b) {
        Double d;
        C4157c m13547a = C4157c.m13547a();
        String str = c4167b.f15429a.f15422a;
        C4156b c4156b = m13547a.f15399d;
        if (!(C4157c.f15396a.nextDouble() * 100.0d <= ((!c4156b.f15393e.containsKey(str) || (d = c4156b.f15393e.get(str)) == null) ? 100.0d : d.doubleValue()))) {
            return;
        }
        m13509b(c4167b);
    }
}
