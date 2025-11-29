package com.hex.wanshiwu.v2.nidongde.smt.api;

import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTFeatureVideosResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTHotWordResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTUserInfo;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVipVideosResponse;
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
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: SMTApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi */
/* loaded from: classes2.dex */
public interface SMTApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31310a = Companion.f31311a;

    /* compiled from: SMTApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static SMTApi f31313c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31312b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31311a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31314d = LazyJVM.m4423a(SMTApi$Companion$retrofitBuilder$2.f31315b);

        @Nullable
        /* renamed from: a */
        public final SMTApi m11173a() {
            return f31313c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11171b() {
            Retrofit.Builder value = f31314d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11172a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31313c = (SMTApi) m11171b().m156a(baseUrl).m157a().m167a(SMTApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api.php/api/av/searchAv")
    @NotNull
    /* renamed from: a */
    Single<KSResponse<SMTVideosResponse>> m11183a(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST
    @NotNull
    /* renamed from: a */
    Single<KSResponse<SMTVideosResponse>> m11182a(@Url @NotNull String str, @Field("timestamp") long j, @Field("data") @NotNull String str2, @Field("sign") @NotNull String str3);

    @FormUrlEncoded
    @POST("/api.php/api/av/category")
    @NotNull
    /* renamed from: b */
    Single<KSResponse<List<KSTab>>> m11181b(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/av/feature")
    @NotNull
    /* renamed from: c */
    Single<KSResponse<SMTFeatureVideosResponse>> m11180c(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/av/avByCat")
    @NotNull
    /* renamed from: d */
    Single<KSResponse<SMTVideosResponse>> m11179d(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/av/vip")
    @NotNull
    /* renamed from: e */
    Single<KSResponse<SMTVipVideosResponse>> m11178e(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/users/getBaseInfo")
    @NotNull
    /* renamed from: f */
    Single<KSResponse<SMTUserInfo>> m11177f(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/av/daily")
    @NotNull
    /* renamed from: g */
    Single<KSResponse<SMTVideosResponse>> m11176g(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/av/searchIndex")
    @NotNull
    /* renamed from: h */
    Single<KSResponse<SMTHotWordResponse>> m11175h(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/av/filterAv")
    @NotNull
    /* renamed from: i */
    Single<KSResponse<SMTFilterAVResponse>> m11174i(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);
}
