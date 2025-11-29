package com.hex.wanshiwu.v2.nidongde.p363mt.api;

import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2ActorResponse;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2NavInfoResponse;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2VideoListResponse;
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
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: MTApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.MTApi */
/* loaded from: classes2.dex */
public interface MTApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31015a = Companion.f31016a;

    /* compiled from: MTApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.MTApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static MTApi f31018c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31017b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31016a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31019d = LazyJVM.m4423a(MTApi$Companion$retrofitBuilder$2.f31020b);

        @Nullable
        /* renamed from: a */
        public final MTApi m11888a() {
            return f31018c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11886b() {
            Retrofit.Builder value = f31019d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11887a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31018c = (MTApi) m11886b().m156a(baseUrl).m157a().m167a(MTApi.class);
        }
    }

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    @NotNull
    /* renamed from: a */
    Single<MTV2VideoListResponse> m11891a(@Url @NotNull String str);

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    @NotNull
    /* renamed from: b */
    Single<MTV2ActorResponse> m11890b(@Url @NotNull String str);

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST("/api.php/provide/vod")
    @NotNull
    /* renamed from: c */
    Single<MTV2NavInfoResponse> m11889c();

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    @NotNull
    Single<MTV2VideoListResponse> search(@Url @NotNull String str);
}
