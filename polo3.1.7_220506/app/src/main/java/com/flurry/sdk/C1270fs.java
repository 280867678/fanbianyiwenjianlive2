package com.flurry.sdk;

import com.flurry.sdk.AbstractC1272fu;

/* renamed from: com.flurry.sdk.fs */
/* loaded from: classes.dex */
public final class C1270fs implements AbstractC1272fu {

    /* renamed from: j */
    public int f2871j = 0;

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final AbstractC1272fu.C1273a mo19402a(AbstractC1397jq jqVar) {
        if (jqVar.mo19325a().equals(EnumC1395jo.FLUSH_FRAME)) {
            return new AbstractC1272fu.C1273a(AbstractC1272fu.EnumC1274b.DO_NOT_DROP, new C1316gw(new C1317gx(this.f2871j)));
        }
        if (!jqVar.mo19325a().equals(EnumC1395jo.ANALYTICS_ERROR)) {
            return AbstractC1272fu.f2875a;
        }
        if (EnumC1430y.UNCAUGHT_EXCEPTION_ID.f3236c.equals(((C1303gl) jqVar.mo19321f()).f2957b)) {
            return AbstractC1272fu.f2875a;
        }
        int i = this.f2871j;
        this.f2871j = i + 1;
        if (i >= 50) {
            return AbstractC1272fu.f2881g;
        }
        return AbstractC1272fu.f2875a;
    }

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final void mo19403a() {
        this.f2871j = 0;
    }
}
