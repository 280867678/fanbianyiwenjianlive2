package com.io.liquidlink.p070e;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.io.liquidlink.C2055a;
import com.io.liquidlink.C2062c;
import com.io.liquidlink.p066a.C2058c;
import com.io.liquidlink.p067b.C2061b;
import com.io.liquidlink.p073h.RunnableC2104b;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.p089c.C2717b;
import com.pm.liquidlink.p089c.C2719d;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.e.a */
public class HandlerC2072a extends AbstractHandlerC2085n {
    public HandlerC2072a(Context context, Looper looper, C2055a aVar, C2062c cVar, C2061b bVar) {
        super(context, looper, aVar, cVar, bVar);
        C2719d.m2095a(HandlerC2072a.class);
    }

    /* renamed from: a */
    private long m1802a(long j) {
        if (j <= 0) {
            return 10;
        }
        return j;
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public C2058c m1803a(C2058c cVar) {
        C2058c e = this.f1482h.mo33396e();
        if (e != null) {
            return e;
        }
        this.f1482h.mo33387a(cVar);
        return cVar;
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public String m1807a(boolean z, String str) {
        Object[] objArr = new Object[3];
        objArr[0] = z ? C2717b.f1803a : "api.liquidlink.cn";
        objArr[1] = this.f1480f;
        objArr[2] = str;
        return String.format("https://%s/api/v2/android/%s/%s", objArr);
    }

    /* renamed from: b */
    private void m1808b(long j, AppInstallListener appInstallListener) {
        RunnableC2104b bVar = new RunnableC2104b(this.f1476b, new CallableC2083l(this, j), new C2084m(this, appInstallListener));
        bVar.mo33492a(j);
        this.f1475a.execute(bVar);
    }

    /* renamed from: b */
    private void m1809b(Uri uri, AppWakeUpListener appWakeUpListener) {
        this.f1475a.execute(new RunnableC2104b(this.f1476b, new CallableC2081j(this, uri), new C2082k(this, appWakeUpListener, uri)));
    }

    /* renamed from: b */
    private void m1810b(GetUpdateApkListener getUpdateApkListener) {
        String str = this.f1477c.getApplicationInfo().sourceDir;
        this.f1475a.execute(new RunnableC2076e(this, str, this.f1477c.getFilesDir() + File.separator + this.f1477c.getPackageName() + ".apk", getUpdateApkListener));
    }

    /* renamed from: e */
    private void m1811e(String str) {
        this.f1475a.execute(new RunnableC2074c(this, str));
    }

    /* access modifiers changed from: private */
    /* renamed from: f */
    public AppData m1812f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        AppData appData = new AppData();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("c")) {
            appData.setChannel(jSONObject.optString("c"));
        }
        if (jSONObject.has("d") && !jSONObject.isNull("d")) {
            appData.setData(jSONObject.optString("d"));
        }
        return appData;
    }

    /* renamed from: j */
    private void m1813j() {
        this.f1475a.execute(new RunnableC2080i(this));
    }

    /* renamed from: k */
    private void m1814k() {
        this.f1475a.execute(new RunnableC2075d(this));
    }

    /* access modifiers changed from: protected */
    @Override // com.p065io.liquidlink.p070e.AbstractHandlerC2085n
    /* renamed from: a */
    public ThreadPoolExecutor mo33415a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadFactoryC2073b(this), new RejectedExecutionHandlerC2077f(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* access modifiers changed from: protected */
    @Override // com.p065io.liquidlink.p070e.AbstractHandlerC2085n
    /* renamed from: b */
    public ThreadPoolExecutor mo33416b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadFactoryC2078g(this), new RejectedExecutionHandlerC2079h(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: c */
    public AppData mo33417c() {
        AppData appData = new AppData();
        appData.setChannel("");
        appData.setData("");
        String a = this.f1483i.mo33457a();
        if (!TextUtils.isEmpty(a)) {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(a, 10)));
                String string = jSONObject.getString("d");
                if (TextUtils.isEmpty(string)) {
                    appData.setData("");
                } else {
                    appData.setData(string);
                }
                String string2 = jSONObject.getString("c");
                if (TextUtils.isEmpty(string2)) {
                    appData.setChannel("");
                } else {
                    appData.setChannel(string2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return appData;
        }
        appData.setData("");
        return appData;
    }

    /* access modifiers changed from: protected */
    @Override // com.p065io.liquidlink.p070e.AbstractHandlerC2085n
    /* renamed from: d */
    public void mo33418d() {
        super.mo33418d();
    }

    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            m1813j();
        } else if (i == 2) {
            C2086o oVar = (C2086o) message.obj;
            m1809b((Uri) oVar.mo33443a(), (AppWakeUpListener) oVar.mo33445c());
        } else if (i == 3) {
            C2086o oVar2 = (C2086o) message.obj;
            m1808b(m1802a(oVar2.mo33444b().longValue()), (AppInstallListener) oVar2.mo33445c());
        } else if (i == 12) {
            m1811e(((Uri) ((C2086o) message.obj).mo33443a()).toString());
        } else if (i == 11) {
            m1814k();
        } else if (i == 31) {
            m1810b((GetUpdateApkListener) ((C2086o) message.obj).mo33445c());
        } else if (i == 0) {
            mo33418d();
        }
    }
}
