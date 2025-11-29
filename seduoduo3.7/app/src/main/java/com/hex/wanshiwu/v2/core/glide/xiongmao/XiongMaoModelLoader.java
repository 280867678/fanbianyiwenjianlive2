package com.hex.wanshiwu.v2.core.glide.xiongmao;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.xiongmao.XiongMaoModelLoader */
/* loaded from: classes2.dex */
public class XiongMaoModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29166a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.xiongmao.XiongMaoModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29167a;

        /* renamed from: b */
        public Call.Factory f29168b;

        public Factory() {
            this(m14534b());
        }

        /* renamed from: b */
        public static Call.Factory m14534b() {
            if (f29167a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29167a == null) {
                        f29167a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29167a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new XiongMaoModelLoader(this.f29168b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29168b = factory;
        }
    }

    public XiongMaoModelLoader(Call.Factory factory) {
        this.f29166a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return XiongMaoImgUtil.f31973a.m9757a(str);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new XiongMaoStreamFetcher(this.f29166a, XiongMaoImgUtil.f31973a.m9755c(str)));
    }
}
