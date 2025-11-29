package com.bumptech.glide.load.resource.p144b;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Resource;

/* renamed from: com.bumptech.glide.load.resource.b.d */
/* loaded from: classes.dex */
final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public static Resource<Drawable> m24763a(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new NonOwnedDrawableResource(drawable);
        }
        return null;
    }

    private NonOwnedDrawableResource(Drawable drawable) {
        super(drawable);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Drawable> mo24568c() {
        return this.f12093a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return Math.max(1, this.f12093a.getIntrinsicWidth() * this.f12093a.getIntrinsicHeight() * 4);
    }
}
