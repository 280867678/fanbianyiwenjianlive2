package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

@Deprecated
/* renamed from: jp.wasabeef.glide.transformations.e */
/* loaded from: classes2.dex */
public class CropCircleTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35350c = 1;

    /* renamed from: d */
    private static final String f35351d = "jp.wasabeef.glide.transformations.CropCircleTransformation.1";

    public String toString() {
        return "CropCircleTransformation()";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m27845d(eVar, bitmap, i, i2);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof CropCircleTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35351d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f35351d.getBytes(f13401b));
    }
}
