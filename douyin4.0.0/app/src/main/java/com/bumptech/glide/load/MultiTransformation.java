package com.bumptech.glide.load;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.bumptech.glide.load.d */
/* loaded from: classes.dex */
public class MultiTransformation<T> implements Transformation<T> {

    /* renamed from: c */
    private final Collection<? extends Transformation<T>> f13402c;

    @SafeVarargs
    public MultiTransformation(@NonNull Transformation<T>... iVarArr) {
        if (iVarArr.length != 0) {
            this.f13402c = Arrays.asList(iVarArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    public MultiTransformation(@NonNull Collection<? extends Transformation<T>> collection) {
        if (!collection.isEmpty()) {
            this.f13402c = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<T> transform(@NonNull Context context, @NonNull Resource<T> uVar, int i, int i2) {
        Iterator<? extends Transformation<T>> it = this.f13402c.iterator();
        Resource<T> uVar2 = uVar;
        while (it.hasNext()) {
            Resource<T> transform = ((Transformation) it.next()).transform(context, uVar2, i, i2);
            if (uVar2 != null && !uVar2.equals(uVar) && !uVar2.equals(transform)) {
                uVar2.mo27699f();
            }
            uVar2 = transform;
        }
        return uVar2;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof MultiTransformation) {
            return this.f13402c.equals(((MultiTransformation) obj).f13402c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return this.f13402c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        Iterator<? extends Transformation<T>> it = this.f13402c.iterator();
        while (it.hasNext()) {
            ((Transformation) it.next()).updateDiskCacheKey(messageDigest);
        }
    }
}
