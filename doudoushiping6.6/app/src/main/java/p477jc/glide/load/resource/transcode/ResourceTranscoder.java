package p477jc.glide.load.resource.transcode;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.resource.transcode.ResourceTranscoder */
/* loaded from: classes.dex */
public interface ResourceTranscoder<Z, R> {
    @AbstractC0209ag
    Resource<R> transcode(@AbstractC0208af Resource<Z> resource, @AbstractC0208af Options options);
}
