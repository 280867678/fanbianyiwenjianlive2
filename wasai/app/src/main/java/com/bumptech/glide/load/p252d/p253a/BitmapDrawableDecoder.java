package com.bumptech.glide.load.p252d.p253a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.C2725j;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.d.a.a */
/* loaded from: classes.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final ResourceDecoder<DataType, Bitmap> f14193a;

    /* renamed from: b */
    private final Resources f14194b;

    public BitmapDrawableDecoder(Resources resources, ResourceDecoder<DataType, Bitmap> kVar) {
        this.f14194b = (Resources) C2725j.m11214a(resources);
        this.f14193a = (ResourceDecoder) C2725j.m11214a(kVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo10474a(DataType datatype, Options jVar) throws IOException {
        return this.f14193a.mo10474a(datatype, jVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo10475a(DataType datatype, int i, int i2, Options jVar) throws IOException {
        return LazyBitmapDrawableResource.m10631a(this.f14194b, this.f14193a.mo10475a(datatype, i, i2, jVar));
    }
}
