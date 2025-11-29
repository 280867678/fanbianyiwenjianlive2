package com.bumptech.glide.load.p281q.p284f;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p275o.AbstractC3640v;

/* renamed from: com.bumptech.glide.load.q.f.d */
/* loaded from: classes.dex */
final class C3804d extends AbstractC3802b<Drawable> {
    private C3804d(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static AbstractC3640v<Drawable> m16852d(Drawable drawable) {
        if (drawable != null) {
            return new C3804d(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<Drawable> mo6930c() {
        return this.f14631a.getClass();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return Math.max(1, this.f14631a.getIntrinsicWidth() * this.f14631a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
    }
}
