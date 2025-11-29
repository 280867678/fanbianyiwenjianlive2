package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;

/* renamed from: com.bumptech.glide.load.q.d.w */
/* loaded from: classes.dex */
public final class C3883w implements AbstractC3617l<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    private final C3869n f14794a;

    public C3883w(C3869n c3869n) {
        this.f14794a = c3869n;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C3615j c3615j) {
        return this.f14794a.m14394d(parcelFileDescriptor, i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(ParcelFileDescriptor parcelFileDescriptor, C3615j c3615j) {
        return this.f14794a.m14383o(parcelFileDescriptor);
    }
}
