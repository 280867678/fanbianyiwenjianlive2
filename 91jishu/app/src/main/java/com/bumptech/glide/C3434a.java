package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.AbstractC3867l;
import com.bumptech.glide.manager.AbstractC3875q;
import com.bumptech.glide.manager.C3872p;
import com.limit.cache.cache.C5360c;

/* renamed from: com.bumptech.glide.a */
/* loaded from: classes.dex */
final class C3434a implements C3872p.AbstractC3874b {
    @Override // com.bumptech.glide.manager.C3872p.AbstractC3874b
    /* renamed from: a */
    public ComponentCallbacks2C3492l mo13269a(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3867l abstractC3867l, AbstractC3875q abstractC3875q, Context context) {
        return new C5360c(componentCallbacks2C3436c, abstractC3867l, abstractC3875q, context);
    }
}
