package com.bumptech.glide.load.p281q.p282d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.q.d.a */
/* loaded from: classes.dex */
public class C3739a<DataType> implements AbstractC3526l<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final AbstractC3526l<DataType, Bitmap> f14532a;

    /* renamed from: b */
    private final Resources f14533b;

    public C3739a(Resources resources, AbstractC3526l<DataType, Bitmap> abstractC3526l) {
        this.f14533b = (Resources) C3938j.m17439d(resources);
        this.f14532a = (AbstractC3526l) C3938j.m17439d(abstractC3526l);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: a */
    public boolean mo6924a(DataType datatype, C3524j c3524j) {
        return this.f14532a.mo6924a(datatype, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: b */
    public AbstractC3640v<BitmapDrawable> mo6925b(DataType datatype, int i, int i2, C3524j c3524j) {
        return C3791v.m16811d(this.f14533b, this.f14532a.mo6925b(datatype, i, i2, c3524j));
    }
}
