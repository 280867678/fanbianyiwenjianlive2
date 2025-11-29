package com.hex.wanshiwu.v2.nidongde.lailiao.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoHotWord;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoLoginResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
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
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: LaiLiaoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi */
/* loaded from: classes2.dex */
public interface LaiLiaoApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30356a = Companion.f30357a;

    /* compiled from: LaiLiaoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static LaiLiaoApi f30359c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30358b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30357a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30360d = LazyJVM.m4423a(LaiLiaoApi$Companion$retrofitBuilder$2.f30361b);

        @Nullable
        /* renamed from: a */
        public final LaiLiaoApi m12770a() {
            return f30359c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m12768b() {
            Retrofit.Builder value = f30360d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m12769a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30359c = (LaiLiaoApi) m12768b().m156a(baseUrl).m157a().m167a(LaiLiaoApi.class);
        }
    }

    /* compiled from: LaiLiaoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m12764a(LaiLiaoApi laiLiaoApi, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "Login.TemUserLogin";
                }
                String str6 = str;
                if ((i & 2) != 0) {
                    str2 = "android";
                }
                String str7 = str2;
                if ((i & 8) != 0) {
                    str4 = "";
                }
                return laiLiaoApi.m12771a(str6, str7, str3, str4, str5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchToken");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12766a(LaiLiaoApi laiLiaoApi, String str, String USER_ID, String TOKEN, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    str = "Video.getVideosLive";
                }
                if ((i2 & 2) != 0) {
                    USER_ID = AppConst.LaiLiaoConfig.f28827c;
                    Intrinsics.m3926b(USER_ID, "USER_ID");
                }
                if ((i2 & 4) != 0) {
                    TOKEN = AppConst.LaiLiaoConfig.f28828d;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return laiLiaoApi.m12773a(str, USER_ID, TOKEN, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRecommendDSPVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12765a(LaiLiaoApi laiLiaoApi, String str, String USER_ID, String TOKEN, String str2, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    str = "Home.videoSearch";
                }
                String str3 = str;
                if ((i2 & 2) != 0) {
                    USER_ID = AppConst.LaiLiaoConfig.f28827c;
                    Intrinsics.m3926b(USER_ID, "USER_ID");
                }
                String str4 = USER_ID;
                if ((i2 & 4) != 0) {
                    TOKEN = AppConst.LaiLiaoConfig.f28828d;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return laiLiaoApi.m12772a(str3, str4, TOKEN, str2, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m12767a(LaiLiaoApi laiLiaoApi, String str, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    str = "Video.GetClassLists";
                }
                if ((i2 & 2) != 0) {
                    i = 20;
                }
                return laiLiaoApi.m12774a(str, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchHotWords");
        }
    }

    @FormUrlEncoded
    @POST("/api/public/")
    @NotNull
    /* renamed from: a */
    Single<LaiLiaoResponse<LaiLiaoHotWord>> m12774a(@NotNull @Query("service") String str, @Field("number") int i);

    @GET("/api/public/")
    @NotNull
    /* renamed from: a */
    Single<LaiLiaoResponse<LaiLiaoVideo>> m12773a(@NotNull @Query("service") String str, @NotNull @Query("uid") String str2, @NotNull @Query("token") String str3, @Query("p") int i);

    @FormUrlEncoded
    @POST("/api/public/")
    @NotNull
    /* renamed from: a */
    Single<LaiLiaoResponse<LaiLiaoVideo>> m12772a(@NotNull @Query("service") String str, @Field("uid") @NotNull String str2, @Field("token") @NotNull String str3, @Field("key") @NotNull String str4, @Query("p") int i);

    @GET("/api/public/")
    @NotNull
    /* renamed from: a */
    Single<LaiLiaoResponse<LaiLiaoLoginResponse>> m12771a(@NotNull @Query("service") String str, @NotNull @Query("source") String str2, @NotNull @Query("mobileid") String str3, @NotNull @Query("pushid") String str4, @NotNull @Query("key") String str5);
}
