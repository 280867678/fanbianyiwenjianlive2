package com.bumptech.glide.load;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;
import java.util.Collection;

/* loaded from: classes.dex */
public class MultiTransformation<T> implements Transformation<T> {

    /* renamed from: a */
    public final Collection<? extends Transformation<T>> f11405a;

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    /* renamed from: a */
    public Resource<T> mo32401a(@NonNull Context context, @NonNull Resource<T> resource, int i, int i2) {
        Resource<T> resource2 = resource;
        for (Transformation<T> transformation : this.f11405a) {
            Resource<T> a = transformation.mo32401a(context, resource2, i, i2);
            if (resource2 != null && !resource2.equals(resource) && !resource2.equals(a)) {
                resource2.mo32404a();
            }
            resource2 = a;
        }
        return resource2;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof MultiTransformation) {
            return this.f11405a.equals(((MultiTransformation) obj).f11405a);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f11405a.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        for (Transformation<T> transformation : this.f11405a) {
            transformation.mo32114a(messageDigest);
        }
    }
}
