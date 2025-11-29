package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;

/* loaded from: classes7.dex */
public final class b extends a {
    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        com.efs.sdk.base.core.b.a aVar;
        com.efs.sdk.base.core.b.e a2;
        com.efs.sdk.base.core.f.f fVar;
        if (bVar.f1210b.f1211a) {
            b(bVar);
            return;
        }
        aVar = a.b.f1167a;
        if (!"wa".equals(bVar.f1209a.f1207a) && !com.efs.sdk.base.core.b.c.a().f1169a) {
            if (!aVar.f1165a) {
                fVar = f.a.f1228a;
                int i = com.efs.sdk.base.core.config.a.c.a().d.f1192a;
                if (fVar.f1227b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                    fVar.f1227b.send(fVar.a("disk_limit", i));
                }
            }
            aVar.f1165a = true;
        } else if ((bVar.f1209a.c == 0 && (bVar.c == null || bVar.c.length == 0)) || (a2 = aVar.c.a(bVar.f1209a.f1208b)) == null) {
        } else {
            a2.a(bVar);
        }
    }
}
