package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.http.HttpResponse;

/* loaded from: classes7.dex */
public final class e extends a {
    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        com.efs.sdk.base.core.f.f fVar;
        com.efs.sdk.base.core.f.f fVar2;
        HttpResponse a2;
        if (!bVar.f1210b.f1211a) {
            b(bVar);
            return;
        }
        com.efs.sdk.base.core.c.d a3 = com.efs.sdk.base.core.c.d.a();
        if (!bVar.f1210b.f1212b || com.efs.sdk.base.core.c.b.a().a(bVar.f1209a.f1207a, bVar.a())) {
            fVar = f.a.f1228a;
            fVar.c.b();
            fVar2 = f.a.f1228a;
            fVar2.c.c();
            a2 = a3.f1179b.a(bVar, false);
        } else {
            a2 = new HttpResponse();
            a2.data = "flow_limit";
        }
        bVar.f1210b.c = a2;
        b(bVar);
    }
}
