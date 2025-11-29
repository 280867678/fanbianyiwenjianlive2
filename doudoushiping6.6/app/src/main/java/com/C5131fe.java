package com;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* compiled from: ۖۢۖۢۖۖۖۖۢۢۖۢۖۖۢۢۖۢۖۢۖۖۖۢۖۖۖۢۢۢ */
/* renamed from: com.fe */
/* loaded from: classes6.dex */
public class C5131fe extends AbstractC5130fd {

    /* renamed from: b */
    public static final byte[] f15147b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(AbstractC4545dz.f13215a);

    @Override // com.AbstractC5130fd
    /* renamed from: a */
    public Bitmap mo31497a(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2) {
        return C8041lK.m43553c(cIVar, bitmap, i, i2);
    }

    /* renamed from: a */
    public void m52500a(MessageDigest messageDigest) {
        messageDigest.update(f15147b);
    }

    public boolean equals(Object obj) {
        return obj instanceof C5131fe;
    }

    public int hashCode() {
        return 1572326941;
    }
}
