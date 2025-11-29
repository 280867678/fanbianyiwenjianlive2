package com.bumptech.glide.load.p252d;

import android.content.Context;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.Resource;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.b */
/* loaded from: classes.dex */
public final class UnitTransformation<T> implements Transformation<T> {

    /* renamed from: b */
    private static final Transformation<?> f14273b = new UnitTransformation();

    @Override // com.bumptech.glide.load.Transformation
    public Resource<T> transform(Context context, Resource<T> vVar, int i, int i2) {
        return vVar;
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    /* renamed from: a */
    public static <T> UnitTransformation<T> m10589a() {
        return (UnitTransformation) f14273b;
    }

    private UnitTransformation() {
    }
}
