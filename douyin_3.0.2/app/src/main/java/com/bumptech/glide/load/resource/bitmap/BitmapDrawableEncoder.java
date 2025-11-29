package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.io.File;

/* renamed from: com.bumptech.glide.load.resource.bitmap.b */
/* loaded from: classes.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {

    /* renamed from: a */
    private final BitmapPool f12179a;

    /* renamed from: b */
    private final ResourceEncoder<Bitmap> f12180b;

    public BitmapDrawableEncoder(BitmapPool eVar, ResourceEncoder<Bitmap> hVar) {
        this.f12179a = eVar;
        this.f12180b = hVar;
    }

    /* renamed from: a */
    public boolean mo24570a(@NonNull Resource<BitmapDrawable> uVar, @NonNull File file, @NonNull Options fVar) {
        return this.f12180b.mo24570a(new BitmapResource(uVar.mo24617d().getBitmap(), this.f12179a), file, fVar);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    @NonNull
    /* renamed from: a */
    public EncodeStrategy mo24571a(@NonNull Options fVar) {
        return this.f12180b.mo24571a(fVar);
    }
}
