package p477jc.glide.signature;

import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.load.Key;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.signature.ObjectKey */
/* loaded from: classes.dex */
public final class ObjectKey implements Key {
    private final Object object;

    public ObjectKey(@AbstractC0208af Object obj) {
        this.object = Preconditions.checkNotNull(obj);
    }

    public String toString() {
        return "ObjectKey{object=" + this.object + '}';
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.object.equals(((ObjectKey) obj).object);
        }
        return false;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return this.object.hashCode();
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        messageDigest.update(this.object.toString().getBytes(CHARSET));
    }
}
