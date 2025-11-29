package com.bumptech.glide.load.p281q.p287i;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p281q.p282d.C3791v;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.q.i.b */
/* loaded from: classes.dex */
public class C3827b implements AbstractC3830e<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    private final Resources f14688a;

    public C3827b(Resources resources) {
        this.f14688a = (Resources) C3938j.m17439d(resources);
    }

    @Override // com.bumptech.glide.load.p281q.p287i.AbstractC3830e
    /* renamed from: a */
    public AbstractC3640v<BitmapDrawable> mo6934a(AbstractC3640v<Bitmap> abstractC3640v, C3524j c3524j) {
        return C3791v.m16811d(this.f14688a, abstractC3640v);
    }
}
