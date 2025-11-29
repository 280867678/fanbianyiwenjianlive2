package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.AbstractC3545m;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3497c;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import java.io.File;

/* renamed from: com.bumptech.glide.load.q.d.b */
/* loaded from: classes.dex */
public class C3760b implements AbstractC3545m<BitmapDrawable> {

    /* renamed from: a */
    private final AbstractC3559e f14545a;

    /* renamed from: b */
    private final AbstractC3545m<Bitmap> f14546b;

    public C3760b(AbstractC3559e abstractC3559e, AbstractC3545m<Bitmap> abstractC3545m) {
        this.f14545a = abstractC3559e;
        this.f14546b = abstractC3545m;
    }

    @Override // com.bumptech.glide.load.AbstractC3545m
    /* renamed from: b */
    public EnumC3497c mo13372b(C3542j c3542j) {
        return this.f14546b.mo13372b(c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3498d
    /* renamed from: c */
    public boolean mo13373a(AbstractC3658v<BitmapDrawable> abstractC3658v, File file, C3542j c3542j) {
        return this.f14546b.mo13373a(new C3775e(abstractC3658v.get().getBitmap(), this.f14545a), file, c3542j);
    }
}
