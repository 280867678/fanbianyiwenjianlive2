package p477jc.glide.load.resource.transcode;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.ByteArrayOutputStream;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.resource.bytes.BytesResource;

/* renamed from: jc.glide.load.resource.transcode.BitmapBytesTranscoder */
/* loaded from: classes.dex */
public class BitmapBytesTranscoder implements ResourceTranscoder<Bitmap, byte[]> {
    private final Bitmap.CompressFormat compressFormat;
    private final int quality;

    public BitmapBytesTranscoder() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public BitmapBytesTranscoder(@AbstractC0208af Bitmap.CompressFormat compressFormat, int i) {
        this.compressFormat = compressFormat;
        this.quality = i;
    }

    @Override // p477jc.glide.load.resource.transcode.ResourceTranscoder
    @AbstractC0209ag
    public Resource<byte[]> transcode(@AbstractC0208af Resource<Bitmap> resource, @AbstractC0208af Options options) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        resource.get().compress(this.compressFormat, this.quality, byteArrayOutputStream);
        resource.recycle();
        return new BytesResource(byteArrayOutputStream.toByteArray());
    }
}
