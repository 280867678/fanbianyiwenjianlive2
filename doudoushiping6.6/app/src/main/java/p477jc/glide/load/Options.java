package p477jc.glide.load;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.ArrayMap;
import android.support.p019v4.util.SimpleArrayMap;
import java.security.MessageDigest;
import p477jc.glide.util.CachedHashCodeArrayMap;

/* renamed from: jc.glide.load.Options */
/* loaded from: classes.dex */
public final class Options implements Key {
    private final ArrayMap<Option<?>, Object> values = new CachedHashCodeArrayMap();

    public void putAll(@AbstractC0208af Options options) {
        this.values.putAll((SimpleArrayMap<? extends Option<?>, ? extends Object>) options.values);
    }

    @AbstractC0208af
    public <T> Options set(@AbstractC0208af Option<T> option, @AbstractC0208af T t) {
        this.values.put(option, t);
        return this;
    }

    @AbstractC0209ag
    public <T> T get(@AbstractC0208af Option<T> option) {
        return this.values.containsKey(option) ? (T) this.values.get(option) : option.getDefaultValue();
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.values.equals(((Options) obj).values);
        }
        return false;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return this.values.hashCode();
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        for (int i = 0; i < this.values.size(); i++) {
            updateDiskCacheKey(this.values.keyAt(i), this.values.valueAt(i), messageDigest);
        }
    }

    public String toString() {
        return "Options{values=" + this.values + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void updateDiskCacheKey(@AbstractC0208af Option<T> option, @AbstractC0208af Object obj, @AbstractC0208af MessageDigest messageDigest) {
        option.update(obj, messageDigest);
    }
}
