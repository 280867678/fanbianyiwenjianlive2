package com.hex.wanshiwu.v2.core.glide.p348hx;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXImgUtil;
import java.nio.ByteBuffer;
import okhttp3.Call;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.core.glide.hx.HXModelLoader */
/* loaded from: classes2.dex */
public class HXModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29063a;

    /* renamed from: com.hex.wanshiwu.v2.core.glide.hx.HXModelLoader$Factory */
    /* loaded from: classes2.dex */
    public static class Factory implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: a */
        public static volatile Call.Factory f29064a;

        /* renamed from: b */
        public Call.Factory f29065b;

        public Factory() {
            this(m14575b());
        }

        /* renamed from: b */
        public static Call.Factory m14575b() {
            if (f29064a == null) {
                synchronized (OkHttpUrlLoader.Factory.class) {
                    if (f29064a == null) {
                        f29064a = RetrofitClient.f28656a;
                    }
                }
            }
            return f29064a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ByteBuffer> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new HXModelLoader(this.f29065b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }

        public Factory(Call.Factory factory) {
            this.f29065b = factory;
        }
    }

    public HXModelLoader(Call.Factory factory) {
        this.f29063a = factory;
    }

    @Nullable
    @org.jetbrains.annotations.Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<ByteBuffer> mo14525a(@NonNull @NotNull String str, int i, int i2, @NonNull @NotNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new HXStreamFetcher(this.f29063a, HXImgUtil.m13295e(str)));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull @NotNull String str) {
        return HXImgUtil.m13298b(str);
    }
}
