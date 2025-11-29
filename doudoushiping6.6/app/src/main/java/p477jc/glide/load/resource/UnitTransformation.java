package p477jc.glide.load.resource;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.load.Transformation;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.resource.UnitTransformation */
/* loaded from: classes.dex */
public final class UnitTransformation<T> implements Transformation<T> {
    private static final Transformation<?> TRANSFORMATION = new UnitTransformation();

    @Override // p477jc.glide.load.Transformation
    @AbstractC0208af
    public Resource<T> transform(@AbstractC0208af Context context, @AbstractC0208af Resource<T> resource, int i, int i2) {
        return resource;
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
    }

    @AbstractC0208af
    public static <T> UnitTransformation<T> get() {
        return (UnitTransformation) TRANSFORMATION;
    }

    private UnitTransformation() {
    }
}
