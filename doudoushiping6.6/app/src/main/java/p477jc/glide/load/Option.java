package p477jc.glide.load;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.security.MessageDigest;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.Option */
/* loaded from: classes.dex */
public final class Option<T> {
    private static final CacheKeyUpdater<Object> EMPTY_UPDATER = new CacheKeyUpdater<Object>() { // from class: jc.glide.load.Option.1
        @Override // p477jc.glide.load.Option.CacheKeyUpdater
        public void update(@AbstractC0208af byte[] bArr, @AbstractC0208af Object obj, @AbstractC0208af MessageDigest messageDigest) {
        }
    };
    private final CacheKeyUpdater<T> cacheKeyUpdater;
    private final T defaultValue;
    private final String key;
    private volatile byte[] keyBytes;

    /* renamed from: jc.glide.load.Option$CacheKeyUpdater */
    /* loaded from: classes.dex */
    public interface CacheKeyUpdater<T> {
        void update(@AbstractC0208af byte[] bArr, @AbstractC0208af T t, @AbstractC0208af MessageDigest messageDigest);
    }

    @AbstractC0208af
    public static <T> Option<T> memory(@AbstractC0208af String str) {
        return new Option<>(str, null, emptyUpdater());
    }

    @AbstractC0208af
    public static <T> Option<T> memory(@AbstractC0208af String str, @AbstractC0208af T t) {
        return new Option<>(str, t, emptyUpdater());
    }

    @AbstractC0208af
    public static <T> Option<T> disk(@AbstractC0208af String str, @AbstractC0208af CacheKeyUpdater<T> cacheKeyUpdater) {
        return new Option<>(str, null, cacheKeyUpdater);
    }

    @AbstractC0208af
    public static <T> Option<T> disk(@AbstractC0208af String str, @AbstractC0209ag T t, @AbstractC0208af CacheKeyUpdater<T> cacheKeyUpdater) {
        return new Option<>(str, t, cacheKeyUpdater);
    }

    private Option(@AbstractC0208af String str, @AbstractC0209ag T t, @AbstractC0208af CacheKeyUpdater<T> cacheKeyUpdater) {
        this.key = Preconditions.checkNotEmpty(str);
        this.defaultValue = t;
        this.cacheKeyUpdater = (CacheKeyUpdater) Preconditions.checkNotNull(cacheKeyUpdater);
    }

    @AbstractC0209ag
    public T getDefaultValue() {
        return this.defaultValue;
    }

    public void update(@AbstractC0208af T t, @AbstractC0208af MessageDigest messageDigest) {
        this.cacheKeyUpdater.update(getKeyBytes(), t, messageDigest);
    }

    @AbstractC0208af
    private byte[] getKeyBytes() {
        if (this.keyBytes == null) {
            this.keyBytes = this.key.getBytes(Key.CHARSET);
        }
        return this.keyBytes;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.key.equals(((Option) obj).key);
        }
        return false;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    @AbstractC0208af
    private static <T> CacheKeyUpdater<T> emptyUpdater() {
        return (CacheKeyUpdater<T>) EMPTY_UPDATER;
    }

    public String toString() {
        return "Option{key='" + this.key + "'}";
    }
}
