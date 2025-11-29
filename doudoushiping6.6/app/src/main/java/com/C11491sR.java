package com;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* compiled from: ۖۖۢۢۢۢۖۢۖۖۢۢۖۢۖۢۖۖۖۢۢۢۢۖۖۖۢۖۢۖ */
/* renamed from: com.sR */
/* loaded from: classes6.dex */
public class C11491sR extends AbstractC5130fd {

    /* renamed from: b */
    public static final byte[] f39324b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(AbstractC4545dz.f13215a);

    @Override // com.AbstractC5130fd
    /* renamed from: a */
    public Bitmap mo31497a(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2) {
        return C8041lK.m43555a(cIVar, bitmap, i, i2);
    }

    /* renamed from: a */
    public void m33442a(MessageDigest messageDigest) {
        messageDigest.update(f39324b);
    }

    public boolean equals(Object obj) {
        return obj instanceof C11491sR;
    }

    public int hashCode() {
        return -599754482;
    }
}
