package com.hex.wanshiwu.v2.core.glide.tianmei_fake;

import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.io.InputStream;
import okhttp3.Call;

/* renamed from: com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeModelLoader */
/* loaded from: classes2.dex */
public class TianMeiFakeModelLoader implements ModelLoader<String, InputStream> {

    /* renamed from: a */
    public final Call.Factory f29156a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, InputStream> {

        /* renamed from: a */
        public static volatile Call.Factory f29157a;

        /* renamed from: b */
        public Call.Factory f29158b;

        public Factory() {
            this(m14537b());
        }

        /* renamed from: b */
        public static Call.Factory m14537b() {
            if (f29157a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29157a == null) {
                        f29157a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29157a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, InputStream> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new TianMeiFakeModelLoader(this.f29158b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29158b = factory;
        }
    }

    public TianMeiFakeModelLoader(Call.Factory factory) {
        this.f29156a = factory;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(String str) {
        return str.startsWith("TianMeiFake20211213:");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<InputStream> mo14525a(String str, int i, int i2, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new TianMeiFakeStreamFetcher(this.f29156a, TianMeiFakeImageUtil.m14540b(str)));
    }
}
