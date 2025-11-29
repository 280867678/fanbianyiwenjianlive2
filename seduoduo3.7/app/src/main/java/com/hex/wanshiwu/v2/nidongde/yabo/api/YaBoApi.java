package com.hex.wanshiwu.v2.nidongde.yabo.api;

import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoSearchResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoSecondCategoryAndVideos;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoTag;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideosResponse;
import io.reactivex.Single;
import java.util.List;
import java.util.TreeMap;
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
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: YaBoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.YaBoApi */
/* loaded from: classes2.dex */
public interface YaBoApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31992a = Companion.f31993a;

    /* compiled from: YaBoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.YaBoApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static YaBoApi f31995c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31994b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31993a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31996d = LazyJVM.m4423a(YaBoApi$Companion$retrofitBuilder$2.f31997b);

        @Nullable
        /* renamed from: a */
        public final YaBoApi m9702a() {
            return f31995c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9700b() {
            Retrofit.Builder value = f31996d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9701a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31995c = (YaBoApi) m9700b().m156a(baseUrl).m157a().m167a(YaBoApi.class);
        }
    }

    @GET("/api/v1/video/getsearchkey")
    @NotNull
    /* renamed from: a */
    Single<YaBoResponse<YaBoHotWordsResponse>> m9707a(@HeaderMap @NotNull TreeMap<String, String> treeMap);

    @GET("/api/v1/video/tag")
    @NotNull
    /* renamed from: a */
    Single<YaBoResponse<List<YaBoTag>>> m9706a(@HeaderMap @NotNull TreeMap<String, String> treeMap, @NotNull @Query("jwt") String str, @NotNull @Query("videoSpaceId") String str2);

    @POST("/api/v1/video/videolist")
    @NotNull
    /* renamed from: a */
    Single<YaBoResponse<List<YaBoSecondCategoryAndVideos>>> m9705a(@HeaderMap @NotNull TreeMap<String, String> treeMap, @NotNull @Query("tag") String str, @NotNull @Query("jwt") String str2, @NotNull @Query("videoSpaceId") String str3);

    @POST("/api/v1/video/searchbywords")
    @NotNull
    /* renamed from: a */
    Single<YaBoResponse<YaBoSearchResponse>> m9704a(@HeaderMap @NotNull TreeMap<String, String> treeMap, @NotNull @Query("keyWords") String str, @NotNull @Query("page") String str2, @NotNull @Query("jwt") String str3, @NotNull @Query("videoSpaceId") String str4);

    @POST("/api/v1/video/list")
    @NotNull
    /* renamed from: a */
    Single<YaBoResponse<YaBoVideosResponse>> m9703a(@HeaderMap @NotNull TreeMap<String, String> treeMap, @NotNull @Query("sortId") String str, @NotNull @Query("tagId") String str2, @NotNull @Query("page") String str3, @NotNull @Query("jwt") String str4, @NotNull @Query("videoSpaceId") String str5);
}
