package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1996l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.t */
/* loaded from: classes.dex */
public final class GranularRoundedCorners extends BitmapTransformation {

    /* renamed from: c */
    private static final String f12223c = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";

    /* renamed from: d */
    private static final byte[] f12224d = f12223c.getBytes(f11657b);

    /* renamed from: e */
    private final float f12225e;

    /* renamed from: f */
    private final float f12226f;

    /* renamed from: g */
    private final float f12227g;

    /* renamed from: h */
    private final float f12228h;

    public GranularRoundedCorners(float f, float f2, float f3, float f4) {
        this.f12225e = f;
        this.f12226f = f2;
        this.f12227g = f3;
        this.f12228h = f4;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo24633a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m24722a(eVar, bitmap, this.f12225e, this.f12226f, this.f12227g, this.f12228h);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GranularRoundedCorners)) {
            return false;
        }
        GranularRoundedCorners tVar = (GranularRoundedCorners) obj;
        return this.f12225e == tVar.f12225e && this.f12226f == tVar.f12226f && this.f12227g == tVar.f12227g && this.f12228h == tVar.f12228h;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return C1996l.m24182a(this.f12228h, C1996l.m24182a(this.f12227g, C1996l.m24182a(this.f12226f, C1996l.m24167b(f12223c.hashCode(), C1996l.m24183a(this.f12225e)))));
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f12224d);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f12225e).putFloat(this.f12226f).putFloat(this.f12227g).putFloat(this.f12228h).array());
    }
}
