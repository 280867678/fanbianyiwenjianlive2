package com.hex.wanshiwu.v2.nidongde.avfan.api;

import com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.AVFFetchCategoryVideoRequest;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.TJJFetchVideoByStyleRequest;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.TJJFetchZhuanTiRequest;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJTravelerResponse;
import io.reactivex.Single;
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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: AVFApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi */
/* loaded from: classes2.dex */
public interface AVFApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29312a = Companion.f29313a;

    /* compiled from: AVFApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static AVFApi f29315c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29314b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29313a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29316d = LazyJVM.m4423a(AVFApi$Companion$retrofitBuilder$2.f29317b);

        @Nullable
        /* renamed from: a */
        public final AVFApi m14248a() {
            return f29315c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m14246b() {
            Retrofit.Builder value = f29316d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m14247a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29315c = (AVFApi) m14246b().m156a(baseUrl).m157a().m167a(AVFApi.class);
        }
    }

    /* compiled from: AVFApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m14244a(AVFApi aVFApi, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 0;
                }
                if ((i3 & 2) != 0) {
                    i2 = 30;
                }
                return aVFApi.m14260a(i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchYuanChuang");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m14241b(AVFApi aVFApi, int i, int i2, int i3, int i4, Object obj) {
            if (obj == null) {
                if ((i4 & 2) != 0) {
                    i2 = 0;
                }
                if ((i4 & 4) != 0) {
                    i3 = 30;
                }
                return aVFApi.m14259a(i, i2, i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchYuanChuangVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m14243a(AVFApi aVFApi, int i, String str, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 30;
                }
                if ((i3 & 4) != 0) {
                    i2 = 0;
                }
                return aVFApi.m14258a(i, str, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m14245a(AVFApi aVFApi, int i, int i2, int i3, int i4, Object obj) {
            if (obj == null) {
                if ((i4 & 2) != 0) {
                    i2 = 0;
                }
                if ((i4 & 4) != 0) {
                    i3 = 30;
                }
                return aVFApi.m14250b(i, i2, i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchHomeMoreVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m14242a(AVFApi aVFApi, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                return aVFApi.m14253a(z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchStyle");
        }
    }

    @GET("/api/video/tags/getTagsByClassify")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14261a(@Query("classifyId") int i);

    @GET("/api/content/getContentList")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14260a(@Query("lastId") int i, @Query("pageSize") int i2);

    @GET("/api/station/queryContentVideo")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14259a(@Query("contentId") int i, @Query("lastId") int i2, @Query("pageSize") int i3);

    @GET("/api/video/queryVideoByTitle")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14258a(@Query("pageSize") int i, @NotNull @Query("title") String str, @Query("lastId") int i2);

    @POST("/api/video/getVideos")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14257a(@Body @NotNull AVFFetchCategoryVideoRequest aVFFetchCategoryVideoRequest);

    @POST("/api/video/brushVideo")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14256a(@Body @NotNull TJJFetchVideoByStyleRequest tJJFetchVideoByStyleRequest);

    @POST("/api/video/queryVideoByChoice")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14255a(@Body @NotNull TJJFetchZhuanTiRequest tJJFetchZhuanTiRequest);

    @POST("/api/user/traveler")
    @NotNull
    /* renamed from: a */
    Single<LSJTravelerResponse> m14254a(@Body @NotNull Map<String, String> map);

    @GET("/api/video/tags/getBrushTags")
    @NotNull
    /* renamed from: a */
    Single<AVFEncryptResponse> m14253a(@Query("hot") boolean z);

    @GET("/api/video/hot/list")
    @NotNull
    /* renamed from: b */
    Single<AVFEncryptResponse> m14252b();

    @GET("/api/station/queryStations")
    @NotNull
    /* renamed from: b */
    Single<AVFEncryptResponse> m14251b(@Query("classifyId") int i);

    @GET("/api/station/queryVideoMore")
    @NotNull
    /* renamed from: b */
    Single<AVFEncryptResponse> m14250b(@Query("stationId") int i, @Query("lastId") int i2, @Query("pageSize") int i3);

    @GET("/api/video/classifyList")
    @NotNull
    /* renamed from: c */
    Single<AVFEncryptResponse> m14249c();
}
