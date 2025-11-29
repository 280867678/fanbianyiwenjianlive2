package com.bumptech.glide.load.resource.p154e;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.p153d.GifDrawable;

/* renamed from: com.bumptech.glide.load.resource.e.c */
/* loaded from: classes.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {

    /* renamed from: a */
    private final BitmapPool f14066a;

    /* renamed from: b */
    private final ResourceTranscoder<Bitmap, byte[]> f14067b;

    /* renamed from: c */
    private final ResourceTranscoder<GifDrawable, byte[]> f14068c;

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    private static Resource<GifDrawable> m27664a(@NonNull Resource<Drawable> uVar) {
        return uVar;
    }

    public DrawableBytesTranscoder(@NonNull BitmapPool eVar, @NonNull ResourceTranscoder<Bitmap, byte[]> eVar2, @NonNull ResourceTranscoder<GifDrawable, byte[]> eVar3) {
        this.f14066a = eVar;
        this.f14067b = eVar2;
        this.f14068c = eVar3;
    }

    @Override // com.bumptech.glide.load.resource.p154e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<byte[]> mo27658a(@NonNull Resource<Drawable> uVar, @NonNull Options fVar) {
        Drawable d = uVar.mo27750d();
        if (d instanceof BitmapDrawable) {
            return this.f14067b.mo27658a(BitmapResource.m27820a(((BitmapDrawable) d).getBitmap(), this.f14066a), fVar);
        }
        if (d instanceof GifDrawable) {
            return this.f14068c.mo27658a(m27664a(uVar), fVar);
        }
        return null;
    }
}
