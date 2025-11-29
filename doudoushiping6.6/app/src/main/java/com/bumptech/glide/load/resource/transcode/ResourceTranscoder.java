package com.bumptech.glide.load.resource.transcode;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes3.dex */
public interface ResourceTranscoder<Z, R> {
    @AbstractC0209ag
    Resource<R> transcode(@AbstractC0208af Resource<Z> resource, @AbstractC0208af Options options);
}
