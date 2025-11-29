package com.hex.wanshiwu.v2.nidongde.hongxing.api;

import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategoryListRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHomeIndexModel;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHotRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHotResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXSearchRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import io.reactivex.Observable;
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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* compiled from: HXApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi */
/* loaded from: classes2.dex */
public interface HXApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29912a = Companion.f29913a;

    /* compiled from: HXApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static HXApi f29915c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29914b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29913a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29916d = LazyJVM.m4423a(HXApi$Companion$retrofitBuilder$2.f29917b);

        @Nullable
        /* renamed from: a */
        public final HXApi m13434a() {
            return f29915c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m13432b() {
            Retrofit.Builder value = f29916d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m13433a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29915c = (HXApi) m13432b().m156a(baseUrl).m157a().m167a(HXApi.class);
        }
    }

    @GET("/v2/app/home/index")
    @NotNull
    /* renamed from: a */
    Observable<HXResponse<HXHomeIndexModel>> m13441a();

    @POST("/v2/app/cate/filter")
    @NotNull
    /* renamed from: a */
    Observable<HXResponse<List<HXVideo>>> m13440a(@Body @NotNull HXCategoryListRequest hXCategoryListRequest);

    @POST("/v2/app/hot/index")
    @NotNull
    /* renamed from: a */
    Observable<HXResponse<HXHotResponse>> m13439a(@Body @NotNull HXHotRequest hXHotRequest);

    @POST("/v2/app/live/list")
    @NotNull
    /* renamed from: a */
    Observable<HXResponse<HXLiveResponse>> m13438a(@Body @NotNull HXLiveRequest hXLiveRequest);

    @POST("/v2/app/search/keyword")
    @NotNull
    /* renamed from: a */
    Observable<HXResponse<List<HXVideo>>> m13437a(@Body @NotNull HXSearchRequest hXSearchRequest);

    @GET("/v2/app/search/index")
    @NotNull
    /* renamed from: b */
    Observable<HXResponse<HXSearchTuiJianResponse>> m13436b();

    @GET("/v2/app/cate/index")
    @NotNull
    /* renamed from: c */
    Observable<HXResponse<List<HXCategoryResponse>>> m13435c();
}
