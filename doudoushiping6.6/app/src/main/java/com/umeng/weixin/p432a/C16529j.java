package com.umeng.weixin.p432a;

import android.os.Bundle;

/* renamed from: com.umeng.weixin.a.j */
/* loaded from: classes5.dex */
public class C16529j extends AbstractC16522c {

    /* renamed from: j */
    private static final String f51893j = "MicroMsg.SDK.SendAuth.Resp";

    /* renamed from: k */
    private static final int f51894k = 1024;

    /* renamed from: e */
    public String f51895e;

    /* renamed from: f */
    public String f51896f;

    /* renamed from: g */
    public String f51897g;

    /* renamed from: h */
    public String f51898h;

    /* renamed from: i */
    public String f51899i;

    public C16529j() {
    }

    public C16529j(Bundle bundle) {
        mo22466b(bundle);
    }

    @Override // com.umeng.weixin.p432a.AbstractC16522c
    /* renamed from: a */
    public int mo22469a() {
        return 1;
    }

    @Override // com.umeng.weixin.p432a.AbstractC16522c
    /* renamed from: a */
    public void mo22468a(Bundle bundle) {
        super.mo22468a(bundle);
        bundle.putString("_wxapi_sendauth_resp_token", this.f51895e);
        bundle.putString("_wxapi_sendauth_resp_state", this.f51896f);
        bundle.putString("_wxapi_sendauth_resp_url", this.f51897g);
        bundle.putString("_wxapi_sendauth_resp_lang", this.f51898h);
        bundle.putString("_wxapi_sendauth_resp_country", this.f51899i);
    }

    @Override // com.umeng.weixin.p432a.AbstractC16522c
    /* renamed from: b */
    public void mo22466b(Bundle bundle) {
        super.mo22466b(bundle);
        this.f51895e = bundle.getString("_wxapi_sendauth_resp_token");
        this.f51896f = bundle.getString("_wxapi_sendauth_resp_state");
        this.f51897g = bundle.getString("_wxapi_sendauth_resp_url");
        this.f51898h = bundle.getString("_wxapi_sendauth_resp_lang");
        this.f51899i = bundle.getString("_wxapi_sendauth_resp_country");
    }

    @Override // com.umeng.weixin.p432a.AbstractC16522c
    /* renamed from: b */
    public boolean mo22467b() {
        String str = this.f51896f;
        return str == null || str.length() <= 1024;
    }
}
