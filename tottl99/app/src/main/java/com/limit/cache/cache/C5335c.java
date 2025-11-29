package com.limit.cache.cache;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import com.bumptech.glide.load.p281q.p286h.C3813c;
import com.bumptech.glide.manager.AbstractC3849l;
import com.bumptech.glide.manager.AbstractC3857q;
import com.bumptech.glide.p292r.C3894f;
import java.io.File;

/* renamed from: com.limit.cache.cache.c */
/* loaded from: classes.dex */
public class C5335c extends ComponentCallbacks2C3474l {
    public C5335c(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3849l abstractC3849l, AbstractC3857q abstractC3857q, Context context) {
        super(componentCallbacks2C3418c, abstractC3849l, abstractC3857q, context);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: C */
    public void mo12910C(C3894f c3894f) {
        if (!(c3894f instanceof C5333a)) {
            c3894f = new C5333a().mo12899a(c3894f);
        }
        super.mo12910C(c3894f);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: G */
    public <ResourceType> C5334b<ResourceType> mo12915f(Class<ResourceType> cls) {
        return new C5334b<>(this.f14015d, this, cls, this.f14016e);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: H */
    public C5334b<Bitmap> mo12916h() {
        return (C5334b) super.mo12916h();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: I */
    public C5334b<Drawable> mo12917m() {
        return (C5334b) super.mo12917m();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: J */
    public C5334b<C3813c> mo12918n() {
        return (C5334b) super.mo12918n();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: K */
    public C5334b<Drawable> mo12928t(Uri uri) {
        return (C5334b) super.mo12928t(uri);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: L */
    public C5334b<Drawable> mo12930u(File file) {
        return (C5334b) super.mo12930u(file);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: M */
    public C5334b<Drawable> mo12931v(Integer num) {
        return (C5334b) super.mo12931v(num);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: N */
    public C5334b<Drawable> mo12932w(Object obj) {
        return (C5334b) super.mo12932w(obj);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3474l
    /* renamed from: O */
    public C5334b<Drawable> mo12933x(String str) {
        return (C5334b) super.mo12933x(str);
    }
}
