package com.umeng.weixin.p432a;

import android.os.Bundle;

/* renamed from: com.umeng.weixin.a.c */
/* loaded from: classes5.dex */
public abstract class AbstractC16522c {

    /* renamed from: a */
    public int f51871a;

    /* renamed from: b */
    public String f51872b;

    /* renamed from: c */
    public String f51873c;

    /* renamed from: d */
    public String f51874d;

    /* renamed from: a */
    public abstract int mo22469a();

    /* renamed from: a */
    public void mo22468a(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", mo22469a());
        bundle.putInt("_wxapi_baseresp_errcode", this.f51871a);
        bundle.putString("_wxapi_baseresp_errstr", this.f51872b);
        bundle.putString("_wxapi_baseresp_transaction", this.f51873c);
        bundle.putString("_wxapi_baseresp_openId", this.f51874d);
    }

    /* renamed from: b */
    public void mo22466b(Bundle bundle) {
        this.f51871a = bundle.getInt("_wxapi_baseresp_errcode");
        this.f51872b = bundle.getString("_wxapi_baseresp_errstr");
        this.f51873c = bundle.getString("_wxapi_baseresp_transaction");
        this.f51874d = bundle.getString("_wxapi_baseresp_openId");
    }

    /* renamed from: b */
    public abstract boolean mo22467b();
}
