package com.bumptech.glide.load.p252d.p253a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.p245b.Initializable;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.load.d.a.r */
/* loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements Initializable, Resource<BitmapDrawable> {

    /* renamed from: a */
    private final Resources f14243a;

    /* renamed from: b */
    private final Resource<Bitmap> f14244b;

    /* renamed from: a */
    public static Resource<BitmapDrawable> m10631a(Resources resources, Resource<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, vVar);
    }

    private LazyBitmapDrawableResource(Resources resources, Resource<Bitmap> vVar) {
        this.f14243a = (Resources) C2725j.m11214a(resources);
        this.f14244b = (Resource) C2725j.m11214a(vVar);
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<BitmapDrawable> mo10529c() {
        return BitmapDrawable.class;
    }

    /* renamed from: b */
    public BitmapDrawable mo10575d() {
        return new BitmapDrawable(this.f14243a, this.f14244b.mo10575d());
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return this.f14244b.mo10528e();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public void mo10527f() {
        this.f14244b.mo10527f();
    }

    @Override // com.bumptech.glide.load.p245b.Initializable
    /* renamed from: a */
    public void mo10530a() {
        Resource<Bitmap> vVar = this.f14244b;
        if (vVar instanceof Initializable) {
            ((Initializable) vVar).mo10530a();
        }
    }
}
