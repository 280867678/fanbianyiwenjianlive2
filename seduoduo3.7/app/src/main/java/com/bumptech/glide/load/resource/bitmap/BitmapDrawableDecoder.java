package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;

/* loaded from: classes.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {

    /* renamed from: a */
    public final ResourceDecoder<DataType, Bitmap> f11937a;

    /* renamed from: b */
    public final Resources f11938b;

    public BitmapDrawableDecoder(@NonNull Resources resources, @NonNull ResourceDecoder<DataType, Bitmap> resourceDecoder) {
        Preconditions.m32081a(resources);
        this.f11938b = resources;
        Preconditions.m32081a(resourceDecoder);
        this.f11937a = resourceDecoder;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo32371a(@NonNull DataType datatype, @NonNull Options options) throws IOException {
        return this.f11937a.mo32371a(datatype, options);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo32372a(@NonNull DataType datatype, int i, int i2, @NonNull Options options) throws IOException {
        return LazyBitmapDrawableResource.m32505a(this.f11938b, this.f11937a.mo32372a(datatype, i, i2, options));
    }
}
