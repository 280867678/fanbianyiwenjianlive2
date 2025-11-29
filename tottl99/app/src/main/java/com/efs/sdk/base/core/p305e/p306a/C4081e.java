package com.efs.sdk.base.core.p305e.p306a;

import com.efs.sdk.base.core.p301c.HandlerC4048b;
import com.efs.sdk.base.core.p301c.HandlerC4053d;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.e.a.e */
/* loaded from: classes.dex */
public final class C4081e extends AbstractC4077a {
    @Override // com.efs.sdk.base.core.p305e.p306a.AbstractC4077a
    /* renamed from: a */
    public final void mo14492a(C4073b c4073b) {
        C4093f c4093f;
        C4093f c4093f2;
        HttpResponse mo14426a;
        if (!c4073b.f15246b.f15249a) {
            mo14493b(c4073b);
            return;
        }
        HandlerC4053d m17777a = HandlerC4053d.m17777a();
        if (!c4073b.f15246b.f15250b || HandlerC4048b.m17768a().mo14427a(c4073b.f15245a.f15238a, c4073b.mo14483a())) {
            c4093f = C4093f.C4094a.f15276a;
            c4093f.f15274c.mo14505b();
            c4093f2 = C4093f.C4094a.f15276a;
            c4093f2.f15274c.mo14506c();
            mo14426a = m17777a.f15174b.mo14426a(c4073b, false);
        } else {
            mo14426a = new HttpResponse();
            mo14426a.data = "flow_limit";
        }
        c4073b.f15246b.f15251c = mo14426a;
        mo14493b(c4073b);
    }
}
