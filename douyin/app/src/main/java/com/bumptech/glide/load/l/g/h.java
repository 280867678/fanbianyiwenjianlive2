package com.bumptech.glide.load.l.g;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;

/* compiled from: GifFrameResourceDecoder.java */
/* loaded from: classes.dex */
public final class h implements g<GifDecoder, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final e f4046a;

    public h(e eVar) {
        this.f4046a = eVar;
    }

    public boolean a(@NonNull GifDecoder gifDecoder, @NonNull f fVar) {
        return true;
    }

    public u<Bitmap> a(@NonNull GifDecoder gifDecoder, int i, int i2, @NonNull f fVar) {
        return com.bumptech.glide.load.resource.bitmap.g.a(gifDecoder.W(), this.f4046a);
    }
}
