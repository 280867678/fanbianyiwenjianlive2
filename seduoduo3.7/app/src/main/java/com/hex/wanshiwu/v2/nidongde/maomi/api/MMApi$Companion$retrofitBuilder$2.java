package com.hex.wanshiwu.v2.nidongde.maomi.api;

import com.hex.wanshiwu.http.RetrofitClient;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;

/* compiled from: MMApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi$Companion$retrofitBuilder$2 */
/* loaded from: classes2.dex */
final class MMApi$Companion$retrofitBuilder$2 extends Lambda implements Functions<Retrofit.Builder> {

    /* renamed from: b */
    public static final MMApi$Companion$retrofitBuilder$2 f30975b = new MMApi$Companion$retrofitBuilder$2();

    public MMApi$Companion$retrofitBuilder$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Retrofit.Builder mo3658c() {
        return new Retrofit.Builder().m153a(RetrofitClient.f28656a).m151a(MMCovertFactory.m11955a()).m152a(RxJava2CallAdapterFactory.m112a());
    }
}
