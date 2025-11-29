package com.hex.wanshiwu.v2.nidongde.yumi.api;

import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiResponse;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiShouYeModel;
import io.reactivex.Observable;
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

/* compiled from: YuMiApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.api.YuMiApi */
/* loaded from: classes2.dex */
public interface YuMiApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f32113a = Companion.f32114a;

    /* compiled from: YuMiApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.api.YuMiApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static YuMiApi f32116c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f32115b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f32114a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f32117d = LazyJVM.m4423a(YuMiApi$Companion$retrofitBuilder$2.f32118b);

        @Nullable
        /* renamed from: a */
        public final YuMiApi m9418a() {
            return f32116c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9416b() {
            Retrofit.Builder value = f32117d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9417a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f32116c = (YuMiApi) m9416b().m156a(baseUrl).m157a().m167a(YuMiApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Observable<XJResponse<XJCategoryModel>> m9422a(@Url @NotNull String str);

    @GET("/search")
    @NotNull
    /* renamed from: a */
    Observable<XJResponse<XJHotListModel>> m9421a(@NotNull @Query("page") String str, @NotNull @Query("wd") String str2, @NotNull @Query("serial") String str3, @NotNull @Query("s_device_id") String str4);

    @GET
    @NotNull
    /* renamed from: b */
    Observable<YuMiResponse<YuMiShouYeModel>> m9420b(@Url @NotNull String str);

    @GET
    @NotNull
    /* renamed from: c */
    Observable<XJResponse<XJTuiJianListModel>> m9419c(@Url @NotNull String str);
}
