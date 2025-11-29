package com.umeng.socialize.p421e.p424c;

import android.content.Context;
import android.os.Bundle;
import com.umeng.socialize.media.AbstractC16377b;

/* renamed from: com.umeng.socialize.e.c.a */
/* loaded from: classes5.dex */
public abstract class AbstractC16317a extends AbstractC16377b {

    /* renamed from: b */
    public String f50935b;

    @Override // com.umeng.socialize.media.AbstractC16377b
    /* renamed from: a */
    public void mo23080a(Bundle bundle) {
        bundle.putInt("_weibo_command_type", mo23081a());
        bundle.putString("_weibo_transaction", this.f51194a);
    }

    /* renamed from: a */
    abstract boolean mo23246a(Context context);

    @Override // com.umeng.socialize.media.AbstractC16377b
    /* renamed from: b */
    public void mo23079b(Bundle bundle) {
        this.f51194a = bundle.getString("_weibo_transaction");
        this.f50935b = bundle.getString("_weibo_appPackage");
    }
}
