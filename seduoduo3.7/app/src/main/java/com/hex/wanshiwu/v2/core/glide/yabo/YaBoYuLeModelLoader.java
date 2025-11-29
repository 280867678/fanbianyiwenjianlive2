package com.hex.wanshiwu.v2.core.glide.yabo;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.yabo.YaBoYuLeModelLoader */
/* loaded from: classes2.dex */
public class YaBoYuLeModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29186a;

    /* renamed from: b */
    public int f29187b = 9;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.yabo.YaBoYuLeModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29188a;

        /* renamed from: b */
        public Call.Factory f29189b;

        public Factory() {
            this(m14527b());
        }

        /* renamed from: b */
        public static Call.Factory m14527b() {
            if (f29188a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29188a == null) {
                        f29188a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29188a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new YaBoYuLeModelLoader(this.f29189b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29189b = factory;
        }
    }

    public YaBoYuLeModelLoader(Call.Factory factory) {
        this.f29186a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("YABOYULE:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new YaBoStreamFetcher(this.f29186a, str.substring(this.f29187b)));
    }
}
