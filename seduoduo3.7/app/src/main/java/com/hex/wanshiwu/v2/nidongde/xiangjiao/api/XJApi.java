package com.hex.wanshiwu.v2.nidongde.xiangjiao.api;

import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJFenLeiListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJIndexVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJPinDaoContentModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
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
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* compiled from: XJApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi */
/* loaded from: classes2.dex */
public interface XJApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31718a = Companion.f31719a;

    /* compiled from: XJApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static XJApi f31721c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31720b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31719a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31722d = LazyJVM.m4423a(XJApi$Companion$retrofitBuilder$2.f31723b);

        @Nullable
        /* renamed from: a */
        public final XJApi m10375a() {
            return f31721c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10373b() {
            Retrofit.Builder value = f31722d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10374a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31721c = (XJApi) m10373b().m156a(baseUrl).m157a().m167a(XJApi.class);
        }
    }

    @GET("/index")
    @NotNull
    /* renamed from: a */
    Observable<XJResponse<XJIndexVideoModel>> m10382a();

    @GET
    @NotNull
    /* renamed from: a */
    Observable<XJResponse<XJCategoryModel>> m10381a(@Url @NotNull String str);

    @GET("/search")
    @NotNull
    /* renamed from: a */
    Observable<XJResponse<XJHotListModel>> m10380a(@NotNull @Query("page") String str, @NotNull @Query("wd") String str2);

    @GET("/search")
    @NotNull
    /* renamed from: b */
    Observable<XJResponse<XJTuiJianListModel>> m10379b();

    @GET
    @NotNull
    /* renamed from: b */
    Observable<XJResponse<XJHotListModel>> m10378b(@Url @NotNull String str);

    @GET("/special/listing-0-0-{page}")
    @NotNull
    /* renamed from: c */
    Observable<XJResponse<XJFenLeiListModel>> m10377c(@Path("page") @NotNull String str);

    @GET("/special/detail/{spid}")
    @NotNull
    /* renamed from: d */
    Observable<XJResponse<XJPinDaoContentModel>> m10376d(@Path("spid") @NotNull String str);
}
