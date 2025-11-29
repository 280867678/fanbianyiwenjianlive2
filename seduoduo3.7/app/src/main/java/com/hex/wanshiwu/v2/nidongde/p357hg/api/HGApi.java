package com.hex.wanshiwu.v2.nidongde.p357hg.api;

import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGChannelModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGCollectionContentRequest;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGResponse;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGShouYeSectionModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideosListRequest;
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
import retrofit2.http.Query;
import retrofit2.http.Url;

/* compiled from: HGApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.HGApi */
/* loaded from: classes2.dex */
public interface HGApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29856a = Companion.f29857a;

    /* compiled from: HGApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.HGApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static HGApi f29859c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29858b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29857a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29860d = LazyJVM.m4423a(HGApi$Companion$retrofitBuilder$2.f29861b);

        @Nullable
        /* renamed from: a */
        public final HGApi m13543a() {
            return f29859c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m13541b() {
            Retrofit.Builder value = f29860d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m13542a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29859c = (HGApi) m13541b().m156a(baseUrl).m157a().m167a(HGApi.class);
        }
    }

    @GET("/es/mov/search")
    @NotNull
    /* renamed from: a */
    Single<HGResponse<List<HGVideo>>> m13548a(@NotNull @Query("q") String str, @Query("pageNo") int i, @Query("pageSize") int i2, @HeaderMap @NotNull Map<String, String> map);

    @POST("/module/movlist2")
    @NotNull
    /* renamed from: a */
    Single<HGResponse<List<HGVideo>>> m13547a(@NotNull @Query("navId") String str, @NotNull @Query("navCls") String str2, @NotNull @Query("pageNo") String str3, @NotNull @Query("pageSize") String str4, @HeaderMap @NotNull Map<String, String> map, @Body @NotNull HGCollectionContentRequest hGCollectionContentRequest);

    @POST("/home/movlist")
    @NotNull
    /* renamed from: a */
    Single<HGResponse<List<HGVideo>>> m13546a(@NotNull @Query("selectionType") String str, @NotNull @Query("pageNo") String str2, @NotNull @Query("pageSize") String str3, @NotNull @Query("moduleId") String str4, @HeaderMap @NotNull Map<String, String> map, @Body @NotNull HGVideosListRequest hGVideosListRequest);

    @GET
    @NotNull
    /* renamed from: a */
    Single<HGResponse<List<HGShouYeSectionModel>>> m13545a(@Url @NotNull String str, @HeaderMap @NotNull Map<String, String> map);

    @GET("/home/defaultchannels")
    @NotNull
    /* renamed from: a */
    Single<HGResponse<List<HGChannelModel>>> m13544a(@HeaderMap @NotNull Map<String, String> map);
}
