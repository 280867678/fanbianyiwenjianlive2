package com.hex.wanshiwu.v2.core.glide.p346bl;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.bl.BLModelLoader */
/* loaded from: classes2.dex */
public class BLModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29042a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.bl.BLModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29043a;

        /* renamed from: b */
        public Call.Factory f29044b;

        public Factory() {
            this(m14587b());
        }

        /* renamed from: b */
        public static Call.Factory m14587b() {
            if (f29043a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29043a == null) {
                        f29043a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29043a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new BLModelLoader(this.f29044b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29044b = factory;
        }
    }

    public BLModelLoader(Call.Factory factory) {
        this.f29042a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("BL210526:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new BLStreamFetcher(this.f29042a, BLImageUtil.m14590b(str)));
    }
}
