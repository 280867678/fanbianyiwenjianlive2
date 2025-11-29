package com.hex.wanshiwu.v2.core.glide.riye;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeImgUtil;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.riye.RiYeModelLoader */
/* loaded from: classes2.dex */
public class RiYeModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29146a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.riye.RiYeModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29147a;

        /* renamed from: b */
        public Call.Factory f29148b;

        public Factory() {
            this(m14542b());
        }

        /* renamed from: b */
        public static Call.Factory m14542b() {
            if (f29147a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29147a == null) {
                        f29147a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29147a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new RiYeModelLoader(this.f29148b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29148b = factory;
        }
    }

    public RiYeModelLoader(Call.Factory factory) {
        this.f29146a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return RiYeImgUtil.f31203a.m11401a(str);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new RiYeStreamFetcher(this.f29146a, RiYeImgUtil.f31203a.m11399c(str)));
    }
}
