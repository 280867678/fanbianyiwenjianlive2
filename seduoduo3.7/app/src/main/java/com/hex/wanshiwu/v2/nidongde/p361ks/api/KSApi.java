package com.hex.wanshiwu.v2.nidongde.p361ks.api;

import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTabResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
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

/* compiled from: KSApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.KSApi */
/* loaded from: classes2.dex */
public interface KSApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30158a = Companion.f30159a;

    /* compiled from: KSApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.KSApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static KSApi f30161c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30160b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30159a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30162d = LazyJVM.m4423a(KSApi$Companion$retrofitBuilder$2.f30163b);

        @Nullable
        /* renamed from: a */
        public final KSApi m13039a() {
            return f30161c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m13037b() {
            Retrofit.Builder value = f30162d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m13038a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30161c = (KSApi) m13037b().m156a(baseUrl).m157a().m167a(KSApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api.php/v2/search/mv")
    @NotNull
    /* renamed from: a */
    Single<KSResponse<KSVideosResponse>> m13047a(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST
    @NotNull
    /* renamed from: a */
    Single<KSResponse<KSTabResponse>> m13046a(@Url @NotNull String str, @Field("timestamp") long j, @Field("data") @NotNull String str2, @Field("sign") @NotNull String str3);

    @FormUrlEncoded
    @POST("/api.php/v2/dailyvideo/list")
    @NotNull
    /* renamed from: b */
    Single<KSResponse<KSVideosResponse>> m13045b(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/v2/ChargeVideo/tag")
    @NotNull
    /* renamed from: c */
    Single<KSResponse<KSVideosResponse>> m13044c(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/v2/ChargeVideo/recommend")
    @NotNull
    /* renamed from: d */
    Single<KSResponse<KSVideosResponse>> m13043d(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/v2/mv/listForTag")
    @NotNull
    /* renamed from: e */
    Single<KSResponse<List<KSVideo>>> m13042e(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/api/users/videos")
    @NotNull
    /* renamed from: f */
    Single<KSResponse<List<KSVideo>>> m13041f(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php/v2/mv/getFeature")
    @NotNull
    /* renamed from: g */
    Single<KSResponse<List<KSVideo>>> m13040g(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);
}
