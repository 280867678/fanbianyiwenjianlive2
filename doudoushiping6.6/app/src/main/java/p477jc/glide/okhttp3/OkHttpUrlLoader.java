package p477jc.glide.okhttp3;

import android.support.annotation.AbstractC0208af;
import java.io.InputStream;
import okhttp3.AbstractC19999e;
import okhttp3.C20164z;
import p477jc.glide.load.Options;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.load.model.ModelLoaderFactory;
import p477jc.glide.load.model.MultiModelLoaderFactory;

/* renamed from: jc.glide.okhttp3.OkHttpUrlLoader */
/* loaded from: classes.dex */
public class OkHttpUrlLoader implements ModelLoader<GlideUrl, InputStream> {
    private final AbstractC19999e.AbstractC20000a client;

    public boolean handles(@AbstractC0208af GlideUrl glideUrl) {
        return true;
    }

    public OkHttpUrlLoader(@AbstractC0208af AbstractC19999e.AbstractC20000a aVar) {
        this.client = aVar;
    }

    public ModelLoader.LoadData<InputStream> buildLoadData(@AbstractC0208af GlideUrl glideUrl, int i, int i2, @AbstractC0208af Options options) {
        return new ModelLoader.LoadData<>(glideUrl, new OkHttpStreamFetcher(this.client, glideUrl));
    }

    /* renamed from: jc.glide.okhttp3.OkHttpUrlLoader$Factory */
    /* loaded from: classes.dex */
    public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {
        private static volatile AbstractC19999e.AbstractC20000a internalClient;
        private final AbstractC19999e.AbstractC20000a client;

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        private static AbstractC19999e.AbstractC20000a getInternalClient() {
            if (internalClient == null) {
                synchronized (Factory.class) {
                    if (internalClient == null) {
                        internalClient = new C20164z();
                    }
                }
            }
            return internalClient;
        }

        public Factory() {
            this(getInternalClient());
        }

        public Factory(@AbstractC0208af AbstractC19999e.AbstractC20000a aVar) {
            this.client = aVar;
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new OkHttpUrlLoader(this.client);
        }
    }
}
