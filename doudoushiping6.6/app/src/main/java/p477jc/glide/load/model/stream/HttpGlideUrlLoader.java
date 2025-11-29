package p477jc.glide.load.model.stream;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.InputStream;
import p477jc.glide.load.Option;
import p477jc.glide.load.Options;
import p477jc.glide.load.data.HttpUrlFetcher;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.load.model.ModelCache;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.load.model.ModelLoaderFactory;
import p477jc.glide.load.model.MultiModelLoaderFactory;

/* renamed from: jc.glide.load.model.stream.HttpGlideUrlLoader */
/* loaded from: classes.dex */
public class HttpGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {
    public static final Option<Integer> TIMEOUT = Option.memory("HttpGlideUrlLoader.Timeout", 2500);
    @AbstractC0209ag
    private final ModelCache<GlideUrl, GlideUrl> modelCache;

    public boolean handles(@AbstractC0208af GlideUrl glideUrl) {
        return true;
    }

    public HttpGlideUrlLoader() {
        this(null);
    }

    public HttpGlideUrlLoader(@AbstractC0209ag ModelCache<GlideUrl, GlideUrl> modelCache) {
        this.modelCache = modelCache;
    }

    public ModelLoader.LoadData<InputStream> buildLoadData(@AbstractC0208af GlideUrl glideUrl, int i, int i2, @AbstractC0208af Options options) {
        ModelCache<GlideUrl, GlideUrl> modelCache = this.modelCache;
        if (modelCache != null) {
            GlideUrl glideUrl2 = modelCache.get(glideUrl, 0, 0);
            if (glideUrl2 == null) {
                this.modelCache.put(glideUrl, 0, 0, glideUrl);
            } else {
                glideUrl = glideUrl2;
            }
        }
        return new ModelLoader.LoadData<>(glideUrl, new HttpUrlFetcher(glideUrl, ((Integer) options.get(TIMEOUT)).intValue()));
    }

    /* renamed from: jc.glide.load.model.stream.HttpGlideUrlLoader$Factory */
    /* loaded from: classes.dex */
    public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {
        private final ModelCache<GlideUrl, GlideUrl> modelCache = new ModelCache<>(500);

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new HttpGlideUrlLoader(this.modelCache);
        }
    }
}
