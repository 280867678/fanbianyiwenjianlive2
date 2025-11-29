package com.bumptech.glide.load;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* loaded from: classes3.dex */
public interface ResourceDecoder<T, Z> {
    @AbstractC0209ag
    Resource<Z> decode(@AbstractC0208af T t, int i, int i2, @AbstractC0208af Options options) throws IOException;

    boolean handles(@AbstractC0208af T t, @AbstractC0208af Options options) throws IOException;
}
