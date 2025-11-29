package com.efs.sdk.base.core.c;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.yaoxiaowen.download.config.InnerConstant;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class a implements c {
    @Override // com.efs.sdk.base.core.c.c
    public final HttpResponse a(com.efs.sdk.base.core.d.b bVar, boolean z) {
        HttpResponse httpResponse;
        com.efs.sdk.base.core.a.c a2 = com.efs.sdk.base.core.a.c.a();
        a2.d = bVar.f1209a.d;
        a2.e = bVar.f1209a.e;
        a2.g = bVar.f1209a.f1208b;
        a2.h = bVar.f1209a.f1207a;
        a2.m = bVar.a();
        String a3 = com.efs.sdk.base.core.config.a.c.a().a(false);
        if (bVar.f1209a.c == 0) {
            com.efs.sdk.base.core.a.a a4 = com.efs.sdk.base.core.a.a.a();
            byte[] bArr = bVar.c;
            boolean z2 = bVar.f1210b.f1212b;
            String b2 = a2.b();
            String a5 = com.efs.sdk.base.core.a.a.a(a3, a2);
            if (a4.f1159a) {
                Log.i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(a5)));
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("wpk-header", b2);
            com.efs.sdk.base.core.util.a.d a6 = new com.efs.sdk.base.core.util.a.d(a5).a(hashMap);
            a6.f1240a.c = bArr;
            a6.f1240a.g = true;
            com.efs.sdk.base.core.util.a.d a7 = a6.a("type", a2.h);
            StringBuilder sb = new StringBuilder();
            sb.append(a2.m);
            httpResponse = a7.a(InnerConstant.Db.size, sb.toString()).a("flow_limit", Boolean.toString(z2)).a(com.efs.sdk.base.core.a.d.a()).a().b();
        } else if (1 == bVar.f1209a.c) {
            httpResponse = com.efs.sdk.base.core.a.a.a().a(a3, a2, bVar.d, bVar.f1210b.f1212b);
        } else {
            httpResponse = new HttpResponse();
        }
        if (httpResponse.succ && z) {
            com.efs.sdk.base.core.util.b.b(bVar.d);
        }
        return httpResponse;
    }
}
