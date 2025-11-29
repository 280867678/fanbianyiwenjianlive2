package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3570c;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import java.io.File;

/* renamed from: com.bumptech.glide.load.q.d.b */
/* loaded from: classes.dex */
public class C3833b implements AbstractC3618m<BitmapDrawable> {

    /* renamed from: a */
    private final AbstractC3632e f14718a;

    /* renamed from: b */
    private final AbstractC3618m<Bitmap> f14719b;

    public C3833b(AbstractC3632e abstractC3632e, AbstractC3618m<Bitmap> abstractC3618m) {
        this.f14718a = abstractC3632e;
        this.f14719b = abstractC3618m;
    }

    @Override // com.bumptech.glide.load.AbstractC3618m
    /* renamed from: b */
    public EnumC3570c mo14283b(C3615j c3615j) {
        return this.f14719b.mo14283b(c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3571d
    /* renamed from: c */
    public boolean mo14284a(AbstractC3731v<BitmapDrawable> abstractC3731v, File file, C3615j c3615j) {
        return this.f14719b.mo14284a(new C3848e(abstractC3731v.get().getBitmap(), this.f14718a), file, c3615j);
    }
}
