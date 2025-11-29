package com.hex.wanshiwu.v2.nidongde.zhibo.api;

import com.hex.wanshiwu.http.RetrofitClient;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: ZhiBoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.ZhiBoApi$Companion$retrofitBuilder$2 */
/* loaded from: classes2.dex */
final class ZhiBoApi$Companion$retrofitBuilder$2 extends Lambda implements Functions<Retrofit.Builder> {

    /* renamed from: b */
    public static final ZhiBoApi$Companion$retrofitBuilder$2 f32165b = new ZhiBoApi$Companion$retrofitBuilder$2();

    public ZhiBoApi$Companion$retrofitBuilder$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Retrofit.Builder mo3658c() {
        return new Retrofit.Builder().m153a(RetrofitClient.f28656a).m151a(GsonConverterFactory.m110a()).m152a(RxJava2CallAdapterFactory.m112a());
    }
}
