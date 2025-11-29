package com.hex.wanshiwu.v2.nidongde.shanque.api;

import com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse;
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
import retrofit2.http.GET;
import retrofit2.http.Url;

/* compiled from: ShanQueApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueApi */
/* loaded from: classes2.dex */
public interface ShanQueApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31281a = Companion.f31282a;

    /* compiled from: ShanQueApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static ShanQueApi f31284c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31283b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31282a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31285d = LazyJVM.m4423a(ShanQueApi$Companion$retrofitBuilder$2.f31286b);

        @Nullable
        /* renamed from: a */
        public final ShanQueApi m11245a() {
            return f31284c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11243b() {
            Retrofit.Builder value = f31285d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11244a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31284c = (ShanQueApi) m11243b().m156a(baseUrl).m157a().m167a(ShanQueApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Single<ShanQueVideoResponse> m11246a(@Url @NotNull String str);
}
