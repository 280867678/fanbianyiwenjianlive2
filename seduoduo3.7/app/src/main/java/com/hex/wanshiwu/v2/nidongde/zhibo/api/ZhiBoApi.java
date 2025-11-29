package com.hex.wanshiwu.v2.nidongde.zhibo.api;

import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategoriesResponse;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategoryContentResponse;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBReMenResponse;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* compiled from: ZhiBoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.ZhiBoApi */
/* loaded from: classes2.dex */
public interface ZhiBoApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f32160a = Companion.f32161a;

    /* compiled from: ZhiBoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.ZhiBoApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static ZhiBoApi f32163c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f32162b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f32161a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f32164d = LazyJVM.m4423a(ZhiBoApi$Companion$retrofitBuilder$2.f32165b);

        @Nullable
        /* renamed from: a */
        public final ZhiBoApi m9294a() {
            return f32163c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9292b() {
            Retrofit.Builder value = f32164d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9293a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f32163c = (ZhiBoApi) m9292b().m156a(baseUrl).m157a().m167a(ZhiBoApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Single<ZBReMenResponse> m9297a(@Url @NotNull String str);

    @GET
    @NotNull
    /* renamed from: b */
    Single<ZBFirstJuHeCategoriesResponse> m9296b(@Url @NotNull String str);

    @GET
    @NotNull
    /* renamed from: c */
    Single<ZBFirstJuHeCategoryContentResponse> m9295c(@Url @NotNull String str);
}
