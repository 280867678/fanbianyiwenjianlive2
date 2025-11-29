package com.gen.mh.webapp_extensions.matisse.engine.impl;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;

class OurLoadFactory implements ModelLoaderFactory<GlideUrl, InputStream> {
    public void teardown() {
    }

    @NonNull
    public ModelLoader<GlideUrl, InputStream> build(@NonNull MultiModelLoaderFactory multiModelLoaderFactory) {
        return new OurModelLoader();
    }
}
