package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.AbstractC3940l;
import com.bumptech.glide.manager.AbstractC3948q;
import com.bumptech.glide.manager.C3945p;
import com.limit.cache.cache.C5453c;

/* renamed from: com.bumptech.glide.a */
/* loaded from: classes.dex */
final class C3507a implements C3945p.AbstractC3947b {
    @Override // com.bumptech.glide.manager.C3945p.AbstractC3947b
    /* renamed from: a */
    public ComponentCallbacks2C3565l mo14180a(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3940l abstractC3940l, AbstractC3948q abstractC3948q, Context context) {
        return new C5453c(componentCallbacks2C3509c, abstractC3940l, abstractC3948q, context);
    }
}
