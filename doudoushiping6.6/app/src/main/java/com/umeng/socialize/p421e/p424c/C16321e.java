package com.umeng.socialize.p421e.p424c;

import android.content.Context;
import android.os.Bundle;
import com.sina.weibo.sdk.api.WeiboMultiMessage;

/* renamed from: com.umeng.socialize.e.c.e */
/* loaded from: classes5.dex */
public class C16321e extends AbstractC16317a {

    /* renamed from: c */
    public WeiboMultiMessage f50940c;

    public C16321e() {
    }

    public C16321e(Bundle bundle) {
        mo23079b(bundle);
    }

    @Override // com.umeng.socialize.media.AbstractC16377b
    /* renamed from: a */
    public int mo23081a() {
        return 1;
    }

    @Override // com.umeng.socialize.p421e.p424c.AbstractC16317a, com.umeng.socialize.media.AbstractC16377b
    /* renamed from: a */
    public void mo23080a(Bundle bundle) {
        super.mo23080a(bundle);
        bundle.putAll(this.f50940c.toBundle(bundle));
    }

    @Override // com.umeng.socialize.p421e.p424c.AbstractC16317a
    /* renamed from: a */
    final boolean mo23246a(Context context) {
        return true;
    }

    @Override // com.umeng.socialize.p421e.p424c.AbstractC16317a, com.umeng.socialize.media.AbstractC16377b
    /* renamed from: b */
    public void mo23079b(Bundle bundle) {
        super.mo23079b(bundle);
        this.f50940c = new WeiboMultiMessage(bundle);
    }
}
