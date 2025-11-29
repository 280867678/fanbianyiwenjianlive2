package com.umeng.socialize.p421e.p424c;

import android.content.Context;
import android.os.Bundle;
import com.umeng.socialize.media.AbstractC16377b;

/* renamed from: com.umeng.socialize.e.c.b */
/* loaded from: classes5.dex */
public abstract class AbstractC16318b extends AbstractC16377b {

    /* renamed from: b */
    public int f50936b;

    /* renamed from: c */
    public String f50937c;

    /* renamed from: d */
    public String f50938d;

    @Override // com.umeng.socialize.media.AbstractC16377b
    /* renamed from: a */
    public void mo23080a(Bundle bundle) {
        bundle.putInt("_weibo_command_type", mo23081a());
        bundle.putInt("_weibo_resp_errcode", this.f50936b);
        bundle.putString("_weibo_resp_errstr", this.f50937c);
        bundle.putString("_weibo_transaction", this.f51194a);
    }

    /* renamed from: a */
    abstract boolean mo23247a(Context context);

    @Override // com.umeng.socialize.media.AbstractC16377b
    /* renamed from: b */
    public void mo23079b(Bundle bundle) {
        this.f50936b = bundle.getInt("_weibo_resp_errcode");
        this.f50937c = bundle.getString("_weibo_resp_errstr");
        this.f51194a = bundle.getString("_weibo_transaction");
        this.f50938d = bundle.getString("_weibo_appPackage");
    }
}
