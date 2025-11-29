package com.hex.wanshiwu.v2.nidongde.xiangyao.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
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
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* compiled from: XiangYaoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi */
/* loaded from: classes2.dex */
public interface XiangYaoApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31775a = Companion.f31776a;

    /* compiled from: XiangYaoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static XiangYaoApi f31778c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31777b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31776a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31779d = LazyJVM.m4423a(XiangYaoApi$Companion$retrofitBuilder$2.f31780b);

        @Nullable
        /* renamed from: a */
        public final XiangYaoApi m10213a() {
            return f31778c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10211b() {
            Retrofit.Builder value = f31779d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10212a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31778c = (XiangYaoApi) m10211b().m156a(baseUrl).m157a().m167a(XiangYaoApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api/getRecommendVideos")
    @NotNull
    /* renamed from: a */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m10218a(@Field("deviceId") @NotNull String str, @Field("page") int i, @Field("versionCode") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api/video/getVideoByTag")
    @NotNull
    /* renamed from: a */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m10217a(@Field("deviceId") @NotNull String str, @Field("page") int i, @Field("tagId") @NotNull String str2, @Field("versionCode") @NotNull String str3);

    @FormUrlEncoded
    @POST("/api/video/videoSearch")
    @NotNull
    /* renamed from: a */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m10216a(@Field("deviceId") @NotNull String str, @Field("keyword") @NotNull String str2, @Field("page") int i, @Field("versionCode") @NotNull String str3);

    @FormUrlEncoded
    @POST("/api/video/getGreateVideos")
    @NotNull
    /* renamed from: b */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m10215b(@Field("deviceId") @NotNull String str, @Field("page") int i, @Field("versionCode") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api/user/getUserVideo")
    @NotNull
    /* renamed from: b */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m10214b(@Field("deviceId") @NotNull String str, @Field("page") int i, @Field("userId") @NotNull String str2, @Field("versionCode") @NotNull String str3);

    /* compiled from: XiangYaoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m10209a(XiangYaoApi xiangYaoApi, String DEVICE_ID, int i, String str, String VERSION_CODE, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    DEVICE_ID = AppConst.XiangYaoConfig.f28942a;
                    Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
                }
                if ((i2 & 8) != 0) {
                    VERSION_CODE = AppConst.XiangYaoConfig.f28943b;
                    Intrinsics.m3926b(VERSION_CODE, "VERSION_CODE");
                }
                return xiangYaoApi.m10214b(DEVICE_ID, i, str, VERSION_CODE);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDSPByUser");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m10207b(XiangYaoApi xiangYaoApi, String DEVICE_ID, int i, String VERSION_CODE, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    DEVICE_ID = AppConst.XiangYaoConfig.f28942a;
                    Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
                }
                if ((i2 & 4) != 0) {
                    VERSION_CODE = AppConst.XiangYaoConfig.f28943b;
                    Intrinsics.m3926b(VERSION_CODE, "VERSION_CODE");
                }
                return xiangYaoApi.m10218a(DEVICE_ID, i, VERSION_CODE);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRecommendDSPVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m10210a(XiangYaoApi xiangYaoApi, String DEVICE_ID, int i, String VERSION_CODE, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    DEVICE_ID = AppConst.XiangYaoConfig.f28942a;
                    Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
                }
                if ((i2 & 4) != 0) {
                    VERSION_CODE = AppConst.XiangYaoConfig.f28943b;
                    Intrinsics.m3926b(VERSION_CODE, "VERSION_CODE");
                }
                return xiangYaoApi.m10215b(DEVICE_ID, i, VERSION_CODE);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDailyVideos");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m10206b(XiangYaoApi xiangYaoApi, String DEVICE_ID, int i, String str, String VERSION_CODE, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    DEVICE_ID = AppConst.XiangYaoConfig.f28942a;
                    Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
                }
                if ((i2 & 8) != 0) {
                    VERSION_CODE = AppConst.XiangYaoConfig.f28943b;
                    Intrinsics.m3926b(VERSION_CODE, "VERSION_CODE");
                }
                return xiangYaoApi.m10217a(DEVICE_ID, i, str, VERSION_CODE);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchVideoByTag");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m10208a(XiangYaoApi xiangYaoApi, String DEVICE_ID, String str, int i, String VERSION_CODE, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    DEVICE_ID = AppConst.XiangYaoConfig.f28942a;
                    Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
                }
                if ((i2 & 8) != 0) {
                    VERSION_CODE = AppConst.XiangYaoConfig.f28943b;
                    Intrinsics.m3926b(VERSION_CODE, "VERSION_CODE");
                }
                return xiangYaoApi.m10216a(DEVICE_ID, str, i, VERSION_CODE);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }
    }
}
