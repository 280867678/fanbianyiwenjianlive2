package com.hex.wanshiwu.v2.nidongde.manmanlu.api;

import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.request.ManManLuRegisterRequest;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse;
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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: ManManLuApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.ManManLuApi */
/* loaded from: classes2.dex */
public interface ManManLuApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30912a = Companion.f30913a;

    /* compiled from: ManManLuApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.ManManLuApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static ManManLuApi f30915c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30914b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30913a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30916d = LazyJVM.m4423a(ManManLuApi$Companion$retrofitBuilder$2.f30917b);

        @Nullable
        /* renamed from: a */
        public final ManManLuApi m12054a() {
            return f30915c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m12052b() {
            Retrofit.Builder value = f30916d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m12053a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30915c = (ManManLuApi) m12052b().m156a(baseUrl).m157a().m167a(ManManLuApi.class);
        }
    }

    @GET("/v1/combine/comic/index")
    @NotNull
    /* renamed from: a */
    Single<ManManLuResponse<ManManLuHanManComicsResponse>> m12056a(@Query("type") int i);

    @POST("/v1/register")
    @NotNull
    /* renamed from: a */
    Single<ManManLuResponse<ManManLuTokenResponse>> m12055a(@Body @NotNull ManManLuRegisterRequest manManLuRegisterRequest);
}
