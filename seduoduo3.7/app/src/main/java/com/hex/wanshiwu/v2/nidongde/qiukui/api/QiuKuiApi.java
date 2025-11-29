package com.hex.wanshiwu.v2.nidongde.qiukui.api;

import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiCategory;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHotWordResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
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
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: QiuKuiApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi */
/* loaded from: classes2.dex */
public interface QiuKuiApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31085a = Companion.f31086a;

    /* compiled from: QiuKuiApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static QiuKuiApi f31088c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31087b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31086a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31089d = LazyJVM.m4423a(QiuKuiApi$Companion$retrofitBuilder$2.f31090b);

        @Nullable
        /* renamed from: a */
        public final QiuKuiApi m11704a() {
            return f31088c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11702b() {
            Retrofit.Builder value = f31089d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11703a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31088c = (QiuKuiApi) m11702b().m156a(baseUrl).m157a().m167a(QiuKuiApi.class);
        }
    }

    @GET("/api/videoindex")
    @NotNull
    /* renamed from: a */
    Observable<QiuKuiResponse<List<QiuKuiHomeCategoryModel>>> m11710a();

    @GET("/api/videoexplore")
    @NotNull
    /* renamed from: a */
    Observable<QiuKuiResponse<QiuKuiTuiJianResponse>> m11709a(@Query("page") int i);

    @GET("/api/videosort/0")
    @NotNull
    /* renamed from: a */
    Observable<QiuKuiResponse<QiuKuiTuiJianResponse>> m11708a(@Query("page") int i, @NotNull @Query("serach") String str);

    @GET("/api/videosort/{categoryId}")
    @NotNull
    /* renamed from: a */
    Observable<QiuKuiResponse<QiuKuiTuiJianResponse>> m11707a(@Path("categoryId") @NotNull String str, @NotNull @Query("orderby") String str2, @Query("page") int i);

    @GET("/api/videoSearchHot")
    @NotNull
    /* renamed from: b */
    Observable<QiuKuiResponse<List<QiuKuiHotWordResponse>>> m11706b();

    @GET("/api/videosort")
    @NotNull
    /* renamed from: c */
    Observable<QiuKuiResponse<List<QiuKuiCategory>>> m11705c();
}
