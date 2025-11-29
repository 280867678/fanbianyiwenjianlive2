package com.hex.wanshiwu.v2.nidongde.wqsq.api;

import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCategory;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQRecommendResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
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
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* compiled from: WQSQApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi */
/* loaded from: classes2.dex */
public interface WQSQApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31645a = Companion.f31646a;

    /* compiled from: WQSQApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static WQSQApi f31648c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31647b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31646a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31649d = LazyJVM.m4423a(WQSQApi$Companion$retrofitBuilder$2.f31650b);

        @Nullable
        /* renamed from: a */
        public final WQSQApi m10544a() {
            return f31648c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10542b() {
            Retrofit.Builder value = f31649d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10543a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31648c = (WQSQApi) m10542b().m156a(baseUrl).m157a().m167a(WQSQApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Single<WQSQResponse<WQSQCommonVideoResponse>> m10548a(@Url @NotNull String str);

    @GET("/index/album/index")
    @NotNull
    /* renamed from: b */
    Single<WQSQResponse<List<WQSQCategory>>> m10547b(@NotNull @Query("params") String str);

    @GET("/index/cate/categorys")
    @NotNull
    /* renamed from: c */
    Single<WQSQResponse<List<WQSQNavInfo>>> m10546c();

    @GET("/index/cate/recommend")
    @NotNull
    /* renamed from: c */
    Single<WQSQResponse<WQSQRecommendResponse>> m10545c(@NotNull @Query("params") String str);

    @GET("/index/cate/search")
    @NotNull
    Single<WQSQResponse<WQSQCommonVideoResponse>> search(@NotNull @Query("params") String str);
}
