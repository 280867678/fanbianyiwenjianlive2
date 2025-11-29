package com.efs.sdk.base.core.p305e.p306a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.p304d.C4072a;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.util.C4109c;
import com.efs.sdk.base.core.util.Log;

/* renamed from: com.efs.sdk.base.core.e.a.c */
/* loaded from: classes.dex */
public final class C4079c extends AbstractC4077a {
    /* renamed from: c */
    private static boolean m17833c(C4073b c4073b) {
        if (!c4073b.mo14488b()) {
            C4072a c4072a = c4073b.f15245a;
            if ((1 != c4072a.f15239b || c4073b.f15246b.f15249a) && 1 != c4072a.f15240c) {
                return false;
            }
        }
        return true;
    }

    @Override // com.efs.sdk.base.core.p305e.p306a.AbstractC4077a
    /* renamed from: a */
    public final void mo14492a(C4073b c4073b) {
        if (m17833c(c4073b)) {
            mo14493b(c4073b);
            return;
        }
        byte[] m17913a = C4109c.m17913a(c4073b.f15247c);
        if (m17913a == null) {
            Log.m17872w("efs.base", "gzip error");
        } else {
            c4073b.mo14486a(m17913a);
            c4073b.mo14485a(Constants.CP_GZIP);
        }
        mo14493b(c4073b);
    }
}
