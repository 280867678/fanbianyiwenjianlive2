package com.efs.sdk.base.core.p301c;

import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.p299a.C4028a;
import com.efs.sdk.base.core.p299a.C4032c;
import com.efs.sdk.base.core.p299a.C4033d;
import com.efs.sdk.base.core.p304d.C4072a;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p309b.C4106b;
import com.efs.sdk.base.core.util.p309b.C4108d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* renamed from: com.efs.sdk.base.core.c.a */
/* loaded from: classes.dex */
public final class C4047a implements AbstractC4052c {
    @Override // com.efs.sdk.base.core.p301c.AbstractC4052c
    /* renamed from: a */
    public final HttpResponse mo14426a(C4073b c4073b, boolean z) {
        HttpResponse mo14409a;
        C4032c m17731a = C4032c.m17731a();
        C4072a c4072a = c4073b.f15245a;
        m17731a.f15141d = c4072a.f15241d;
        m17731a.f15142e = c4072a.f15242e;
        m17731a.f15144g = c4072a.f15239b;
        m17731a.f15145h = c4072a.f15238a;
        m17731a.f15150m = c4073b.mo14483a();
        String mo14465a = C4063c.m17791a().mo14465a(false);
        int i = c4073b.f15245a.f15240c;
        if (i == 0) {
            C4028a m17721a = C4028a.m17721a();
            byte[] bArr = c4073b.f15247c;
            boolean z2 = c4073b.f15246b.f15250b;
            String mo14413b = m17731a.mo14413b();
            String m17722a = C4028a.m17722a(mo14465a, m17731a);
            if (m17721a.f15135a) {
                Log.m17864i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(m17722a)));
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("wpk-header", mo14413b);
            C4108d mo14527a = new C4108d(m17722a).mo14527a(hashMap);
            C4106b c4106b = mo14527a.f15298a;
            c4106b.f15292c = bArr;
            c4106b.f15296g = true;
            C4108d mo14526a = mo14527a.mo14526a("type", m17731a.f15145h);
            StringBuilder sb = new StringBuilder();
            sb.append(m17731a.f15150m);
            mo14409a = mo14526a.mo14526a("size", sb.toString()).mo14526a("flow_limit", Boolean.toString(z2)).mo14525a(C4033d.m17733a()).mo14524a().mo14523b();
        } else {
            mo14409a = 1 == i ? C4028a.m17721a().mo14409a(mo14465a, m17731a, c4073b.f15248d, c4073b.f15246b.f15250b) : new HttpResponse();
        }
        if (mo14409a.succ && z) {
            C4103b.m17897b(c4073b.f15248d);
        }
        return mo14409a;
    }
}
