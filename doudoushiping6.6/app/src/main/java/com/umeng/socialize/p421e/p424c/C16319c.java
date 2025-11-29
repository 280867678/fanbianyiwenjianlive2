package com.umeng.socialize.p421e.p424c;

import android.content.Context;
import android.os.Bundle;

/* renamed from: com.umeng.socialize.e.c.c */
/* loaded from: classes5.dex */
public class C16319c extends AbstractC16317a {

    /* renamed from: c */
    public Bundle f50939c;

    public C16319c() {
    }

    public C16319c(Bundle bundle) {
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
        bundle.putAll(this.f50939c);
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
        this.f50939c = new Bundle();
    }
}
