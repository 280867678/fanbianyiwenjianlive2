package com.efs.sdk.base.core.p305c;

import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.p303a.C4122a;
import com.efs.sdk.base.core.p303a.C4126c;
import com.efs.sdk.base.core.p303a.C4127d;
import com.efs.sdk.base.core.p308d.C4166a;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p313b.C4200b;
import com.efs.sdk.base.core.util.p313b.C4202d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* renamed from: com.efs.sdk.base.core.c.a */
/* loaded from: classes.dex */
public final class C4141a implements AbstractC4146c {
    @Override // com.efs.sdk.base.core.p305c.AbstractC4146c
    /* renamed from: a */
    public final HttpResponse mo13500a(C4167b c4167b, boolean z) {
        HttpResponse m13601a;
        C4126c m13595a = C4126c.m13595a();
        C4166a c4166a = c4167b.f15429a;
        m13595a.f15325d = c4166a.f15425d;
        m13595a.f15326e = c4166a.f15426e;
        m13595a.f15328g = c4166a.f15423b;
        m13595a.f15329h = c4166a.f15422a;
        m13595a.f15334m = c4167b.m13519a();
        String m13542a = C4157c.m13547a().m13542a(false);
        int i = c4167b.f15429a.f15424c;
        if (i == 0) {
            C4122a m13604a = C4122a.m13604a();
            byte[] bArr = c4167b.f15431c;
            boolean z2 = c4167b.f15430b.f15434b;
            String m13594b = m13595a.m13594b();
            String m13602a = C4122a.m13602a(m13542a, m13595a);
            if (m13604a.f15319a) {
                Log.m13482i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(m13602a)));
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("wpk-header", m13594b);
            C4202d m13435a = new C4202d(m13602a).m13435a(hashMap);
            C4200b c4200b = m13435a.f15482a;
            c4200b.f15476c = bArr;
            c4200b.f15480g = true;
            C4202d m13436a = m13435a.m13436a("type", m13595a.f15329h);
            StringBuilder sb = new StringBuilder();
            sb.append(m13595a.f15334m);
            m13601a = m13436a.m13436a("size", sb.toString()).m13436a("flow_limit", Boolean.toString(z2)).m13437a(C4127d.m13593a()).m13438a().m13439b();
        } else {
            m13601a = 1 == i ? C4122a.m13604a().m13601a(m13542a, m13595a, c4167b.f15432d, c4167b.f15430b.f15434b) : new HttpResponse();
        }
        if (m13601a.succ && z) {
            C4197b.m13451b(c4167b.f15432d);
        }
        return m13601a;
    }
}
