package com.bumptech.glide.load.p280q.p286i;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.C3775e;
import com.bumptech.glide.load.p280q.p285h.C3831c;

/* renamed from: com.bumptech.glide.load.q.i.c */
/* loaded from: classes.dex */
public final class C3846c implements AbstractC3848e<Drawable, byte[]> {

    /* renamed from: a */
    private final AbstractC3559e f14695a;

    /* renamed from: b */
    private final AbstractC3848e<Bitmap, byte[]> f14696b;

    /* renamed from: c */
    private final AbstractC3848e<C3831c, byte[]> f14697c;

    public C3846c(AbstractC3559e abstractC3559e, AbstractC3848e<Bitmap, byte[]> abstractC3848e, AbstractC3848e<C3831c, byte[]> abstractC3848e2) {
        this.f14695a = abstractC3559e;
        this.f14696b = abstractC3848e;
        this.f14697c = abstractC3848e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static AbstractC3658v<C3831c> m13338b(AbstractC3658v<Drawable> abstractC3658v) {
        return abstractC3658v;
    }

    @Override // com.bumptech.glide.load.p280q.p286i.AbstractC3848e
    /* renamed from: a */
    public AbstractC3658v<byte[]> mo13333a(AbstractC3658v<Drawable> abstractC3658v, C3542j c3542j) {
        Drawable drawable = abstractC3658v.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f14696b.mo13333a(C3775e.m13508d(((BitmapDrawable) drawable).getBitmap(), this.f14695a), c3542j);
        }
        if (!(drawable instanceof C3831c)) {
            return null;
        }
        return this.f14697c.mo13333a(m13338b(abstractC3658v), c3542j);
    }
}
