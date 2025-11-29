package com.bumptech.glide.load.p285q.p288f;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p279o.AbstractC3731v;

/* renamed from: com.bumptech.glide.load.q.f.d */
/* loaded from: classes.dex */
final class C3895d extends AbstractC3893b<Drawable> {
    private C3895d(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static AbstractC3731v<Drawable> m14316d(Drawable drawable) {
        if (drawable != null) {
            return new C3895d(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<Drawable> mo14280c() {
        return this.f14810a.getClass();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return Math.max(1, this.f14810a.getIntrinsicWidth() * this.f14810a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
    }
}
