package com.hex.wanshiwu.v2.nidongde.riye.api;

import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeZhuanTiResponse;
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

/* compiled from: RiYeApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi */
/* loaded from: classes2.dex */
public interface RiYeApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31168a = Companion.f31169a;

    /* compiled from: RiYeApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static RiYeApi f31171c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31170b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31169a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31172d = LazyJVM.m4423a(RiYeApi$Companion$retrofitBuilder$2.f31173b);

        @Nullable
        /* renamed from: a */
        public final RiYeApi m11492a() {
            return f31171c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11490b() {
            Retrofit.Builder value = f31172d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11491a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31171c = (RiYeApi) m11490b().m156a(baseUrl).m157a().m167a(RiYeApi.class);
        }
    }

    /* compiled from: RiYeApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m11489a(RiYeApi riYeApi, String str, String str2, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    str2 = "1";
                }
                return riYeApi.m11494a(str, str2, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchVideos");
        }
    }

    @POST("/apix/movie/guess_like")
    @NotNull
    /* renamed from: a */
    Single<RiYeResponse<RiYeVideoResponse>> m11498a();

    @FormUrlEncoded
    @POST("/apix/theme/index")
    @NotNull
    /* renamed from: a */
    Single<RiYeResponse<RiYeZhuanTiResponse>> m11497a(@Field("page") int i);

    @FormUrlEncoded
    @POST("/apix/app/init_userinfo")
    @NotNull
    /* renamed from: a */
    Single<RiYeResponse<RiYeUserInfo>> m11496a(@Field("device_id") @NotNull String str);

    @FormUrlEncoded
    @POST("/apix/movie/search")
    @NotNull
    /* renamed from: a */
    Single<RiYeResponse<RiYeVideoResponse>> m11495a(@Field("keywords") @NotNull String str, @Field("page") int i);

    @FormUrlEncoded
    @POST("/apix/movie/index")
    @NotNull
    /* renamed from: a */
    Single<RiYeResponse<RiYeVideoResponse>> m11494a(@Field("type") @NotNull String str, @Field("sub_category_id") @NotNull String str2, @Field("page") int i);

    @FormUrlEncoded
    @POST("/apix/theme/movie_list")
    @NotNull
    /* renamed from: b */
    Single<RiYeResponse<RiYeVideoResponse>> m11493b(@Field("theme_id") @NotNull String str, @Field("page") int i);
}
