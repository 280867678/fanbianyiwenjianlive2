package com.hex.wanshiwu.v2.nidongde.riye.api;

import com.google.gson.Gson;
import com.hex.wanshiwu.http.RetrofitClient;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: RiYeApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi$Companion$retrofitBuilder$2 */
/* loaded from: classes2.dex */
final class RiYeApi$Companion$retrofitBuilder$2 extends Lambda implements Functions<Retrofit.Builder> {

    /* renamed from: b */
    public static final RiYeApi$Companion$retrofitBuilder$2 f31173b = new RiYeApi$Companion$retrofitBuilder$2();

    public RiYeApi$Companion$retrofitBuilder$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Retrofit.Builder mo3658c() {
        return new Retrofit.Builder().m153a(RetrofitClient.f28656a.m3195r().m3181c(45L, TimeUnit.SECONDS).m3182b(45L, TimeUnit.SECONDS).m3180d(45L, TimeUnit.SECONDS).m3184a(new RiYeInterceptor()).m3188a()).m151a(GsonConverterFactory.m109a(new Gson())).m152a(RxJava2CallAdapterFactory.m112a());
    }
}
