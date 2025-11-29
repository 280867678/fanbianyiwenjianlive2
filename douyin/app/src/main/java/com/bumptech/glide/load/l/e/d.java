package com.bumptech.glide.load.l.e;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.u;

/* compiled from: NonOwnedDrawableResource.java */
/* loaded from: classes.dex */
final class d extends b<Drawable> {
    private d(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static u<Drawable> a(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new d(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<Drawable> b() {
        return this.o0.getClass();
    }

    @Override // com.bumptech.glide.load.engine.u
    public void recycle() {
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return Math.max(1, this.o0.getIntrinsicWidth() * this.o0.getIntrinsicHeight() * 4);
    }
}
