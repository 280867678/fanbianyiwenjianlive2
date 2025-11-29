package com.hex.wanshiwu.v2.nidongde.fiftygrey.api;

import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGHeaderInterceptor;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: FGApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi$Companion$retrofitBuilder$2 */
/* loaded from: classes2.dex */
final class FGApi$Companion$retrofitBuilder$2 extends Lambda implements Functions<Retrofit.Builder> {

    /* renamed from: b */
    public static final FGApi$Companion$retrofitBuilder$2 f29712b = new FGApi$Companion$retrofitBuilder$2();

    public FGApi$Companion$retrofitBuilder$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Retrofit.Builder mo3658c() {
        return new Retrofit.Builder().m153a(RetrofitClient.f28656a.m3195r().m3184a(new FGHeaderInterceptor()).m3188a()).m151a(GsonConverterFactory.m110a()).m152a(RxJava2CallAdapterFactory.m112a());
    }
}
