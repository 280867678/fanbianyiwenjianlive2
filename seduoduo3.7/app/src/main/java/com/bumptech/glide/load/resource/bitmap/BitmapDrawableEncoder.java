package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.File;

/* loaded from: classes.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {

    /* renamed from: a */
    public final BitmapPool f11939a;

    /* renamed from: b */
    public final ResourceEncoder<Bitmap> f11940b;

    public BitmapDrawableEncoder(BitmapPool bitmapPool, ResourceEncoder<Bitmap> resourceEncoder) {
        this.f11939a = bitmapPool;
        this.f11940b = resourceEncoder;
    }

    /* renamed from: a */
    public boolean mo32405a(@NonNull Resource<BitmapDrawable> resource, @NonNull File file, @NonNull Options options) {
        return this.f11940b.mo32405a(new BitmapResource(resource.get().getBitmap(), this.f11939a), file, options);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    @NonNull
    /* renamed from: a */
    public EncodeStrategy mo32407a(@NonNull Options options) {
        return this.f11940b.mo32407a(options);
    }
}
