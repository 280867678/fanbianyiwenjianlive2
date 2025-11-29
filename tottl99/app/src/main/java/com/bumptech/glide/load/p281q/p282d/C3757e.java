package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p275o.AbstractC3635r;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;

/* renamed from: com.bumptech.glide.load.q.d.e */
/* loaded from: classes.dex */
public class C3757e implements AbstractC3640v<Bitmap>, AbstractC3635r {

    /* renamed from: a */
    private final Bitmap f14556a;

    /* renamed from: b */
    private final AbstractC3541e f14557b;

    public C3757e(Bitmap bitmap, AbstractC3541e abstractC3541e) {
        this.f14556a = (Bitmap) C3938j.m17440e(bitmap, "Bitmap must not be null");
        this.f14557b = (AbstractC3541e) C3938j.m17440e(abstractC3541e, "BitmapPool must not be null");
    }

    /* renamed from: d */
    public static C3757e m16693d(Bitmap bitmap, AbstractC3541e abstractC3541e) {
        if (bitmap == null) {
            return null;
        }
        return new C3757e(bitmap, abstractC3541e);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3635r
    /* renamed from: a */
    public void mo6935a() {
        this.f14556a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: b */
    public Bitmap get() {
        return this.f14556a;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<Bitmap> mo6930c() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return C3939k.m17448h(this.f14556a);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
        this.f14557b.mo13046c(this.f14556a);
    }
}
