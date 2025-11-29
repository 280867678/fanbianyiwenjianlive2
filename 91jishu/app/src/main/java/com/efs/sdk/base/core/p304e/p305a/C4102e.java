package com.efs.sdk.base.core.p304e.p305a;

import com.efs.sdk.base.core.p300c.HandlerC4069b;
import com.efs.sdk.base.core.p300c.HandlerC4074d;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.e.a.e */
/* loaded from: classes.dex */
public final class C4102e extends AbstractC4098a {
    @Override // com.efs.sdk.base.core.p304e.p305a.AbstractC4098a
    /* renamed from: a */
    public final void mo12596a(C4094b c4094b) {
        C4114f c4114f;
        C4114f c4114f2;
        HttpResponse mo12589a;
        if (!c4094b.f15257b.f15260a) {
            m12598b(c4094b);
            return;
        }
        HandlerC4074d m12650a = HandlerC4074d.m12650a();
        if (!c4094b.f15257b.f15261b || HandlerC4069b.m12659a().m12657a(c4094b.f15256a.f15249a, c4094b.m12608a())) {
            c4114f = C4114f.C4115a.f15287a;
            c4114f.f15285c.m12593b();
            c4114f2 = C4114f.C4115a.f15287a;
            c4114f2.f15285c.m12592c();
            mo12589a = m12650a.f15185b.mo12589a(c4094b, false);
        } else {
            mo12589a = new HttpResponse();
            mo12589a.data = "flow_limit";
        }
        c4094b.f15257b.f15262c = mo12589a;
        m12598b(c4094b);
    }
}
