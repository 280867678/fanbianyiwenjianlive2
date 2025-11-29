package com.umeng.weixin.p432a;

import android.os.Bundle;

/* renamed from: com.umeng.weixin.a.b */
/* loaded from: classes5.dex */
public abstract class AbstractC16521b {

    /* renamed from: a */
    public String f51869a;

    /* renamed from: b */
    public String f51870b;

    /* renamed from: a */
    public abstract int mo22475a();

    /* renamed from: a */
    public void mo22474a(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", mo22475a());
        bundle.putString("_wxapi_basereq_transaction", this.f51869a);
        bundle.putString("_wxapi_basereq_openid", this.f51870b);
    }

    /* renamed from: b */
    public void mo22472b(Bundle bundle) {
        this.f51869a = C16526g.m22476b(bundle, "_wxapi_basereq_transaction");
        this.f51870b = C16526g.m22476b(bundle, "_wxapi_basereq_openid");
    }

    /* renamed from: b */
    public abstract boolean mo22473b();
}
