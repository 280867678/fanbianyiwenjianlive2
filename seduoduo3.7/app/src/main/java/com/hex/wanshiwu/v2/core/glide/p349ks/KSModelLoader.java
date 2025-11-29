package com.hex.wanshiwu.v2.core.glide.p349ks;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.ks.KSModelLoader */
/* loaded from: classes2.dex */
public class KSModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29073a;

    /* renamed from: b */
    public int f29074b = 7;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.ks.KSModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29075a;

        /* renamed from: b */
        public Call.Factory f29076b;

        public Factory() {
            this(m14572b());
        }

        /* renamed from: b */
        public static Call.Factory m14572b() {
            if (f29075a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29075a == null) {
                        f29075a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29075a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new KSModelLoader(this.f29076b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29076b = factory;
        }
    }

    public KSModelLoader(Call.Factory factory) {
        this.f29073a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("KS_IMG:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new KSStreamFetcher(this.f29073a, str.substring(this.f29074b)));
    }
}
