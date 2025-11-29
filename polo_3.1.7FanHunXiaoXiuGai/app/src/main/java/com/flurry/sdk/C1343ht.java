package com.flurry.sdk;

import java.util.Collections;

/* renamed from: com.flurry.sdk.ht */
/* loaded from: classes.dex */
public final class C1343ht implements AbstractC1416o<C1032aw> {

    /* renamed from: a */
    public String f3027a;

    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1032aw awVar) {
        C1032aw awVar2 = awVar;
        String str = awVar2.f2327a;
        boolean z = awVar2.f2328b;
        if (str != null && !str.equals(this.f3027a) && z) {
            C1050be.m19806a();
            C1050be.m19802b("Log Notification Frame", Collections.emptyMap());
            this.f3027a = str;
            C1237fb.m19463a().m19462a(new C1375iw(new C1376ix(str, z)));
        }
    }
}
