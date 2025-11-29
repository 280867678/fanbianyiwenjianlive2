package com.hex.wanshiwu.v2.core.glide.meimeng;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengModelLoader */
/* loaded from: classes2.dex */
public class MeiMengModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29103a;

    /* renamed from: b */
    public int f29104b = 8;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29105a;

        /* renamed from: b */
        public Call.Factory f29106b;

        public Factory() {
            this(m14563b());
        }

        /* renamed from: b */
        public static Call.Factory m14563b() {
            if (f29105a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29105a == null) {
                        f29105a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29105a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new MeiMengModelLoader(this.f29106b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29106b = factory;
        }
    }

    public MeiMengModelLoader(Call.Factory factory) {
        this.f29103a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("MEIMENG:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new MeiMengStreamFetcher(this.f29103a, str.substring(this.f29104b)));
    }
}
