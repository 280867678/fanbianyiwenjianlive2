package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.util.Preconditions;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.load.resource.bitmap.RoundedCorners */
/* loaded from: classes.dex */
public final class RoundedCorners extends BitmapTransformation {

    /* renamed from: ID */
    private static final String f59572ID = "RoundedCorners";
    private static final byte[] ID_BYTES = f59572ID.getBytes(CHARSET);
    private final int roundingRadius;

    public RoundedCorners(int i) {
        Preconditions.checkArgument(i > 0, "roundingRadius must be greater than 0.");
        this.roundingRadius = i;
    }

    @Override // p477jc.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(@AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        return TransformationUtils.roundedCorners(bitmapPool, bitmap, this.roundingRadius);
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.roundingRadius == ((RoundedCorners) obj).roundingRadius;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return Util.hashCode(f59572ID.hashCode(), Util.hashCode(this.roundingRadius));
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.roundingRadius).array());
    }
}
