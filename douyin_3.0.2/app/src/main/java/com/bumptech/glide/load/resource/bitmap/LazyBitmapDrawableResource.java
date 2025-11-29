package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.x */
/* loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements Initializable, Resource<BitmapDrawable> {

    /* renamed from: a */
    private final Resources f12248a;

    /* renamed from: b */
    private final Resource<Bitmap> f12249b;

    @Deprecated
    /* renamed from: a */
    public static LazyBitmapDrawableResource m24621a(Context context, Bitmap bitmap) {
        return (LazyBitmapDrawableResource) m24619a(context.getResources(), BitmapResource.m24687a(bitmap, Glide.m25507b(context).m25508b()));
    }

    @Deprecated
    /* renamed from: a */
    public static LazyBitmapDrawableResource m24620a(Resources resources, BitmapPool eVar, Bitmap bitmap) {
        return (LazyBitmapDrawableResource) m24619a(resources, BitmapResource.m24687a(bitmap, eVar));
    }

    @Nullable
    /* renamed from: a */
    public static Resource<BitmapDrawable> m24619a(@NonNull Resources resources, @Nullable Resource<Bitmap> uVar) {
        if (uVar == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, uVar);
    }

    private LazyBitmapDrawableResource(@NonNull Resources resources, @NonNull Resource<Bitmap> uVar) {
        this.f12248a = (Resources) C1995k.m24189a(resources);
        this.f12249b = (Resource) C1995k.m24189a(uVar);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<BitmapDrawable> mo24568c() {
        return BitmapDrawable.class;
    }

    @NonNull
    /* renamed from: b */
    public BitmapDrawable mo24617d() {
        return new BitmapDrawable(this.f12248a, this.f12249b.mo24617d());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return this.f12249b.mo24567e();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
        this.f12249b.mo24566f();
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo24569a() {
        Resource<Bitmap> uVar = this.f12249b;
        if (uVar instanceof Initializable) {
            ((Initializable) uVar).mo24569a();
        }
    }
}
