package com.efs.sdk.base.core.p309e.p310a;

import com.efs.sdk.base.core.p305c.HandlerC4142b;
import com.efs.sdk.base.core.p305c.HandlerC4147d;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.e.a.e */
/* loaded from: classes.dex */
public final class C4175e extends AbstractC4171a {
    @Override // com.efs.sdk.base.core.p309e.p310a.AbstractC4171a
    /* renamed from: a */
    public final void mo13507a(C4167b c4167b) {
        C4187f c4187f;
        C4187f c4187f2;
        HttpResponse mo13500a;
        if (!c4167b.f15430b.f15433a) {
            m13509b(c4167b);
            return;
        }
        HandlerC4147d m13561a = HandlerC4147d.m13561a();
        if (!c4167b.f15430b.f15434b || HandlerC4142b.m13570a().m13568a(c4167b.f15429a.f15422a, c4167b.m13519a())) {
            c4187f = C4187f.C4188a.f15460a;
            c4187f.f15458c.m13504b();
            c4187f2 = C4187f.C4188a.f15460a;
            c4187f2.f15458c.m13503c();
            mo13500a = m13561a.f15358b.mo13500a(c4167b, false);
        } else {
            mo13500a = new HttpResponse();
            mo13500a.data = "flow_limit";
        }
        c4167b.f15430b.f15435c = mo13500a;
        m13509b(c4167b);
    }
}
