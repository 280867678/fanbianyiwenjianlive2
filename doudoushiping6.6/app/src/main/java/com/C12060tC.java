package com;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* compiled from: ۢۢۢۖۖۢۢۢۢۖۢۢۢۖۢۢۢۢۢۖۢۢۖۖۖۢۢۢۖۢ */
/* renamed from: com.tC */
/* loaded from: classes6.dex */
public class C12060tC extends AbstractC5130fd {

    /* renamed from: b */
    public static final byte[] f40974b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(AbstractC4545dz.f13215a);

    @Override // com.AbstractC5130fd
    /* renamed from: a */
    public Bitmap mo31497a(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2) {
        return C8041lK.m43554b(cIVar, bitmap, i, i2);
    }

    /* renamed from: a */
    public void m31496a(MessageDigest messageDigest) {
        messageDigest.update(f40974b);
    }

    public boolean equals(Object obj) {
        return obj instanceof C12060tC;
    }

    public int hashCode() {
        return -670243078;
    }
}
