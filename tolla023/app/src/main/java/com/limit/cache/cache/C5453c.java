package com.limit.cache.cache;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import com.bumptech.glide.load.p285q.p290h.C3904c;
import com.bumptech.glide.manager.AbstractC3940l;
import com.bumptech.glide.manager.AbstractC3948q;
import com.bumptech.glide.p296r.C3985f;
import java.io.File;

/* renamed from: com.limit.cache.cache.c */
/* loaded from: classes.dex */
public class C5453c extends ComponentCallbacks2C3565l {
    public C5453c(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3940l abstractC3940l, AbstractC3948q abstractC3948q, Context context) {
        super(componentCallbacks2C3509c, abstractC3940l, abstractC3948q, context);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: D */
    public void mo8376D(C3985f c3985f) {
        if (!(c3985f instanceof C5451a)) {
            c3985f = new C5451a().mo8413a(c3985f);
        }
        super.mo8376D(c3985f);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: H */
    public <ResourceType> C5452b<ResourceType> mo8365f(Class<ResourceType> cls) {
        return new C5452b<>(this.f14194d, this, cls, this.f14195e);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: I */
    public C5452b<Bitmap> mo8364h() {
        return (C5452b) super.mo8364h();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: J */
    public C5452b<Drawable> mo8363m() {
        return (C5452b) super.mo8363m();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: K */
    public C5452b<C3904c> mo8362n() {
        return (C5452b) super.mo8362n();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: L */
    public C5452b<Drawable> mo8361t(Uri uri) {
        return (C5452b) super.mo8361t(uri);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: M */
    public C5452b<Drawable> mo8360u(File file) {
        return (C5452b) super.mo8360u(file);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: N */
    public C5452b<Drawable> mo8359v(Integer num) {
        return (C5452b) super.mo8359v(num);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: O */
    public C5452b<Drawable> mo8358w(Object obj) {
        return (C5452b) super.mo8358w(obj);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: P */
    public C5452b<Drawable> mo8357x(String str) {
        return (C5452b) super.mo8357x(str);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C3565l
    /* renamed from: Q */
    public synchronized C5453c mo8377C(C3985f c3985f) {
        return (C5453c) super.mo8377C(c3985f);
    }
}
