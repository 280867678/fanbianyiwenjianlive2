package com.hex.wanshiwu.v2.nidongde.xiongmao.api;

import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoFetchTokenResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse;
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
import retrofit2.http.POST;

/* compiled from: XiongMaoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi */
/* loaded from: classes2.dex */
public interface XiongMaoApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31878a = Companion.f31879a;

    /* compiled from: XiongMaoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static XiongMaoApi f31881c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31880b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31879a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31882d = LazyJVM.m4423a(XiongMaoApi$Companion$retrofitBuilder$2.f31883b);

        @Nullable
        /* renamed from: a */
        public final XiongMaoApi m9980a() {
            return f31881c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9978b() {
            Retrofit.Builder value = f31882d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9979a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31881c = (XiongMaoApi) m9978b().m156a(baseUrl).m157a().m167a(XiongMaoApi.class);
        }
    }

    /* compiled from: XiongMaoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m9977a(XiongMaoApi xiongMaoApi, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 2) != 0) {
                    i2 = 0;
                }
                return xiongMaoApi.m9990a(i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDailyVideos");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m9975b(XiongMaoApi xiongMaoApi, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                return xiongMaoApi.m9983b(i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRecommendAVVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m9976a(XiongMaoApi xiongMaoApi, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                return xiongMaoApi.m9982c(i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchHotWords");
        }
    }

    @FormUrlEncoded
    @POST("/api/video/video_list")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m9991a(@Field("page") int i);

    @FormUrlEncoded
    @POST("/api/video/mini_video_list")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoDailyVideoResponse>>> m9990a(@Field("page") int i, @Field("day") int i2);

    @FormUrlEncoded
    @POST("/api/home/video_classify")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<XiongMaoVideoClassifyResponse>> m9989a(@Field("type") int i, @Field("num") int i2, @Field("page") int i3);

    @FormUrlEncoded
    @POST("/api/home/search_list")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m9988a(@Field("page") int i, @Field("type") int i2, @Field("content") @NotNull String str);

    @FormUrlEncoded
    @POST("/api/video/video_list")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m9987a(@Field("page") int i, @Field("class_id") @NotNull String str);

    @FormUrlEncoded
    @POST("/api/user/my_video_list")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m9986a(@Field("user_id") @NotNull String str, @Field("type") int i, @Field("page") int i2);

    @FormUrlEncoded
    @POST("/api/home/video_list")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m9985a(@Field("type") @NotNull String str, @Field("class_id") @NotNull String str2, @Field("page") int i);

    @FormUrlEncoded
    @POST("/api/login/thirdInfoRegister")
    @NotNull
    /* renamed from: a */
    Single<XiongMaoResponse<XiongMaoFetchTokenResponse>> m9984a(@Field("unionid") @NotNull String str, @Field("unionid_1") @NotNull String str2, @Field("downfrom") @NotNull String str3, @Field("model") @NotNull String str4, @Field("device") @NotNull String str5, @Field("isPhone") boolean z, @Field("phoneType") int i, @Field("isSimCardReady") boolean z2, @Field("sDKVersionCode") int i2, @Field("androidID") @NotNull String str6, @Field("uniqueDeviceId") @NotNull String str7, @Field("appPackageName") @NotNull String str8, @Field("appSignatures") @NotNull String str9, @Field("isSimulator") boolean z3, @Field("isRoot") boolean z4, @Field("uuid") @NotNull String str10, @Field("name") @NotNull String str11);

    @FormUrlEncoded
    @POST("/api/home/home_list")
    @NotNull
    /* renamed from: b */
    Single<XiongMaoResponse<XiongMaoAVRecommendResponse>> m9983b(@Field("type") int i);

    @FormUrlEncoded
    @POST("/api/home/search_means")
    @NotNull
    /* renamed from: c */
    Single<XiongMaoResponse<XiongMaoHotWordsResponse>> m9982c(@Field("type") int i);

    @FormUrlEncoded
    @POST("/api/home/video_ph")
    @NotNull
    /* renamed from: d */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m9981d(@Field("page") int i);
}
