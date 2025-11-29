package com.hex.wanshiwu.v2.core.glide.youshou;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouImgUtil;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.youshou.YouShouModelLoader */
/* loaded from: classes2.dex */
public class YouShouModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29190a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.youshou.YouShouModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29191a;

        /* renamed from: b */
        public Call.Factory f29192b;

        public Factory() {
            this(m14520b());
        }

        /* renamed from: b */
        public static Call.Factory m14520b() {
            if (f29191a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29191a == null) {
                        f29191a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29191a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new YouShouModelLoader(this.f29192b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29192b = factory;
        }
    }

    public YouShouModelLoader(Call.Factory factory) {
        this.f29190a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return YouShouImgUtil.f32106a.m9444a(str);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new YouShouStreamFetcher(this.f29190a, YouShouImgUtil.f32106a.m9442c(str)));
    }
}
