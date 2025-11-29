package org.xutils.image;

/* access modifiers changed from: package-private */
public interface ReusableDrawable {
    MemCacheKey getMemCacheKey();

    void setMemCacheKey(MemCacheKey memCacheKey);
}
