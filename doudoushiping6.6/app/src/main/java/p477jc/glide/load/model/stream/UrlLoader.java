package p477jc.glide.load.model.stream;

import android.support.annotation.AbstractC0208af;
import java.io.InputStream;
import java.net.URL;
import p477jc.glide.load.Options;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.load.model.ModelLoaderFactory;
import p477jc.glide.load.model.MultiModelLoaderFactory;

/* renamed from: jc.glide.load.model.stream.UrlLoader */
/* loaded from: classes.dex */
public class UrlLoader implements ModelLoader<URL, InputStream> {
    private final ModelLoader<GlideUrl, InputStream> glideUrlLoader;

    public boolean handles(@AbstractC0208af URL url) {
        return true;
    }

    public UrlLoader(ModelLoader<GlideUrl, InputStream> modelLoader) {
        this.glideUrlLoader = modelLoader;
    }

    public ModelLoader.LoadData<InputStream> buildLoadData(@AbstractC0208af URL url, int i, int i2, @AbstractC0208af Options options) {
        return this.glideUrlLoader.buildLoadData(new GlideUrl(url), i, i2, options);
    }

    /* renamed from: jc.glide.load.model.stream.UrlLoader$StreamFactory */
    /* loaded from: classes.dex */
    public static class StreamFactory implements ModelLoaderFactory<URL, InputStream> {
        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<URL, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new UrlLoader(multiModelLoaderFactory.build(GlideUrl.class, InputStream.class));
        }
    }
}
