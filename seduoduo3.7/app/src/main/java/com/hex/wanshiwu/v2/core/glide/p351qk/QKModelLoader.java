package com.hex.wanshiwu.v2.core.glide.p351qk;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.qk.QKModelLoader */
/* loaded from: classes2.dex */
public class QKModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29136a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.qk.QKModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29137a;

        /* renamed from: b */
        public Call.Factory f29138b;

        public Factory() {
            this(m14545b());
        }

        /* renamed from: b */
        public static Call.Factory m14545b() {
            if (f29137a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29137a == null) {
                        f29137a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29137a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new QKModelLoader(this.f29138b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29138b = factory;
        }
    }

    public QKModelLoader(Call.Factory factory) {
        this.f29136a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("QK20210831:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new QKStreamFetcher(this.f29136a, QKImageUtil.m14548c(str)));
    }
}
