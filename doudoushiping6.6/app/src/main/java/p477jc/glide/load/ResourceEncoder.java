package p477jc.glide.load;

import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.ResourceEncoder */
/* loaded from: classes.dex */
public interface ResourceEncoder<T> extends Encoder<Resource<T>> {
    @AbstractC0208af
    EncodeStrategy getEncodeStrategy(@AbstractC0208af Options options);
}
