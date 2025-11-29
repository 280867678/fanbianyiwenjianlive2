package com.flurry.sdk;

import com.flurry.sdk.fu;

/* loaded from: classes.dex */
public final class fs implements fu {
    public int j = 0;

    @Override // com.flurry.sdk.fu
    public final fu.a a(jq jqVar) {
        if (jqVar.a().equals(jo.FLUSH_FRAME)) {
            return new fu.a(fu.b.DO_NOT_DROP, new gw(new gx(this.j)));
        }
        if (!jqVar.a().equals(jo.ANALYTICS_ERROR)) {
            return fu.f2069a;
        }
        if (y.UNCAUGHT_EXCEPTION_ID.f2368c.equals(((gl) jqVar.f()).f2143b)) {
            return fu.f2069a;
        }
        int i2 = this.j;
        this.j = i2 + 1;
        if (i2 >= 50) {
            return fu.f2075g;
        }
        return fu.f2069a;
    }

    @Override // com.flurry.sdk.fu
    public final void a() {
        this.j = 0;
    }
}
