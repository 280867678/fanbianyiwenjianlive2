package com.hex.wanshiwu.v2.core.glide.lsj;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.lsj.LSJModelLoader */
/* loaded from: classes2.dex */
public class LSJModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29083a;

    /* renamed from: b */
    public int f29084b = 8;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.lsj.LSJModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29085a;

        /* renamed from: b */
        public Call.Factory f29086b;

        public Factory() {
            this(m14569b());
        }

        /* renamed from: b */
        public static Call.Factory m14569b() {
            if (f29085a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29085a == null) {
                        f29085a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29085a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new LSJModelLoader(this.f29086b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29086b = factory;
        }
    }

    public LSJModelLoader(Call.Factory factory) {
        this.f29083a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("LSJ_IMG:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new LSJStreamFetcher(this.f29083a, str.substring(this.f29084b)));
    }
}
