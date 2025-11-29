package com.efs.sdk.base.core.p309e.p310a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.p308d.C4166a;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.util.C4203c;
import com.efs.sdk.base.core.util.Log;

/* renamed from: com.efs.sdk.base.core.e.a.c */
/* loaded from: classes.dex */
public final class C4173c extends AbstractC4171a {
    /* renamed from: c */
    private static boolean m13508c(C4167b c4167b) {
        if (!c4167b.m13514b()) {
            C4166a c4166a = c4167b.f15429a;
            if ((1 != c4166a.f15423b || c4167b.f15430b.f15433a) && 1 != c4166a.f15424c) {
                return false;
            }
        }
        return true;
    }

    @Override // com.efs.sdk.base.core.p309e.p310a.AbstractC4171a
    /* renamed from: a */
    public final void mo13507a(C4167b c4167b) {
        if (m13508c(c4167b)) {
            m13509b(c4167b);
            return;
        }
        byte[] m13434a = C4203c.m13434a(c4167b.f15431c);
        if (m13434a == null) {
            Log.m13474w("efs.base", "gzip error");
        } else {
            c4167b.m13515a(m13434a);
            c4167b.m13516a(Constants.CP_GZIP);
        }
        m13509b(c4167b);
    }
}
