package com.limit.cache.cache;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import com.bumptech.glide.load.p280q.p285h.C3831c;
import com.bumptech.glide.manager.AbstractC3867l;
import com.bumptech.glide.manager.AbstractC3875q;
import com.bumptech.glide.p291r.C3912f;
import java.io.File;

/* renamed from: com.limit.cache.cache.c */
/* loaded from: classes.dex */
public class C5360c extends ComponentCallbacks2C3492l {
    public C5360c(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3867l abstractC3867l, AbstractC3875q abstractC3875q, Context context) {
        super(componentCallbacks2C3436c, abstractC3867l, abstractC3875q, context);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: C */
    public void mo7566C(C3912f c3912f) {
        if (!(c3912f instanceof C5358a)) {
            c3912f = new C5358a().mo7597a(c3912f);
        }
        super.mo7566C(c3912f);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: G */
    public <ResourceType> C5359b<ResourceType> mo7556f(Class<ResourceType> cls) {
        return new C5359b<>(this.f14021d, this, cls, this.f14022e);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: H */
    public C5359b<Bitmap> mo7555h() {
        return (C5359b) super.mo7555h();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: I */
    public C5359b<Drawable> mo7554m() {
        return (C5359b) super.mo7554m();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: J */
    public C5359b<C3831c> mo7553n() {
        return (C5359b) super.mo7553n();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: K */
    public C5359b<Drawable> mo7552t(Uri uri) {
        return (C5359b) super.mo7552t(uri);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: L */
    public C5359b<Drawable> mo7551u(File file) {
        return (C5359b) super.mo7551u(file);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: M */
    public C5359b<Drawable> mo7550v(Integer num) {
        return (C5359b) super.mo7550v(num);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: N */
    public C5359b<Drawable> mo7549w(Object obj) {
        return (C5359b) super.mo7549w(obj);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3492l
    /* renamed from: O */
    public C5359b<Drawable> mo7548x(String str) {
        return (C5359b) super.mo7548x(str);
    }
}
