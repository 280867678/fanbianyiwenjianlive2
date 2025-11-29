package com.hex.wanshiwu.v2.nidongde.fiftygrey.api;

import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.request.FGRequest;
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
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: FGApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi */
/* loaded from: classes2.dex */
public interface FGApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29707a = Companion.f29708a;

    /* compiled from: FGApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static FGApi f29710c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29709b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29708a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29711d = LazyJVM.m4423a(FGApi$Companion$retrofitBuilder$2.f29712b);

        @Nullable
        /* renamed from: a */
        public final FGApi m13733a() {
            return f29710c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m13731b() {
            Retrofit.Builder value = f29711d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m13732a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29710c = (FGApi) m13731b().m156a(baseUrl).m157a().m167a(FGApi.class);
        }
    }

    @POST
    @NotNull
    /* renamed from: a */
    Single<FGEncryptResponse> m13735a(@Url @NotNull String str, @Body @NotNull FGRequest fGRequest);

    @POST
    @NotNull
    /* renamed from: b */
    Single<FGEncryptResponse> m13734b(@Url @NotNull String str, @Body @NotNull FGRequest fGRequest);
}
