package com.umeng.weixin.p432a;

import android.os.Bundle;

/* renamed from: com.umeng.weixin.a.i */
/* loaded from: classes5.dex */
public class C16528i extends AbstractC16521b {

    /* renamed from: e */
    private static final String f51889e = "MicroMsg.SDK.SendAuth.Req";

    /* renamed from: f */
    private static final int f51890f = 1024;

    /* renamed from: c */
    public String f51891c;

    /* renamed from: d */
    public String f51892d;

    public C16528i() {
    }

    public C16528i(Bundle bundle) {
        mo22472b(bundle);
    }

    @Override // com.umeng.weixin.p432a.AbstractC16521b
    /* renamed from: a */
    public int mo22475a() {
        return 1;
    }

    @Override // com.umeng.weixin.p432a.AbstractC16521b
    /* renamed from: a */
    public void mo22474a(Bundle bundle) {
        super.mo22474a(bundle);
        bundle.putString("_wxapi_sendauth_req_scope", this.f51891c);
        bundle.putString("_wxapi_sendauth_req_state", this.f51892d);
    }

    @Override // com.umeng.weixin.p432a.AbstractC16521b
    /* renamed from: b */
    public void mo22472b(Bundle bundle) {
        super.mo22472b(bundle);
        this.f51891c = bundle.getString("_wxapi_sendauth_req_scope");
        this.f51892d = bundle.getString("_wxapi_sendauth_req_state");
    }

    @Override // com.umeng.weixin.p432a.AbstractC16521b
    /* renamed from: b */
    public boolean mo22473b() {
        String str = this.f51891c;
        if (str == null || str.length() == 0 || this.f51891c.length() > 1024) {
            return false;
        }
        String str2 = this.f51892d;
        return str2 == null || str2.length() <= 1024;
    }
}
