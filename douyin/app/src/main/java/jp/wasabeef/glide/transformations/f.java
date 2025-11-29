package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.resource.bitmap.e0;
import java.security.MessageDigest;

/* compiled from: CropSquareTransformation.java */
/* loaded from: classes2.dex */
public class f extends a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f9823d = 1;
    private static final String e = "jp.wasabeef.glide.transformations.CropSquareTransformation.1";

    /* renamed from: c  reason: collision with root package name */
    private int f9824c;

    @Override // jp.wasabeef.glide.transformations.a
    protected Bitmap a(@NonNull Context context, @NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        this.f9824c = Math.max(i, i2);
        int i3 = this.f9824c;
        return e0.a(eVar, bitmap, i3, i3);
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        return (obj instanceof f) && ((f) obj).f9824c == this.f9824c;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public int hashCode() {
        return e.hashCode() + (this.f9824c * 10);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.f9824c + ")";
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((e + this.f9824c).getBytes(c.f3727b));
    }
}
