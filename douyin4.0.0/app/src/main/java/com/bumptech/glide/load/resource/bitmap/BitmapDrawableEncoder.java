package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.io.File;

/* renamed from: com.bumptech.glide.load.resource.bitmap.b */
/* loaded from: classes.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {

    /* renamed from: a */
    private final BitmapPool f13923a;

    /* renamed from: b */
    private final ResourceEncoder<Bitmap> f13924b;

    public BitmapDrawableEncoder(BitmapPool eVar, ResourceEncoder<Bitmap> hVar) {
        this.f13923a = eVar;
        this.f13924b = hVar;
    }

    /* renamed from: a */
    public boolean mo27703a(@NonNull Resource<BitmapDrawable> uVar, @NonNull File file, @NonNull Options fVar) {
        return this.f13924b.mo27703a(new BitmapResource(uVar.mo27750d().getBitmap(), this.f13923a), file, fVar);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    @NonNull
    /* renamed from: a */
    public EncodeStrategy mo27704a(@NonNull Options fVar) {
        return this.f13924b.mo27704a(fVar);
    }
}
