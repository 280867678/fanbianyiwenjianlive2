package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;

/* renamed from: com.bumptech.glide.load.q.d.w */
/* loaded from: classes.dex */
public final class C3810w implements AbstractC3544l<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    private final C3796n f14621a;

    public C3810w(C3796n c3796n) {
        this.f14621a = c3796n;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C3542j c3542j) {
        return this.f14621a.m13483d(parcelFileDescriptor, i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ParcelFileDescriptor parcelFileDescriptor, C3542j c3542j) {
        return this.f14621a.m13472o(parcelFileDescriptor);
    }
}
