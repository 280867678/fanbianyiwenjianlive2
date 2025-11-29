package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.blankj.utilcode.util.LogUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.p261e.HttpsUtils;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.OkHttpClient;

/* renamed from: com.niming.framework.base_app.d */
/* loaded from: classes2.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    /* renamed from: a */
    private void m9710a() {
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo9708a(Context context) {
        Log.d("niming", "===AppLifecyclesImpl attachBaseContext");
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo9709a(Application application) {
        m9710a();
        LogUtils.m27671b("===AppLifecyclesImpl onCreate");
        m9706c(application);
    }

    /* renamed from: c */
    private void m9706c(Application application) {
        OkGo.m10376a().m10373a(application);
        OkHttpClient.C6519a aVar = new OkHttpClient.C6519a();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("OkGo");
        httpLoggingInterceptor.m10125a(HttpLoggingInterceptor.Level.BODY);
        httpLoggingInterceptor.m10123a(Level.INFO);
        aVar.m846a(httpLoggingInterceptor);
        aVar.m836c(60000L, TimeUnit.MILLISECONDS);
        aVar.m833d(60000L, TimeUnit.MILLISECONDS);
        aVar.m843b(60000L, TimeUnit.MILLISECONDS);
        HttpsUtils.C4632a a = HttpsUtils.m10221a();
        aVar.m857a(a.f26167a, a.f26168b);
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: b */
    public void mo9707b(Application application) {
        LogUtils.m27671b("===AppLifecyclesImpl onTerminate");
    }
}
