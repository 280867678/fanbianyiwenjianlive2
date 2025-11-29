package com.bumptech.glide.load.p285q.p291i;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.C3848e;
import com.bumptech.glide.load.p285q.p290h.C3904c;

/* renamed from: com.bumptech.glide.load.q.i.c */
/* loaded from: classes.dex */
public final class C3919c implements AbstractC3921e<Drawable, byte[]> {

    /* renamed from: a */
    private final AbstractC3632e f14868a;

    /* renamed from: b */
    private final AbstractC3921e<Bitmap, byte[]> f14869b;

    /* renamed from: c */
    private final AbstractC3921e<C3904c, byte[]> f14870c;

    public C3919c(AbstractC3632e abstractC3632e, AbstractC3921e<Bitmap, byte[]> abstractC3921e, AbstractC3921e<C3904c, byte[]> abstractC3921e2) {
        this.f14868a = abstractC3632e;
        this.f14869b = abstractC3921e;
        this.f14870c = abstractC3921e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static AbstractC3731v<C3904c> m14249b(AbstractC3731v<Drawable> abstractC3731v) {
        return abstractC3731v;
    }

    @Override // com.bumptech.glide.load.p285q.p291i.AbstractC3921e
    /* renamed from: a */
    public AbstractC3731v<byte[]> mo14244a(AbstractC3731v<Drawable> abstractC3731v, C3615j c3615j) {
        Drawable drawable = abstractC3731v.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f14869b.mo14244a(C3848e.m14419d(((BitmapDrawable) drawable).getBitmap(), this.f14868a), c3615j);
        }
        if (!(drawable instanceof C3904c)) {
            return null;
        }
        return this.f14870c.mo14244a(m14249b(abstractC3731v), c3615j);
    }
}
