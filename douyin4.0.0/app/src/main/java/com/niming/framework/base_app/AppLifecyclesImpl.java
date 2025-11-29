package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.blankj.utilcode.util.LogUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.p285e.HttpsUtils;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.OkHttpClient;

/* renamed from: com.niming.framework.base_app.d */
/* loaded from: classes2.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    /* renamed from: a */
    private void m12093a() {
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo12091a(Context context) {
        Log.d("niming", "===AppLifecyclesImpl attachBaseContext");
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo12092a(Application application) {
        m12093a();
        LogUtils.m31413b("===AppLifecyclesImpl onCreate");
        m12089c(application);
    }

    /* renamed from: c */
    private void m12089c(Application application) {
        OkGo.m12789a().m12786a(application);
        OkHttpClient.C7587a aVar = new OkHttpClient.C7587a();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("OkGo");
        httpLoggingInterceptor.m12537a(HttpLoggingInterceptor.Level.BODY);
        httpLoggingInterceptor.m12535a(Level.INFO);
        aVar.m846a(httpLoggingInterceptor);
        aVar.m836c(60000L, TimeUnit.MILLISECONDS);
        aVar.m833d(60000L, TimeUnit.MILLISECONDS);
        aVar.m843b(60000L, TimeUnit.MILLISECONDS);
        HttpsUtils.C5021a a = HttpsUtils.m12634a();
        aVar.m857a(a.f28351a, a.f28352b);
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: b */
    public void mo12090b(Application application) {
        LogUtils.m31413b("===AppLifecyclesImpl onTerminate");
    }
}
