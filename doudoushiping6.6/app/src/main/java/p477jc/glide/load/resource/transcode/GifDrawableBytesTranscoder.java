package p477jc.glide.load.resource.transcode;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.resource.bytes.BytesResource;
import p477jc.glide.load.resource.gif.GifDrawable;
import p477jc.glide.util.ByteBufferUtil;

/* renamed from: jc.glide.load.resource.transcode.GifDrawableBytesTranscoder */
/* loaded from: classes.dex */
public class GifDrawableBytesTranscoder implements ResourceTranscoder<GifDrawable, byte[]> {
    @Override // p477jc.glide.load.resource.transcode.ResourceTranscoder
    @AbstractC0209ag
    public Resource<byte[]> transcode(@AbstractC0208af Resource<GifDrawable> resource, @AbstractC0208af Options options) {
        return new BytesResource(ByteBufferUtil.toBytes(resource.get().getBuffer()));
    }
}
