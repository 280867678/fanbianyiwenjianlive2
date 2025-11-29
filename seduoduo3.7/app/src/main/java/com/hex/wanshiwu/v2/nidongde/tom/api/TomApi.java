package com.hex.wanshiwu.v2.nidongde.tom.api;

import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomCategoryAndTag;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomResponse;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideosResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* compiled from: TomApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.TomApi */
/* loaded from: classes2.dex */
public interface TomApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31447a = Companion.f31448a;

    /* compiled from: TomApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.TomApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static TomApi f31450c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31449b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31448a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31451d = LazyJVM.m4423a(TomApi$Companion$retrofitBuilder$2.f31452b);

        @Nullable
        /* renamed from: a */
        public final TomApi m10862a() {
            return f31450c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10860b() {
            Retrofit.Builder value = f31451d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10861a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31450c = (TomApi) m10860b().m156a(baseUrl).m157a().m167a(TomApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api/getBannerCategories")
    @NotNull
    /* renamed from: a */
    Single<TomResponse<List<TomCategoryAndTag>>> m10867a(@FieldMap @NotNull Map<String, String> map);

    @FormUrlEncoded
    @POST("/api/getSingleBannerCategoryMovies")
    @NotNull
    /* renamed from: b */
    Single<TomResponse<TomVideosResponse>> m10866b(@FieldMap @NotNull Map<String, String> map);

    @FormUrlEncoded
    @POST("/api/movie/movieSearch")
    @NotNull
    /* renamed from: c */
    Single<ZYDResponse<TomVideosResponse>> m10865c(@FieldMap @NotNull Map<String, String> map);

    @FormUrlEncoded
    @POST("/api/tag/getTagMoviesDetail")
    @NotNull
    /* renamed from: d */
    Single<TomResponse<TomVideosResponse>> m10864d(@FieldMap @NotNull Map<String, String> map);

    @FormUrlEncoded
    @POST("/api/tag/getTagsInfo")
    @NotNull
    /* renamed from: e */
    Single<TomResponse<List<TomCategoryAndTag>>> m10863e(@FieldMap @NotNull Map<String, String> map);
}
