package com.efs.sdk.base.core.p300c;

import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.p298a.C4049a;
import com.efs.sdk.base.core.p298a.C4053c;
import com.efs.sdk.base.core.p298a.C4054d;
import com.efs.sdk.base.core.p303d.C4093a;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308b.C4127b;
import com.efs.sdk.base.core.util.p308b.C4129d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* renamed from: com.efs.sdk.base.core.c.a */
/* loaded from: classes.dex */
public final class C4068a implements AbstractC4073c {
    @Override // com.efs.sdk.base.core.p300c.AbstractC4073c
    /* renamed from: a */
    public final HttpResponse mo12589a(C4094b c4094b, boolean z) {
        HttpResponse m12690a;
        C4053c m12684a = C4053c.m12684a();
        C4093a c4093a = c4094b.f15256a;
        m12684a.f15152d = c4093a.f15252d;
        m12684a.f15153e = c4093a.f15253e;
        m12684a.f15155g = c4093a.f15250b;
        m12684a.f15156h = c4093a.f15249a;
        m12684a.f15161m = c4094b.m12608a();
        String m12631a = C4084c.m12636a().m12631a(false);
        int i = c4094b.f15256a.f15251c;
        if (i == 0) {
            C4049a m12693a = C4049a.m12693a();
            byte[] bArr = c4094b.f15258c;
            boolean z2 = c4094b.f15257b.f15261b;
            String m12683b = m12684a.m12683b();
            String m12691a = C4049a.m12691a(m12631a, m12684a);
            if (m12693a.f15146a) {
                Log.m12571i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(m12691a)));
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("wpk-header", m12683b);
            C4129d m12524a = new C4129d(m12691a).m12524a(hashMap);
            C4127b c4127b = m12524a.f15309a;
            c4127b.f15303c = bArr;
            c4127b.f15307g = true;
            C4129d m12525a = m12524a.m12525a("type", m12684a.f15156h);
            StringBuilder sb = new StringBuilder();
            sb.append(m12684a.f15161m);
            m12690a = m12525a.m12525a("size", sb.toString()).m12525a("flow_limit", Boolean.toString(z2)).m12526a(C4054d.m12682a()).m12527a().m12528b();
        } else {
            m12690a = 1 == i ? C4049a.m12693a().m12690a(m12631a, m12684a, c4094b.f15259d, c4094b.f15257b.f15261b) : new HttpResponse();
        }
        if (m12690a.succ && z) {
            C4124b.m12540b(c4094b.f15259d);
        }
        return m12690a;
    }
}
