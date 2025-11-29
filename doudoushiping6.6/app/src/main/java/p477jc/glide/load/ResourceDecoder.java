package p477jc.glide.load;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.IOException;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.ResourceDecoder */
/* loaded from: classes.dex */
public interface ResourceDecoder<T, Z> {
    @AbstractC0209ag
    Resource<Z> decode(@AbstractC0208af T t, int i, int i2, @AbstractC0208af Options options) throws IOException;

    boolean handles(@AbstractC0208af T t, @AbstractC0208af Options options) throws IOException;
}
