package p477jc.glide.signature;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p477jc.glide.load.Key;

/* renamed from: jc.glide.signature.MediaStoreSignature */
/* loaded from: classes.dex */
public class MediaStoreSignature implements Key {
    private final long dateModified;
    @AbstractC0208af
    private final String mimeType;
    private final int orientation;

    public MediaStoreSignature(@AbstractC0209ag String str, long j, int i) {
        this.mimeType = str == null ? "" : str;
        this.dateModified = j;
        this.orientation = i;
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaStoreSignature mediaStoreSignature = (MediaStoreSignature) obj;
        return this.dateModified == mediaStoreSignature.dateModified && this.orientation == mediaStoreSignature.orientation && this.mimeType.equals(mediaStoreSignature.mimeType);
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        long j = this.dateModified;
        return (((this.mimeType.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.orientation;
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.dateModified).putInt(this.orientation).array());
        messageDigest.update(this.mimeType.getBytes(CHARSET));
    }
}
