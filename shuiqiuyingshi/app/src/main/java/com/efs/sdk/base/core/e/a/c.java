package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.util.Log;

/* loaded from: classes7.dex */
public final class c extends a {
    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        if (c(bVar)) {
            b(bVar);
            return;
        }
        byte[] a2 = com.efs.sdk.base.core.util.c.a(bVar.c);
        if (a2 == null) {
            Log.w("efs.base", "gzip error");
            b(bVar);
            return;
        }
        bVar.a(a2);
        bVar.a("gzip");
        b(bVar);
    }

    private static boolean c(com.efs.sdk.base.core.d.b bVar) {
        return bVar.b() || (1 == bVar.f1209a.f1208b && !bVar.f1210b.f1211a) || 1 == bVar.f1209a.c;
    }
}
