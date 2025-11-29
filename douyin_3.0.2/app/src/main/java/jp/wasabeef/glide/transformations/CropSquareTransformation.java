package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

/* renamed from: jp.wasabeef.glide.transformations.f */
/* loaded from: classes2.dex */
public class CropSquareTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31840c = 1;

    /* renamed from: d */
    private static final String f31841d = "jp.wasabeef.glide.transformations.CropSquareTransformation.1";

    /* renamed from: e */
    private int f31842e;

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        this.f31842e = Math.max(i, i2);
        int i3 = this.f31842e;
        return TransformationUtils.m24720a(eVar, bitmap, i3, i3);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.f31842e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof CropSquareTransformation) && ((CropSquareTransformation) obj).f31842e == this.f31842e;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31841d.hashCode() + (this.f31842e * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31841d + this.f31842e).getBytes(f11657b));
    }
}
