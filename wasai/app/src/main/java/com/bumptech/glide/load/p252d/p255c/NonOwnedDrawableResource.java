package com.bumptech.glide.load.p252d.p255c;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p245b.Resource;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.d.c.d */
/* loaded from: classes.dex */
public final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public void mo10527f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Resource<Drawable> m10570a(Drawable drawable) {
        if (drawable != null) {
            return new NonOwnedDrawableResource(drawable);
        }
        return null;
    }

    private NonOwnedDrawableResource(Drawable drawable) {
        super(drawable);
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<Drawable> mo10529c() {
        return this.f14277a.getClass();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return Math.max(1, this.f14277a.getIntrinsicWidth() * this.f14277a.getIntrinsicHeight() * 4);
    }
}
