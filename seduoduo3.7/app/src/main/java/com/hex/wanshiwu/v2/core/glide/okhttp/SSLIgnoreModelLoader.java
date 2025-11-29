package com.hex.wanshiwu.v2.core.glide.okhttp;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.hex.wanshiwu.http.RetrofitClient;
import java.io.InputStream;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.okhttp.SSLIgnoreModelLoader */
/* loaded from: classes2.dex */
public class SSLIgnoreModelLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public final Call.Factory f29126a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.okhttp.SSLIgnoreModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        public static volatile Call.Factory f29127a;

        /* renamed from: b */
        public Call.Factory f29128b;

        public Factory() {
            this(m14551b());
        }

        /* renamed from: b */
        public static Call.Factory m14551b() {
            if (f29127a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29127a == null) {
                        f29127a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29127a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new SSLIgnoreModelLoader(this.f29128b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29128b = factory;
        }
    }

    public SSLIgnoreModelLoader(Call.Factory factory) {
        this.f29126a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(GlideUrl glideUrl) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<InputStream> mo14525a(GlideUrl glideUrl, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(glideUrl, new SSLIgnoreStreamFetcher(this.f29126a, glideUrl));
    }
}
