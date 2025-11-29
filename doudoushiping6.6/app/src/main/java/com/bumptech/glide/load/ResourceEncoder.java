package com.bumptech.glide.load;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes3.dex */
public interface ResourceEncoder<T> extends Encoder<Resource<T>> {
    @AbstractC0208af
    EncodeStrategy getEncodeStrategy(@AbstractC0208af Options options);
}
