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
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.x */
/* loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements Initializable, Resource<BitmapDrawable> {

    /* renamed from: a */
    private final Resources f13992a;

    /* renamed from: b */
    private final Resource<Bitmap> f13993b;

    @Deprecated
    /* renamed from: a */
    public static LazyBitmapDrawableResource m27754a(Context context, Bitmap bitmap) {
        return (LazyBitmapDrawableResource) m27752a(context.getResources(), BitmapResource.m27820a(bitmap, Glide.m28640b(context).m28641b()));
    }

    @Deprecated
    /* renamed from: a */
    public static LazyBitmapDrawableResource m27753a(Resources resources, BitmapPool eVar, Bitmap bitmap) {
        return (LazyBitmapDrawableResource) m27752a(resources, BitmapResource.m27820a(bitmap, eVar));
    }

    @Nullable
    /* renamed from: a */
    public static Resource<BitmapDrawable> m27752a(@NonNull Resources resources, @Nullable Resource<Bitmap> uVar) {
        if (uVar == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, uVar);
    }

    private LazyBitmapDrawableResource(@NonNull Resources resources, @NonNull Resource<Bitmap> uVar) {
        this.f13992a = (Resources) C2280k.m27322a(resources);
        this.f13993b = (Resource) C2280k.m27322a(uVar);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<BitmapDrawable> mo27701c() {
        return BitmapDrawable.class;
    }

    @NonNull
    /* renamed from: b */
    public BitmapDrawable mo27750d() {
        return new BitmapDrawable(this.f13992a, this.f13993b.mo27750d());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return this.f13993b.mo27700e();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo27699f() {
        this.f13993b.mo27699f();
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo27702a() {
        Resource<Bitmap> uVar = this.f13993b;
        if (uVar instanceof Initializable) {
            ((Initializable) uVar).mo27702a();
        }
    }
}
