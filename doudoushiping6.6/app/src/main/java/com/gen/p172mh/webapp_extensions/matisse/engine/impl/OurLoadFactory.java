package com.gen.p172mh.webapp_extensions.matisse.engine.impl;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.OurLoadFactory */
/* loaded from: classes3.dex */
class OurLoadFactory implements ModelLoaderFactory<GlideUrl, InputStream> {
    @Override // com.bumptech.glide.load.model.ModelLoaderFactory
    public void teardown() {
    }

    @Override // com.bumptech.glide.load.model.ModelLoaderFactory
    @AbstractC0208af
    public ModelLoader<GlideUrl, InputStream> build(@AbstractC0208af MultiModelLoaderFactory multiModelLoaderFactory) {
        return new OurModelLoader();
    }
}
