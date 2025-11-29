package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

@Deprecated
/* renamed from: jp.wasabeef.glide.transformations.e */
/* loaded from: classes2.dex */
public class CropCircleTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31838c = 1;

    /* renamed from: d */
    private static final String f31839d = "jp.wasabeef.glide.transformations.CropCircleTransformation.1";

    public String toString() {
        return "CropCircleTransformation()";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m24712d(eVar, bitmap, i, i2);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CropCircleTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31839d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f31839d.getBytes(f11657b));
    }
}
