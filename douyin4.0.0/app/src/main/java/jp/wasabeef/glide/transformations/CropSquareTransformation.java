package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

/* renamed from: jp.wasabeef.glide.transformations.f */
/* loaded from: classes2.dex */
public class CropSquareTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35352c = 1;

    /* renamed from: d */
    private static final String f35353d = "jp.wasabeef.glide.transformations.CropSquareTransformation.1";

    /* renamed from: e */
    private int f35354e;

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        this.f35354e = Math.max(i, i2);
        int i3 = this.f35354e;
        return TransformationUtils.m27853a(eVar, bitmap, i3, i3);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.f35354e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return (obj instanceof CropSquareTransformation) && ((CropSquareTransformation) obj).f35354e == this.f35354e;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35353d.hashCode() + (this.f35354e * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35353d + this.f35354e).getBytes(f13401b));
    }
}
