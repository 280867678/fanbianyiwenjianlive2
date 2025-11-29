package com.bumptech.glide.load.p252d.p258f;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p252d.p253a.LazyBitmapDrawableResource;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.load.d.f.b */
/* loaded from: classes.dex */
public class BitmapDrawableTranscoder implements ResourceTranscoder<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    private final Resources f14331a;

    public BitmapDrawableTranscoder(Resources resources) {
        this.f14331a = (Resources) C2725j.m11214a(resources);
    }

    @Override // com.bumptech.glide.load.p252d.p258f.ResourceTranscoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo10491a(Resource<Bitmap> vVar, Options jVar) {
        return LazyBitmapDrawableResource.m10631a(this.f14331a, vVar);
    }
}
