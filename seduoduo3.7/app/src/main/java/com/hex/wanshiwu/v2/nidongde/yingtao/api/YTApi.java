package com.hex.wanshiwu.v2.nidongde.yingtao.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTCategory;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTLoginResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo;
import io.reactivex.Single;
import java.util.List;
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
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: YTApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi */
/* loaded from: classes2.dex */
public interface YTApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f32039a = Companion.f32040a;

    /* compiled from: YTApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static YTApi f32042c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f32041b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f32040a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f32043d = LazyJVM.m4423a(YTApi$Companion$retrofitBuilder$2.f32044b);

        @Nullable
        /* renamed from: a */
        public final YTApi m9624a() {
            return f32042c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9622b() {
            Retrofit.Builder value = f32043d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9623a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f32042c = (YTApi) m9622b().m156a(baseUrl).m157a().m167a(YTApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api/v3/user/anonymous_login")
    @NotNull
    /* renamed from: a */
    Single<YTResponse<YTLoginResponse>> m9627a(@Field("device_id") @NotNull String str, @Field("device_type") @NotNull String str2);

    @GET("/api/v3/node/index")
    @NotNull
    /* renamed from: a */
    Single<YTResponse<List<YTVideo>>> m9626a(@Header("xx-device-type") @NotNull String str, @Header("xx-token") @NotNull String str2, @NotNull @Query("key") String str3, @NotNull @Query("tag_id") String str4, @NotNull @Query("actress_id") String str5, @NotNull @Query("filter") String str6, @NotNull @Query("category_id") String str7, @NotNull @Query("page") String str8, @NotNull @Query("user_search_keys") String str9, @NotNull @Query("limit") String str10);

    @GET("/api/v3/taxonomy/category")
    @NotNull
    /* renamed from: c */
    Single<YTResponse<List<YTCategory>>> m9625c();

    /* compiled from: YTApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m9621a(YTApi yTApi, String str, String XX_DEVICE_TYPE, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    XX_DEVICE_TYPE = AppConst.YTConfig.f28978g;
                    Intrinsics.m3926b(XX_DEVICE_TYPE, "XX_DEVICE_TYPE");
                }
                return yTApi.m9627a(str, XX_DEVICE_TYPE);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m9620a(YTApi yTApi, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
            String XX_DEVICE_TYPE;
            String DEVICE_TOKEN;
            if (obj == null) {
                if ((i & 1) != 0) {
                    XX_DEVICE_TYPE = AppConst.YTConfig.f28978g;
                    Intrinsics.m3926b(XX_DEVICE_TYPE, "XX_DEVICE_TYPE");
                } else {
                    XX_DEVICE_TYPE = str;
                }
                if ((i & 2) != 0) {
                    DEVICE_TOKEN = AppConst.YTConfig.f28980i;
                    Intrinsics.m3926b(DEVICE_TOKEN, "DEVICE_TOKEN");
                } else {
                    DEVICE_TOKEN = str2;
                }
                String str11 = "";
                String str12 = (i & 4) != 0 ? str11 : str3;
                String str13 = (i & 8) != 0 ? str11 : str4;
                String str14 = (i & 16) != 0 ? str11 : str5;
                String str15 = (i & 32) != 0 ? "user_recommend" : str6;
                String str16 = (i & 64) != 0 ? str11 : str7;
                String str17 = (i & 128) != 0 ? str11 : str8;
                if ((i & 256) == 0) {
                    str11 = str9;
                }
                return yTApi.m9626a(XX_DEVICE_TYPE, DEVICE_TOKEN, str12, str13, str14, str15, str16, str17, str11, (i & 512) != 0 ? "10" : str10);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchVideos");
        }
    }
}
