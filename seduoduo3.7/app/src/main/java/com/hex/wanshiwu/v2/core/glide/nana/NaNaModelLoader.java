package com.hex.wanshiwu.v2.core.glide.nana;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import java.nio.ByteBuffer;
import okhttp3.Call;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.core.glide.nana.NaNaModelLoader */
/* loaded from: classes2.dex */
public class NaNaModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29116a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.nana.NaNaModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29117a;

        /* renamed from: b */
        public Call.Factory f29118b;

        public Factory() {
            this(m14554b());
        }

        /* renamed from: b */
        public static Call.Factory m14554b() {
            if (f29117a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29117a == null) {
                        f29117a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29117a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new NaNaModelLoader(this.f29118b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29118b = factory;
        }
    }

    public NaNaModelLoader(Call.Factory factory) {
        this.f29116a = factory;
    }

    @Nullable
    @org.jetbrains.annotations.Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(@NonNull @NotNull String str, int i, int i2, @NonNull @NotNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new NaNaStreamFetcher(this.f29116a, NaNaImgUtil.m14557c(str)));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull @NotNull String str) {
        return NaNaImgUtil.m14559a(str);
    }
}
