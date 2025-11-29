package com.bumptech.glide.load.p285q.p286d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.load.q.d.a */
/* loaded from: classes.dex */
public class C3830a<DataType> implements AbstractC3617l<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final AbstractC3617l<DataType, Bitmap> f14711a;

    /* renamed from: b */
    private final Resources f14712b;

    public C3830a(Resources resources, AbstractC3617l<DataType, Bitmap> abstractC3617l) {
        this.f14712b = (Resources) C4029j.m13872d(resources);
        this.f14711a = (AbstractC3617l) C4029j.m13872d(abstractC3617l);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: a */
    public boolean mo14254a(DataType datatype, C3615j c3615j) {
        return this.f14711a.mo14254a(datatype, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: b */
    public AbstractC3731v<BitmapDrawable> mo14253b(DataType datatype, int i, int i2, C3615j c3615j) {
        return C3882v.m14346d(this.f14712b, this.f14711a.mo14253b(datatype, i, i2, c3615j));
    }
}
