package com.bumptech.glide.integration.okhttp3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* loaded from: classes.dex */
public class OkHttpUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public final Call.Factory f11377a;

    /* loaded from: classes.dex */
    public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        public static volatile Call.Factory f11378a;

        /* renamed from: b */
        public final Call.Factory f11379b;

        public Factory() {
            this(m33036b());
        }

        /* renamed from: b */
        public static Call.Factory m33036b() {
            if (f11378a == null) {
                synchronized (Factory.class) {
                    if (f11378a == null) {
                        f11378a = new OkHttpClient();
                    }
                }
            }
            return f11378a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new OkHttpUrlLoader(this.f11379b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(@NonNull Call.Factory factory) {
            this.f11379b = factory;
        }
    }

    public OkHttpUrlLoader(@NonNull Call.Factory factory) {
        this.f11377a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull GlideUrl glideUrl) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<InputStream> mo14525a(@NonNull GlideUrl glideUrl, int i, int i2, @NonNull Options options) {
        return new ModelLoader.LoadData<>(glideUrl, new OkHttpStreamFetcher(this.f11377a, glideUrl));
    }
}
