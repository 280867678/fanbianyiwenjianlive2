package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import java.io.File;

/* renamed from: com.bumptech.glide.load.d.a.b */
/* loaded from: classes.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {

    /* renamed from: a */
    private final BitmapPool f14195a;

    /* renamed from: b */
    private final ResourceEncoder<Bitmap> f14196b;

    public BitmapDrawableEncoder(BitmapPool eVar, ResourceEncoder<Bitmap> lVar) {
        this.f14195a = eVar;
        this.f14196b = lVar;
    }

    /* renamed from: a */
    public boolean mo10531a(Resource<BitmapDrawable> vVar, File file, Options jVar) {
        return this.f14196b.mo10531a(new BitmapResource(vVar.mo10575d().getBitmap(), this.f14195a), file, jVar);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    /* renamed from: a */
    public EncodeStrategy mo10473a(Options jVar) {
        return this.f14196b.mo10473a(jVar);
    }
}
