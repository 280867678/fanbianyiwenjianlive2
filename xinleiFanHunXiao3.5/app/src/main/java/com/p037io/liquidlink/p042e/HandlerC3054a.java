package com.p037io.liquidlink.p042e;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.p037io.liquidlink.C3037a;
import com.p037io.liquidlink.C3044c;
import com.p037io.liquidlink.p038a.C3040c;
import com.p037io.liquidlink.p039b.C3043b;
import com.p037io.liquidlink.p045h.RunnableC3086b;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.p057c.C3577b;
import com.p054pm.liquidlink.p057c.C3579d;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.e.a */
/* loaded from: classes7.dex */
public class HandlerC3054a extends AbstractHandlerC3067n {

    /* renamed from: m */
    private C3579d f1287m = C3579d.m1260a(HandlerC3054a.class);

    public HandlerC3054a(Context context, Looper looper, C3037a aVar, C3044c cVar, C3043b bVar) {
        super(context, looper, aVar, cVar, bVar);
    }

    /* renamed from: a */
    private long m1436a(long j) {
        if (j <= 0) {
            return 10L;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C3040c m1435a(C3040c cVar) {
        C3040c e = this.f1318h.m1461e();
        if (e != null) {
            return e;
        }
        this.f1318h.m1471a(cVar);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m1431a(boolean z, String str) {
        Object[] objArr = new Object[3];
        objArr[0] = z ? C3577b.f1494a : "api.liquidlink.cn";
        objArr[1] = this.f1316f;
        objArr[2] = str;
        return String.format("https://%s/api/v2/android/%s/%s", objArr);
    }

    /* renamed from: b */
    private void m1430b(long j, AppInstallListener appInstallListener) {
        RunnableC3086b bVar = new RunnableC3086b(this.f1312b, new CallableC3065l(this, j), new C3066m(this, appInstallListener));
        bVar.m1333a(j);
        this.f1311a.execute(bVar);
    }

    /* renamed from: b */
    private void m1429b(Uri uri, AppWakeUpListener appWakeUpListener) {
        this.f1311a.execute(new RunnableC3086b(this.f1312b, new CallableC3063j(this, uri), new C3064k(this, appWakeUpListener, uri)));
    }

    /* renamed from: b */
    private void m1428b(GetUpdateApkListener getUpdateApkListener) {
        String str = this.f1313c.getApplicationInfo().sourceDir;
        this.f1311a.execute(new RunnableC3058e(this, str, this.f1313c.getFilesDir() + File.separator + this.f1313c.getPackageName() + ".apk", getUpdateApkListener));
    }

    /* renamed from: e */
    private void m1426e(String str) {
        this.f1311a.execute(new RunnableC3056c(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public AppData m1425f(String str) {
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
    private void m1424j() {
        this.f1311a.execute(new RunnableC3062i(this));
    }

    /* renamed from: k */
    private void m1423k() {
        this.f1311a.execute(new RunnableC3057d(this));
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3067n
    /* renamed from: a */
    protected ThreadPoolExecutor mo1403a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadFactoryC3055b(this), new RejectedExecutionHandlerC3059f(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3067n
    /* renamed from: b */
    protected ThreadPoolExecutor mo1401b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadFactoryC3060g(this), new RejectedExecutionHandlerC3061h(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: c */
    public AppData m1427c() {
        AppData appData = new AppData();
        appData.setChannel("");
        appData.setData("");
        String a = this.f1319i.m1381a();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3067n
    /* renamed from: d */
    public void mo1399d() {
        super.mo1399d();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            m1424j();
        } else if (i == 2) {
            C3068o oVar = (C3068o) message.obj;
            m1429b((Uri) oVar.m1406a(), (AppWakeUpListener) oVar.m1404c());
        } else if (i == 3) {
            C3068o oVar2 = (C3068o) message.obj;
            m1430b(m1436a(oVar2.m1405b().longValue()), (AppInstallListener) oVar2.m1404c());
        } else if (i == 12) {
            m1426e(((Uri) ((C3068o) message.obj).m1406a()).toString());
        } else if (i == 11) {
            m1423k();
        } else if (i == 31) {
            m1428b((GetUpdateApkListener) ((C3068o) message.obj).m1404c());
        } else if (i == 0) {
            mo1399d();
        }
    }
}
