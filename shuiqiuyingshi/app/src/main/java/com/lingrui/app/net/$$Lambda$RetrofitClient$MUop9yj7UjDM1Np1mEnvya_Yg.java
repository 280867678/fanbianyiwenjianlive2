package com.lingrui.app.net;

import com.lingrui.app.utils.LogUtils;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.net.-$$Lambda$RetrofitClient$MUop9yj7-UjDM1Np1mEnv-ya_Yg  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$RetrofitClient$MUop9yj7UjDM1Np1mEnvya_Yg implements HttpLoggingInterceptor.Logger {
    public static final /* synthetic */ $$Lambda$RetrofitClient$MUop9yj7UjDM1Np1mEnvya_Yg INSTANCE = new $$Lambda$RetrofitClient$MUop9yj7UjDM1Np1mEnvya_Yg();

    private /* synthetic */ $$Lambda$RetrofitClient$MUop9yj7UjDM1Np1mEnvya_Yg() {
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public final void log(String str) {
        LogUtils.e("Retrofit : " + str);
    }
}
