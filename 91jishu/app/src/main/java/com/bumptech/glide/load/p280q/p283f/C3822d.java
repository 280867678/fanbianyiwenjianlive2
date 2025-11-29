package com.bumptech.glide.load.p280q.p283f;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p274o.AbstractC3658v;

/* renamed from: com.bumptech.glide.load.q.f.d */
/* loaded from: classes.dex */
final class C3822d extends AbstractC3820b<Drawable> {
    private C3822d(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static AbstractC3658v<Drawable> m13405d(Drawable drawable) {
        if (drawable != null) {
            return new C3822d(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<Drawable> mo13369c() {
        return this.f14637a.getClass();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return Math.max(1, this.f14637a.getIntrinsicWidth() * this.f14637a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public void recycle() {
    }
}
