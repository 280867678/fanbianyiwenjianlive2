package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public class BitmapResource implements Resource<Bitmap>, Initializable {

    /* renamed from: a */
    public final Bitmap f11947a;

    /* renamed from: b */
    public final BitmapPool f11948b;

    public BitmapResource(@NonNull Bitmap bitmap, @NonNull BitmapPool bitmapPool) {
        Preconditions.m32080a(bitmap, "Bitmap must not be null");
        this.f11947a = bitmap;
        Preconditions.m32080a(bitmapPool, "BitmapPool must not be null");
        this.f11948b = bitmapPool;
    }

    @Nullable
    /* renamed from: a */
    public static BitmapResource m32576a(@Nullable Bitmap bitmap, @NonNull BitmapPool bitmapPool) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, bitmapPool);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: b */
    public Class<Bitmap> mo32403b() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: c */
    public void mo32402c() {
        this.f11947a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return Util.m32069a(this.f11947a);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a */
    public void mo32404a() {
        this.f11948b.mo32526a(this.f11947a);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    public Bitmap get() {
        return this.f11947a;
    }
}
