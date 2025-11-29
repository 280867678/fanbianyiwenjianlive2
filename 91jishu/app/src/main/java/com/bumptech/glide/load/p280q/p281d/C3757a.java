package com.bumptech.glide.load.p280q.p281d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.load.q.d.a */
/* loaded from: classes.dex */
public class C3757a<DataType> implements AbstractC3544l<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final AbstractC3544l<DataType, Bitmap> f14538a;

    /* renamed from: b */
    private final Resources f14539b;

    public C3757a(Resources resources, AbstractC3544l<DataType, Bitmap> abstractC3544l) {
        this.f14539b = (Resources) C3956j.m12961d(resources);
        this.f14538a = (AbstractC3544l) C3956j.m12961d(abstractC3544l);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: a */
    public boolean mo13343a(DataType datatype, C3542j c3542j) {
        return this.f14538a.mo13343a(datatype, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: b */
    public AbstractC3658v<BitmapDrawable> mo13342b(DataType datatype, int i, int i2, C3542j c3542j) {
        return C3809v.m13435d(this.f14539b, this.f14538a.mo13342b(datatype, i, i2, c3542j));
    }
}
