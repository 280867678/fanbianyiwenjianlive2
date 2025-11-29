package com.hex.wanshiwu.v2.nidongde.lsj.api;

import com.hex.wanshiwu.v2.nidongde.lsj.api.model.request.LSJFetchCategoryVideosRequest;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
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

/* compiled from: LSJApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi */
/* loaded from: classes2.dex */
public interface LSJApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30444a = Companion.f30445a;

    /* compiled from: LSJApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static LSJApi f30447c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30446b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30445a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30448d = LazyJVM.m4423a(LSJApi$Companion$retrofitBuilder$2.f30449b);

        @Nullable
        /* renamed from: a */
        public final LSJApi m12592a() {
            return f30447c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m12590b() {
            Retrofit.Builder value = f30448d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m12591a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30447c = (LSJApi) m12590b().m156a(baseUrl).m157a().m167a(LSJApi.class);
        }
    }

    /* compiled from: LSJApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m12588a(LSJApi lSJApi, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 30;
                }
                if ((i3 & 2) != 0) {
                    i2 = 1;
                }
                return lSJApi.m12604a(i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchActors");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m12584b(LSJApi lSJApi, int i, int i2, int i3, int i4, Object obj) {
            if (obj == null) {
                if ((i4 & 1) != 0) {
                    i = 30;
                }
                if ((i4 & 4) != 0) {
                    i3 = 1;
                }
                return lSJApi.m12596b(i, i2, i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchVideosByActor");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12586a(LSJApi lSJApi, int i, String str, int i2, int i3, int i4, Object obj) {
            if (obj == null) {
                if ((i4 & 1) != 0) {
                    i = 30;
                }
                if ((i4 & 4) != 0) {
                    i2 = 0;
                }
                if ((i4 & 8) != 0) {
                    i3 = 1;
                }
                return lSJApi.m12601a(i, str, i2, i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12589a(LSJApi lSJApi, int i, int i2, int i3, int i4, Object obj) {
            if (obj == null) {
                if ((i4 & 1) != 0) {
                    i = 30;
                }
                if ((i4 & 2) != 0) {
                    i2 = 0;
                }
                if ((i4 & 4) != 0) {
                    i3 = 1;
                }
                return lSJApi.m12603a(i, i2, i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchGoldVideo");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12585a(LSJApi lSJApi, String str, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 2) != 0) {
                    i = 0;
                }
                if ((i3 & 4) != 0) {
                    i2 = 30;
                }
                return lSJApi.m12599a(str, i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchFangYingTingVideo");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12587a(LSJApi lSJApi, int i, int i2, String str, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 30;
                }
                return lSJApi.m12602a(i, i2, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDayVideo");
        }
    }

    @GET("/api/video/searchRecommendHotVideo")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12606a();

    @GET("/api/video/choice/list")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12605a(@Query("choiceType") int i);

    @GET("/api/original/originalGodRecommendList")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12604a(@Query("pageSize") int i, @Query("page") int i2);

    @GET("/api/video/getGoldVideo")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12603a(@Query("pageSize") int i, @Query("lastId") int i2, @Query("sortBy") int i3);

    @GET("/api/video/queryNewVideoMore")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12602a(@Query("pageSize") int i, @Query("page") int i2, @NotNull @Query("recommendDate") String str);

    @GET("/api/video/queryVideoByTitle")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12601a(@Query("pageSize") int i, @NotNull @Query("title") String str, @Query("lastId") int i2, @Query("videoType") int i3);

    @POST("/api/video/queryVideoByChoice")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12600a(@Body @NotNull LSJFetchCategoryVideosRequest lSJFetchCategoryVideosRequest);

    @GET("/api/av/station/getStationsMore")
    @NotNull
    /* renamed from: a */
    Single<LSJEncryptResponse> m12599a(@NotNull @Query("stationId") String str, @Query("lastId") int i, @Query("pageSize") int i2);

    @POST("/api/user/traveler")
    @NotNull
    /* renamed from: a */
    Single<LSJTravelerResponse> m12598a(@Body @NotNull Map<String, String> map);

    @GET("/api/video/hot/list")
    @NotNull
    /* renamed from: b */
    Single<LSJEncryptResponse> m12597b();

    @GET("/api/video/userWorks")
    @NotNull
    /* renamed from: b */
    Single<LSJEncryptResponse> m12596b(@Query("pageSize") int i, @Query("userId") int i2, @Query("page") int i3);

    @GET("/api/video/recommendVideo")
    @NotNull
    /* renamed from: c */
    Single<LSJEncryptResponse> m12595c();

    @GET("/api/av/station/getStations")
    @NotNull
    /* renamed from: d */
    Single<LSJEncryptResponse> m12594d();

    @GET("/api/video/queryNewVideo")
    @NotNull
    /* renamed from: e */
    Single<LSJEncryptResponse> m12593e();
}
