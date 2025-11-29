package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ac */
/* loaded from: classes.dex */
public final class RoundedCorners extends BitmapTransformation {

    /* renamed from: c */
    private static final String f12145c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* renamed from: d */
    private static final byte[] f12146d = f12145c.getBytes(f11657b);

    /* renamed from: e */
    private final int f12147e;

    public RoundedCorners(int i) {
        C1995k.m24185a(i > 0, "roundingRadius must be greater than 0.");
        this.f12147e = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo24633a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m24715b(eVar, bitmap, this.f12147e);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.f12147e == ((RoundedCorners) obj).f12147e;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return C1996l.m24167b(f12145c.hashCode(), C1996l.m24168b(this.f12147e));
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f12146d);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f12147e).array());
    }
}
