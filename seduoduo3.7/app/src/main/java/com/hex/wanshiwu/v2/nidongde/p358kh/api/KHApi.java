package com.hex.wanshiwu.v2.nidongde.p358kh.api;

import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHChannel;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCollectionContentResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHHeJiCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHHotWord;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHPD;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHSearchedVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHToken;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabelContentsResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabelsResponse;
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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: KHApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHApi */
/* loaded from: classes2.dex */
public interface KHApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29992a = Companion.f29993a;

    /* compiled from: KHApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static KHApi f29995c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29994b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29993a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29996d = LazyJVM.m4423a(KHApi$Companion$retrofitBuilder$2.f29997b);

        @Nullable
        /* renamed from: a */
        public final KHApi m13265a() {
            return f29995c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m13263b() {
            Retrofit.Builder value = f29996d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m13264a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29995c = (KHApi) m13263b().m156a(baseUrl).m157a().m167a(KHApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Single<KHResponse<List<KHHotWord>>> m13279a(@Url @NotNull String str, @HeaderMap @NotNull Map<String, String> map);

    @POST
    @NotNull
    /* renamed from: a */
    Single<KHResponse<List<KHSearchedVideo>>> m13278a(@Url @NotNull String str, @HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/getChannelList")
    @NotNull
    /* renamed from: a */
    Single<KHResponse<KHCollectionContentResponse>> m13277a(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/subscribe/masterChannel")
    @NotNull
    /* renamed from: b */
    Single<KHResponse<List<KHPD>>> m13276b(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/appLogin/visitorLogin")
    @NotNull
    /* renamed from: c */
    Single<KHResponse<KHToken>> m13275c(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/label/getLabelListWithClassifyId")
    @NotNull
    /* renamed from: d */
    Single<KHResponse<KHZQLabelContentsResponse>> m13274d(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/label/getLabelClassify")
    @NotNull
    /* renamed from: e */
    Single<KHResponse<KHZQLabelsResponse>> m13273e(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/getModuleList")
    @NotNull
    /* renamed from: f */
    Single<KHResponse<KHCollectionContentResponse>> m13272f(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/groupChannelCompetitiveList")
    @NotNull
    /* renamed from: g */
    Single<KHResponse<KHCollectionContentResponse>> m13271g(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/getActorProductList")
    @NotNull
    /* renamed from: h */
    Single<KHResponse<KHCollectionContentResponse>> m13270h(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/channelGroupList")
    @NotNull
    /* renamed from: i */
    Single<KHResponse<KHHeJiCategoryResponse>> m13269i(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/label/getLabelProducList")
    @NotNull
    /* renamed from: j */
    Single<KHResponse<KHCollectionContentResponse>> m13268j(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/bossRecommendProductList")
    @NotNull
    /* renamed from: k */
    Single<KHResponse<KHCollectionContentResponse>> m13267k(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/getIndexChannelModulList")
    @NotNull
    /* renamed from: l */
    Single<KHResponse<List<KHChannel>>> m13266l(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull KHCommonRequest kHCommonRequest);
}
