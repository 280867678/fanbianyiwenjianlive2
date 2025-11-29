package com.bumptech.glide.load.resource.p147e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.LazyBitmapDrawableResource;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.resource.e.b */
/* loaded from: classes.dex */
public class BitmapDrawableTranscoder implements ResourceTranscoder<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    private final Resources f12321a;

    public BitmapDrawableTranscoder(@NonNull Context context) {
        this(context.getResources());
    }

    @Deprecated
    public BitmapDrawableTranscoder(@NonNull Resources resources, BitmapPool eVar) {
        this(resources);
    }

    public BitmapDrawableTranscoder(@NonNull Resources resources) {
        this.f12321a = (Resources) C1995k.m24189a(resources);
    }

    @Override // com.bumptech.glide.load.resource.p147e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<BitmapDrawable> mo24525a(@NonNull Resource<Bitmap> uVar, @NonNull Options fVar) {
        return LazyBitmapDrawableResource.m24619a(this.f12321a, uVar);
    }
}
