package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1995k;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.resource.bitmap.a */
/* loaded from: classes.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final ResourceDecoder<DataType, Bitmap> f12138a;

    /* renamed from: b */
    private final Resources f12139b;

    public BitmapDrawableDecoder(Context context, ResourceDecoder<DataType, Bitmap> gVar) {
        this(context.getResources(), gVar);
    }

    @Deprecated
    public BitmapDrawableDecoder(Resources resources, BitmapPool eVar, ResourceDecoder<DataType, Bitmap> gVar) {
        this(resources, gVar);
    }

    public BitmapDrawableDecoder(@NonNull Resources resources, @NonNull ResourceDecoder<DataType, Bitmap> gVar) {
        this.f12139b = (Resources) C1995k.m24189a(resources);
        this.f12138a = (ResourceDecoder) C1995k.m24189a(gVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo24532a(@NonNull DataType datatype, @NonNull Options fVar) throws IOException {
        return this.f12138a.mo24532a(datatype, fVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo24533a(@NonNull DataType datatype, int i, int i2, @NonNull Options fVar) throws IOException {
        return LazyBitmapDrawableResource.m24619a(this.f12139b, this.f12138a.mo24533a(datatype, i, i2, fVar));
    }
}
