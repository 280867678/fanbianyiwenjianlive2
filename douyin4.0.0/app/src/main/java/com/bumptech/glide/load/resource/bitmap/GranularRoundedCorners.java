package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.util.C2281l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.t */
/* loaded from: classes.dex */
public final class GranularRoundedCorners extends BitmapTransformation {

    /* renamed from: c */
    private static final String f13967c = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";

    /* renamed from: d */
    private static final byte[] f13968d = f13967c.getBytes(f13401b);

    /* renamed from: e */
    private final float f13969e;

    /* renamed from: f */
    private final float f13970f;

    /* renamed from: g */
    private final float f13971g;

    /* renamed from: h */
    private final float f13972h;

    public GranularRoundedCorners(float f, float f2, float f3, float f4) {
        this.f13969e = f;
        this.f13970f = f2;
        this.f13971g = f3;
        this.f13972h = f4;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo27766a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m27855a(eVar, bitmap, this.f13969e, this.f13970f, this.f13971g, this.f13972h);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof GranularRoundedCorners)) {
            return false;
        }
        GranularRoundedCorners tVar = (GranularRoundedCorners) obj;
        return this.f13969e == tVar.f13969e && this.f13970f == tVar.f13970f && this.f13971g == tVar.f13971g && this.f13972h == tVar.f13972h;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return C2281l.m27315a(this.f13972h, C2281l.m27315a(this.f13971g, C2281l.m27315a(this.f13970f, C2281l.m27300b(f13967c.hashCode(), C2281l.m27316a(this.f13969e)))));
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f13968d);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f13969e).putFloat(this.f13970f).putFloat(this.f13971g).putFloat(this.f13972h).array());
    }
}
