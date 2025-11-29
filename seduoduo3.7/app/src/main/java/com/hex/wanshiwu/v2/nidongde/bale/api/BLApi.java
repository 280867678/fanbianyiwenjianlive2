package com.hex.wanshiwu.v2.nidongde.bale.api;

import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategory;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategoryContentRequest;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLFirstCategoryContent;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideoListResponse;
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
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: BLApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.BLApi */
/* loaded from: classes2.dex */
public interface BLApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29470a = Companion.f29471a;

    /* compiled from: BLApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.BLApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static BLApi f29473c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29472b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29471a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29474d = LazyJVM.m4423a(BLApi$Companion$retrofitBuilder$2.f29475b);

        @Nullable
        /* renamed from: a */
        public final BLApi m14062a() {
            return f29473c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m14060b() {
            Retrofit.Builder value = f29474d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m14061a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29473c = (BLApi) m14060b().m156a(baseUrl).m157a().m167a(BLApi.class);
        }
    }

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/tag")
    @NotNull
    /* renamed from: a */
    Observable<BLResponse<List<BLCategory>>> m14069a();

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @POST("/api/v1/video/list")
    @NotNull
    /* renamed from: a */
    Observable<BLResponse<BLVideoListResponse>> m14068a(@Query("page") int i, @Body @NotNull BLCategoryContentRequest bLCategoryContentRequest);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/videolist")
    @NotNull
    /* renamed from: a */
    Observable<BLResponse<List<BLFirstCategoryContent>>> m14067a(@Nullable @Query("tag") String str);

    @NotNull
    @FormUrlEncoded
    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @POST("/api/v1/video/searchbywords")
    /* renamed from: a */
    Observable<BLResponse<BLVideoListResponse>> m14066a(@Field("keyWords") @NotNull String str, @Query("page") int i);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/getsearchkey")
    @NotNull
    /* renamed from: b */
    Observable<BLResponse<BLHotWordsResponse>> m14065b();

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/rank")
    @NotNull
    /* renamed from: b */
    Observable<BLResponse<BLVideoListResponse>> m14064b(@NotNull @Query("type") String str, @Query("page") int i);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/sort")
    @NotNull
    /* renamed from: c */
    Observable<BLResponse<List<BLCategory>>> m14063c();
}
