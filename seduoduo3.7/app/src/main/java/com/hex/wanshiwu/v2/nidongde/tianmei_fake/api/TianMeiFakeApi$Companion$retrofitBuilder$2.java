package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api;

import com.google.gson.Gson;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeInterceptor;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: TianMeiFakeApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi$Companion$retrofitBuilder$2 */
/* loaded from: classes2.dex */
final class TianMeiFakeApi$Companion$retrofitBuilder$2 extends Lambda implements Functions<Retrofit.Builder> {

    /* renamed from: b */
    public static final TianMeiFakeApi$Companion$retrofitBuilder$2 f31368b = new TianMeiFakeApi$Companion$retrofitBuilder$2();

    public TianMeiFakeApi$Companion$retrofitBuilder$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Retrofit.Builder mo3658c() {
        return new Retrofit.Builder().m153a(RetrofitClient.f28656a.m3195r().m3184a(new TianMeiFakeInterceptor()).m3188a()).m151a(GsonConverterFactory.m109a(new Gson())).m152a(RxJava2CallAdapterFactory.m112a());
    }
}
