package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.Initializable;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;

/* renamed from: com.bumptech.glide.load.d.a.d */
/* loaded from: classes.dex */
public class BitmapResource implements Initializable, Resource<Bitmap> {

    /* renamed from: a */
    private final Bitmap f14200a;

    /* renamed from: b */
    private final BitmapPool f14201b;

    /* renamed from: a */
    public static BitmapResource m10688a(Bitmap bitmap, BitmapPool eVar) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, eVar);
    }

    public BitmapResource(Bitmap bitmap, BitmapPool eVar) {
        this.f14200a = (Bitmap) C2725j.m11213a(bitmap, "Bitmap must not be null");
        this.f14201b = (BitmapPool) C2725j.m11213a(eVar, "BitmapPool must not be null");
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<Bitmap> mo10529c() {
        return Bitmap.class;
    }

    /* renamed from: b */
    public Bitmap mo10575d() {
        return this.f14200a;
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return C2726k.m11202a(this.f14200a);
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public void mo10527f() {
        this.f14201b.mo10640a(this.f14200a);
    }

    @Override // com.bumptech.glide.load.p245b.Initializable
    /* renamed from: a */
    public void mo10530a() {
        this.f14200a.prepareToDraw();
    }
}
