package com.hex.wanshiwu.v2.core.glide.p350md;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.md.MDModelLoader */
/* loaded from: classes2.dex */
public class MDModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29093a;

    /* renamed from: b */
    public int f29094b = 5;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.md.MDModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29095a;

        /* renamed from: b */
        public Call.Factory f29096b;

        public Factory() {
            this(m14566b());
        }

        /* renamed from: b */
        public static Call.Factory m14566b() {
            if (f29095a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29095a == null) {
                        f29095a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29095a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new MDModelLoader(this.f29096b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29096b = factory;
        }
    }

    public MDModelLoader(Call.Factory factory) {
        this.f29093a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("MDMD:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new MDStreamFetcher(this.f29093a, str.substring(this.f29094b)));
    }
}
