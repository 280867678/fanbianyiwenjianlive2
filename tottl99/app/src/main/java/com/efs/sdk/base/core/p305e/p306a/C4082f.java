package com.efs.sdk.base.core.p305e.p306a;

import com.efs.sdk.base.core.config.p302a.C4062b;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.p304d.C4073b;

/* renamed from: com.efs.sdk.base.core.e.a.f */
/* loaded from: classes.dex */
public final class C4082f extends AbstractC4077a {
    @Override // com.efs.sdk.base.core.p305e.p306a.AbstractC4077a
    /* renamed from: a */
    public final void mo14492a(C4073b c4073b) {
        Double d;
        C4063c m17791a = C4063c.m17791a();
        String str = c4073b.f15245a.f15238a;
        C4062b c4062b = m17791a.f15215d;
        if (!(C4063c.f15212a.nextDouble() * 100.0d <= ((!c4062b.f15209e.containsKey(str) || (d = c4062b.f15209e.get(str)) == null) ? 100.0d : d.doubleValue()))) {
            return;
        }
        mo14493b(c4073b);
    }
}
