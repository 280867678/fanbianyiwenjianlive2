package com.efs.sdk.base.core.p304e.p305a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.p303d.C4093a;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.util.C4130c;
import com.efs.sdk.base.core.util.Log;

/* renamed from: com.efs.sdk.base.core.e.a.c */
/* loaded from: classes.dex */
public final class C4100c extends AbstractC4098a {
    /* renamed from: c */
    private static boolean m12597c(C4094b c4094b) {
        if (!c4094b.m12603b()) {
            C4093a c4093a = c4094b.f15256a;
            if ((1 != c4093a.f15250b || c4094b.f15257b.f15260a) && 1 != c4093a.f15251c) {
                return false;
            }
        }
        return true;
    }

    @Override // com.efs.sdk.base.core.p304e.p305a.AbstractC4098a
    /* renamed from: a */
    public final void mo12596a(C4094b c4094b) {
        if (m12597c(c4094b)) {
            m12598b(c4094b);
            return;
        }
        byte[] m12523a = C4130c.m12523a(c4094b.f15258c);
        if (m12523a == null) {
            Log.m12563w("efs.base", "gzip error");
        } else {
            c4094b.m12604a(m12523a);
            c4094b.m12605a(Constants.CP_GZIP);
        }
        m12598b(c4094b);
    }
}
