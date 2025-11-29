package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.util.C2280k;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.resource.bitmap.a */
/* loaded from: classes.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final ResourceDecoder<DataType, Bitmap> f13882a;

    /* renamed from: b */
    private final Resources f13883b;

    public BitmapDrawableDecoder(Context context, ResourceDecoder<DataType, Bitmap> gVar) {
        this(context.getResources(), gVar);
    }

    @Deprecated
    public BitmapDrawableDecoder(Resources resources, BitmapPool eVar, ResourceDecoder<DataType, Bitmap> gVar) {
        this(resources, gVar);
    }

    public BitmapDrawableDecoder(@NonNull Resources resources, @NonNull ResourceDecoder<DataType, Bitmap> gVar) {
        this.f13883b = (Resources) C2280k.m27322a(resources);
        this.f13882a = (ResourceDecoder) C2280k.m27322a(gVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo27665a(@NonNull DataType datatype, @NonNull Options fVar) throws IOException {
        return this.f13882a.mo27665a(datatype, fVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo27666a(@NonNull DataType datatype, int i, int i2, @NonNull Options fVar) throws IOException {
        return LazyBitmapDrawableResource.m27752a(this.f13883b, this.f13882a.mo27666a(datatype, i, i2, fVar));
    }
}
