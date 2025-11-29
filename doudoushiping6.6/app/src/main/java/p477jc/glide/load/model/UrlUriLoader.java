package p477jc.glide.load.model;

import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p477jc.glide.load.Options;
import p477jc.glide.load.model.ModelLoader;

/* renamed from: jc.glide.load.model.UrlUriLoader */
/* loaded from: classes.dex */
public class UrlUriLoader<Data> implements ModelLoader<Uri, Data> {
    private static final Set<String> SCHEMES = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    private final ModelLoader<GlideUrl, Data> urlLoader;

    public UrlUriLoader(ModelLoader<GlideUrl, Data> modelLoader) {
        this.urlLoader = modelLoader;
    }

    public ModelLoader.LoadData<Data> buildLoadData(@AbstractC0208af Uri uri, int i, int i2, @AbstractC0208af Options options) {
        return this.urlLoader.buildLoadData(new GlideUrl(uri.toString()), i, i2, options);
    }

    public boolean handles(@AbstractC0208af Uri uri) {
        return SCHEMES.contains(uri.getScheme());
    }

    /* renamed from: jc.glide.load.model.UrlUriLoader$StreamFactory */
    /* loaded from: classes.dex */
    public static class StreamFactory implements ModelLoaderFactory<Uri, InputStream> {
        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<Uri, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new UrlUriLoader(multiModelLoaderFactory.build(GlideUrl.class, InputStream.class));
        }
    }
}
