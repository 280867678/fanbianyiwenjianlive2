package com.hex.wanshiwu.v2.nidongde.lutube.api;

import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorsModel;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCategoriesResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTTokenModel;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoListModel;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: LTApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi */
/* loaded from: classes2.dex */
public interface LTApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30612a = Companion.f30613a;

    /* compiled from: LTApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static LTApi f30615c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30614b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30613a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30616d = LazyJVM.m4423a(LTApi$Companion$retrofitBuilder$2.f30617b);

        @Nullable
        /* renamed from: a */
        public final LTApi m12406a() {
            return f30615c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m12404b() {
            Retrofit.Builder value = f30616d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m12405a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30615c = (LTApi) m12404b().m156a(baseUrl).m157a().m167a(LTApi.class);
        }
    }

    @Headers({"user-agent:okhttp/3.12.12"})
    @GET
    @NotNull
    /* renamed from: a */
    Observable<ResponseBody> m12417a(@Url @NotNull String str);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: a */
    Observable<LTResponse<LTCommonVideosResponse>> m12416a(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: b */
    Observable<LTResponse<LTCategoriesResponse>> m12415b(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: c */
    Observable<LTResponse<LTCommonVideosResponse>> m12414c(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: d */
    Observable<LTResponse<LTCommonVideosResponse>> m12413d(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: e */
    Observable<ResponseBody> m12412e(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: f */
    Observable<LTResponse<LTTokenModel>> m12411f(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: g */
    Observable<ResponseBody> m12410g(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: h */
    Observable<LTResponse<LTAvActorsModel>> m12409h(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: i */
    Observable<LTResponse<LTVideoListModel>> m12408i(@Url @NotNull String str, @Field("payload") @NotNull String str2);

    @NotNull
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    /* renamed from: j */
    Observable<LTResponse<LTAvActorVideosResponse>> m12407j(@Url @NotNull String str, @Field("payload") @NotNull String str2);
}
