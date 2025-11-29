package com.hex.wanshiwu.v2.nidongde.yaojing.api;

import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJCategory;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJCategoryVideoResponse;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJResponse;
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
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* compiled from: YJApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.YJApi */
/* loaded from: classes2.dex */
public interface YJApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f32013a = Companion.f32014a;

    /* compiled from: YJApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.YJApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static YJApi f32016c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f32015b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f32014a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f32017d = LazyJVM.m4423a(YJApi$Companion$retrofitBuilder$2.f32018b);

        @Nullable
        /* renamed from: a */
        public final YJApi m9663a() {
            return f32016c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9661b() {
            Retrofit.Builder value = f32017d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9662a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f32016c = (YJApi) m9661b().m156a(baseUrl).m157a().m167a(YJApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api/v1/index/cate/")
    @NotNull
    /* renamed from: a */
    Single<YJResponse<List<YJCategory>>> m9665a(@FieldMap @NotNull Map<String, String> map);

    @FormUrlEncoded
    @POST("/api/v1/index/list/")
    @NotNull
    /* renamed from: b */
    Single<YJResponse<YJCategoryVideoResponse>> m9664b(@FieldMap @NotNull Map<String, String> map);
}
