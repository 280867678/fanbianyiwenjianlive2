package p477jc.glide.load.resource.transcode;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.resource.transcode.UnitTranscoder */
/* loaded from: classes.dex */
public class UnitTranscoder<Z> implements ResourceTranscoder<Z, Z> {
    private static final UnitTranscoder<?> UNIT_TRANSCODER = new UnitTranscoder<>();

    @Override // p477jc.glide.load.resource.transcode.ResourceTranscoder
    @AbstractC0209ag
    public Resource<Z> transcode(@AbstractC0208af Resource<Z> resource, @AbstractC0208af Options options) {
        return resource;
    }

    public static <Z> ResourceTranscoder<Z, Z> get() {
        return UNIT_TRANSCODER;
    }
}
