package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeRecommendVideosResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTiResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiLoginResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse;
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

/* compiled from: TianMeiFakeApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi */
/* loaded from: classes2.dex */
public interface TianMeiFakeApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31363a = Companion.f31364a;

    /* compiled from: TianMeiFakeApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static TianMeiFakeApi f31366c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31365b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31364a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31367d = LazyJVM.m4423a(TianMeiFakeApi$Companion$retrofitBuilder$2.f31368b);

        @Nullable
        /* renamed from: a */
        public final TianMeiFakeApi m11035a() {
            return f31366c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11033b() {
            Retrofit.Builder value = f31367d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11034a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31366c = (TianMeiFakeApi) m11033b().m156a(baseUrl).m157a().m167a(TianMeiFakeApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/index/Get/filmCateVideo")
    @NotNull
    /* renamed from: a */
    Single<TianMeiFakeResponse<TianMeiFakeCommonVideosResponse>> m11042a(@Field("id") int i, @Field("page") int i2, @Field("token") @NotNull String str);

    @FormUrlEncoded
    @POST("/index/Get/filmCateList")
    @NotNull
    /* renamed from: a */
    Single<TianMeiFakeResponse<TianMeiFakeFenLeiResponse>> m11041a(@Field("type") int i, @Field("token") @NotNull String str);

    @FormUrlEncoded
    @POST("/index/Get/cateList")
    @NotNull
    /* renamed from: a */
    Single<TianMeiFakeResponse<TianMeiFakeFenLeiResponse>> m11040a(@Field("token") @NotNull String str);

    @FormUrlEncoded
    @POST("/index/login/doLogin111")
    @NotNull
    /* renamed from: a */
    Single<TianMeiFakeResponse<TianMeiLoginResponse>> m11039a(@Field("other_info") @NotNull String str, @Field("device_code") @NotNull String str2, @Field("client_type") @NotNull String str3);

    @FormUrlEncoded
    @POST("/index/Get/cateVideo")
    @NotNull
    /* renamed from: b */
    Single<TianMeiFakeResponse<TianMeiFakeCommonVideosResponse>> m11038b(@Field("id") int i, @Field("page") int i2, @Field("token") @NotNull String str);

    @FormUrlEncoded
    @POST("/index/Get/filmCateList")
    @NotNull
    /* renamed from: b */
    Single<TianMeiFakeResponse<TianMeiFakeZhuanTiResponse>> m11037b(@Field("type") int i, @Field("token") @NotNull String str);

    @FormUrlEncoded
    @POST("/index/Get/videoList1")
    @NotNull
    /* renamed from: c */
    Single<TianMeiFakeResponse<TianMeiFakeRecommendVideosResponse>> m11036c(@Field("limit") int i, @Field("token") @NotNull String str);

    @FormUrlEncoded
    @POST("/index/Get/search")
    @NotNull
    Single<TianMeiFakeResponse<TianMeiVideoDetailRecommendResponse>> search(@Field("title") @NotNull String str, @Field("token") @NotNull String str2);

    /* compiled from: TianMeiFakeApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m11030a(TianMeiFakeApi tianMeiFakeApi, String TOKEN, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.m11040a(TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchShiPinList");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m11026b(TianMeiFakeApi tianMeiFakeApi, int i, String TOKEN, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                if ((i2 & 2) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.m11041a(i, TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchFenLeiList");
        }

        /* renamed from: c */
        public static /* synthetic */ Single m11025c(TianMeiFakeApi tianMeiFakeApi, int i, String TOKEN, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.m11037b(i, TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchZhuanTiList");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m11028a(TianMeiFakeApi tianMeiFakeApi, String str, String str2, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "";
                }
                if ((i & 2) != 0) {
                    str2 = "ffffffff-98ec-23dd-ffff-ffff8c87238b";
                }
                if ((i & 4) != 0) {
                    str3 = "android";
                }
                return tianMeiFakeApi.m11039a(str, str2, str3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
        }

        /* renamed from: b */
        public static /* synthetic */ Single m11027b(TianMeiFakeApi tianMeiFakeApi, int i, int i2, String TOKEN, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 4) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.m11042a(i, i2, TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchZhuanTiAndFenLeiVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m11031a(TianMeiFakeApi tianMeiFakeApi, int i, String TOKEN, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 100;
                }
                if ((i2 & 2) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.m11036c(i, TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDSPRecommendVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m11032a(TianMeiFakeApi tianMeiFakeApi, int i, int i2, String TOKEN, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 4) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.m11038b(i, i2, TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchXiLieVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m11029a(TianMeiFakeApi tianMeiFakeApi, String str, String TOKEN, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    TOKEN = AppConst.TianMeiFakeConfig.f28922a;
                    Intrinsics.m3926b(TOKEN, "TOKEN");
                }
                return tianMeiFakeApi.search(str, TOKEN);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }
    }
}
