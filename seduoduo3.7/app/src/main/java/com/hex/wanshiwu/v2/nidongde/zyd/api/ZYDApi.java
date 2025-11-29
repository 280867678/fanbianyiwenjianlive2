package com.hex.wanshiwu.v2.nidongde.zyd.api;

import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDCategoryRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDCategoryVideosRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDLoginRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSearchRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDVideosRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCatesResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDIP;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDLoginResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse;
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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: ZYDApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDApi */
/* loaded from: classes2.dex */
public interface ZYDApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f32171a = Companion.f32172a;

    /* compiled from: ZYDApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static ZYDApi f32174c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f32173b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f32172a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f32175d = LazyJVM.m4423a(ZYDApi$Companion$retrofitBuilder$2.f32176b);

        @Nullable
        /* renamed from: a */
        public final ZYDApi m9268a() {
            return f32174c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9266b() {
            Retrofit.Builder value = f32175d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9267a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f32174c = (ZYDApi) m9266b().m156a(baseUrl).m157a().m167a(ZYDApi.class);
        }
    }

    @POST("/api/v1/search")
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDSearchHotResponse>> m9277a();

    @POST("/api/v1/cate")
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDCatesResponse>> m9276a(@Body @NotNull ZYDCategoryRequest zYDCategoryRequest);

    @POST("/api/v1/video/list")
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDCommonResponse>> m9275a(@Body @NotNull ZYDCategoryVideosRequest zYDCategoryVideosRequest);

    @POST("/api/v1/login")
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDLoginResponse>> m9274a(@Body @NotNull ZYDLoginRequest zYDLoginRequest);

    @POST("/api/v1/search_list")
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDCommonResponse>> m9273a(@Body @NotNull ZYDSearchRequest zYDSearchRequest);

    @POST("/api/v1/news")
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDCommonResponse>> m9272a(@Body @NotNull ZYDVideosRequest zYDVideosRequest);

    @GET
    @NotNull
    /* renamed from: a */
    Single<ZYDResponse<ZYDIP>> m9271a(@Url @NotNull String str);

    @POST("/api/v1/home")
    @NotNull
    /* renamed from: b */
    Single<ZYDResponse<ZYDCommonResponse>> m9270b();

    @POST("/api/v1/ranking")
    @NotNull
    /* renamed from: b */
    Single<ZYDResponse<ZYDCommonResponse>> m9269b(@Body @NotNull ZYDVideosRequest zYDVideosRequest);
}
