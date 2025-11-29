package com.bumptech.glide.load.p281q.p287i;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.C3757e;
import com.bumptech.glide.load.p281q.p286h.C3813c;

/* renamed from: com.bumptech.glide.load.q.i.c */
/* loaded from: classes.dex */
public final class C3828c implements AbstractC3830e<Drawable, byte[]> {

    /* renamed from: a */
    private final AbstractC3541e f14689a;

    /* renamed from: b */
    private final AbstractC3830e<Bitmap, byte[]> f14690b;

    /* renamed from: c */
    private final AbstractC3830e<C3813c, byte[]> f14691c;

    public C3828c(AbstractC3541e abstractC3541e, AbstractC3830e<Bitmap, byte[]> abstractC3830e, AbstractC3830e<C3813c, byte[]> abstractC3830e2) {
        this.f14689a = abstractC3541e;
        this.f14690b = abstractC3830e;
        this.f14691c = abstractC3830e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static AbstractC3640v<C3813c> m16942b(AbstractC3640v<Drawable> abstractC3640v) {
        return abstractC3640v;
    }

    @Override // com.bumptech.glide.load.p281q.p287i.AbstractC3830e
    /* renamed from: a */
    public AbstractC3640v<byte[]> mo6934a(AbstractC3640v<Drawable> abstractC3640v, C3524j c3524j) {
        Drawable drawable = abstractC3640v.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f14690b.mo6934a(C3757e.m16693d(((BitmapDrawable) drawable).getBitmap(), this.f14689a), c3524j);
        }
        if (!(drawable instanceof C3813c)) {
            return null;
        }
        return this.f14691c.mo6934a(m16942b(abstractC3640v), c3524j);
    }
}
