package com.hex.wanshiwu.v2.nidongde.loufeng.api;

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
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: LFApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.api.LFApi */
/* loaded from: classes2.dex */
public interface LFApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30423a = Companion.f30424a;

    /* compiled from: LFApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.api.LFApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static LFApi f30426c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30425b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30424a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30427d = LazyJVM.m4423a(LFApi$Companion$retrofitBuilder$2.f30428b);

        @Nullable
        /* renamed from: a */
        public final LFApi m12640a() {
            return f30426c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m12638b() {
            Retrofit.Builder value = f30427d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m12639a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30426c = (LFApi) m12638b().m156a(baseUrl).m157a().m167a(LFApi.class);
        }
    }

    @NotNull
    @FormUrlEncoded
    @Headers({"APPIMAGE:100", "VERSIONNAME:1.0.0"})
    @POST
    /* renamed from: a */
    Observable<ResponseBody> m12641a(@Url @NotNull String str, @Field("request") @NotNull String str2);
}
