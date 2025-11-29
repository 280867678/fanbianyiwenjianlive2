package com.efs.sdk.base.core.p304e.p305a;

import com.efs.sdk.base.core.config.p301a.C4083b;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.p303d.C4094b;

/* renamed from: com.efs.sdk.base.core.e.a.f */
/* loaded from: classes.dex */
public final class C4103f extends AbstractC4098a {
    @Override // com.efs.sdk.base.core.p304e.p305a.AbstractC4098a
    /* renamed from: a */
    public final void mo12596a(C4094b c4094b) {
        Double d;
        C4084c m12636a = C4084c.m12636a();
        String str = c4094b.f15256a.f15249a;
        C4083b c4083b = m12636a.f15226d;
        if (!(C4084c.f15223a.nextDouble() * 100.0d <= ((!c4083b.f15220e.containsKey(str) || (d = c4083b.f15220e.get(str)) == null) ? 100.0d : d.doubleValue()))) {
            return;
        }
        m12598b(c4094b);
    }
}
