package com.bumptech.glide.load.resource.p154e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.LazyBitmapDrawableResource;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.resource.e.b */
/* loaded from: classes.dex */
public class BitmapDrawableTranscoder implements ResourceTranscoder<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    private final Resources f14065a;

    public BitmapDrawableTranscoder(@NonNull Context context) {
        this(context.getResources());
    }

    @Deprecated
    public BitmapDrawableTranscoder(@NonNull Resources resources, BitmapPool eVar) {
        this(resources);
    }

    public BitmapDrawableTranscoder(@NonNull Resources resources) {
        this.f14065a = (Resources) C2280k.m27322a(resources);
    }

    @Override // com.bumptech.glide.load.resource.p154e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<BitmapDrawable> mo27658a(@NonNull Resource<Bitmap> uVar, @NonNull Options fVar) {
        return LazyBitmapDrawableResource.m27752a(this.f14065a, uVar);
    }
}
