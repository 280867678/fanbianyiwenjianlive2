package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.p245b.Resource;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.bumptech.glide.load.h */
/* loaded from: classes.dex */
public class MultiTransformation<T> implements Transformation<T> {

    /* renamed from: b */
    private final Collection<? extends Transformation<T>> f14342b;

    @SafeVarargs
    public MultiTransformation(Transformation<T>... mVarArr) {
        if (mVarArr.length != 0) {
            this.f14342b = Arrays.asList(mVarArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<T> transform(Context context, Resource<T> vVar, int i, int i2) {
        Iterator<? extends Transformation<T>> it2 = this.f14342b.iterator();
        Resource<T> vVar2 = vVar;
        while (it2.hasNext()) {
            Resource<T> transform = ((Transformation) it2.next()).transform(context, vVar2, i, i2);
            if (vVar2 != null && !vVar2.equals(vVar) && !vVar2.equals(transform)) {
                vVar2.mo10527f();
            }
            vVar2 = transform;
        }
        return vVar2;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof MultiTransformation) {
            return this.f14342b.equals(((MultiTransformation) obj).f14342b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f14342b.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        Iterator<? extends Transformation<T>> it2 = this.f14342b.iterator();
        while (it2.hasNext()) {
            ((Transformation) it2.next()).updateDiskCacheKey(messageDigest);
        }
    }
}
