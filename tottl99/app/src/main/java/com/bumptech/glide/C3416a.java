package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.AbstractC3849l;
import com.bumptech.glide.manager.AbstractC3857q;
import com.bumptech.glide.manager.C3854p;
import com.limit.cache.cache.C5335c;

/* renamed from: com.bumptech.glide.a */
/* loaded from: classes.dex */
final class C3416a implements C3854p.AbstractC3856b {
    @Override // com.bumptech.glide.manager.C3854p.AbstractC3856b
    /* renamed from: a */
    public ComponentCallbacks2C3474l mo12711a(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3849l abstractC3849l, AbstractC3857q abstractC3857q, Context context) {
        return new C5335c(componentCallbacks2C3418c, abstractC3849l, abstractC3857q, context);
    }
}
