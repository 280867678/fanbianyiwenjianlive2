package com.gen.p172mh.webapp_extensions.matisse.engine.impl;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import java.io.InputStream;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.OurModelLoader */
/* loaded from: classes3.dex */
class OurModelLoader implements ModelLoader<GlideUrl, InputStream> {
    public boolean handles(@AbstractC0208af GlideUrl glideUrl) {
        return true;
    }

    @AbstractC0209ag
    public ModelLoader.LoadData<InputStream> buildLoadData(@AbstractC0208af GlideUrl glideUrl, int i, int i2, @AbstractC0208af Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(glideUrl), new OurDataFetcher(glideUrl));
    }
}
