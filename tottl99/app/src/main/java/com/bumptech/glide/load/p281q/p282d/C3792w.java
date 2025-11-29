package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;

/* renamed from: com.bumptech.glide.load.q.d.w */
/* loaded from: classes.dex */
public final class C3792w implements AbstractC3526l<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    private final C3778n f14615a;

    public C3792w(C3778n c3778n) {
        this.f14615a = c3778n;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C3524j c3524j) {
        return this.f14615a.mo13385d(parcelFileDescriptor, i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ParcelFileDescriptor parcelFileDescriptor, C3524j c3524j) {
        return this.f14615a.mo13388o(parcelFileDescriptor);
    }
}
