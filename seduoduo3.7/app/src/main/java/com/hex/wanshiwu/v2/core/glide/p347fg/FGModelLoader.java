package com.hex.wanshiwu.v2.core.glide.p347fg;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.fg.FGModelLoader */
/* loaded from: classes2.dex */
public class FGModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29053a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.fg.FGModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29054a;

        /* renamed from: b */
        public Call.Factory f29055b;

        public Factory() {
            this(m14578b());
        }

        /* renamed from: b */
        public static Call.Factory m14578b() {
            if (f29054a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29054a == null) {
                        f29054a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29054a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new FGModelLoader(this.f29055b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29055b = factory;
        }
    }

    public FGModelLoader(Call.Factory factory) {
        this.f29053a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("FiftyGrey:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new FGStreamFetcher(this.f29053a, FGImageUtil.m14581c(str)));
    }
}
