package com.hex.wanshiwu.v2.core.glide.base64;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.base64.Base64ModelLoader */
/* loaded from: classes2.dex */
public class Base64ModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29032a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.base64.Base64ModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29033a;

        /* renamed from: b */
        public Call.Factory f29034b;

        public Factory() {
            this(m14594b());
        }

        /* renamed from: b */
        public static Call.Factory m14594b() {
            if (f29033a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29033a == null) {
                        f29033a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29033a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new Base64ModelLoader(this.f29034b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29034b = factory;
        }
    }

    public Base64ModelLoader(Call.Factory factory) {
        this.f29032a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return Base64ImgUtil.m14599a(str);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new Base64StreamFetcher(this.f29032a, Base64ImgUtil.m14597c(str)));
    }
}
