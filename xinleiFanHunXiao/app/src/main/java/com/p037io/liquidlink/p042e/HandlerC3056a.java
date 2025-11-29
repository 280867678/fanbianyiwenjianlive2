package com.p037io.liquidlink.p042e;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.p037io.liquidlink.C3039a;
import com.p037io.liquidlink.C3046c;
import com.p037io.liquidlink.p038a.C3042c;
import com.p037io.liquidlink.p039b.C3045b;
import com.p037io.liquidlink.p045h.RunnableC3088b;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.p057c.C3589b;
import com.p054pm.liquidlink.p057c.C3591d;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.e.a */
/* loaded from: classes7.dex */
public class HandlerC3056a extends AbstractHandlerC3069n {

    /* renamed from: m */
    private C3591d f1287m = C3591d.m1387a(HandlerC3056a.class);

    public HandlerC3056a(Context context, Looper looper, C3039a aVar, C3046c cVar, C3045b bVar) {
        super(context, looper, aVar, cVar, bVar);
    }

    /* renamed from: a */
    private long m1563a(long j) {
        if (j <= 0) {
            return 10L;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C3042c m1562a(C3042c cVar) {
        C3042c e = this.f1318h.m1588e();
        if (e != null) {
            return e;
        }
        this.f1318h.m1598a(cVar);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m1558a(boolean z, String str) {
        Object[] objArr = new Object[3];
        objArr[0] = z ? C3589b.f1495a : "api.liquidlink.cn";
        objArr[1] = this.f1316f;
        objArr[2] = str;
        return String.format("https://%s/api/v2/android/%s/%s", objArr);
    }

    /* renamed from: b */
    private void m1557b(long j, AppInstallListener appInstallListener) {
        RunnableC3088b bVar = new RunnableC3088b(this.f1312b, new CallableC3067l(this, j), new C3068m(this, appInstallListener));
        bVar.m1460a(j);
        this.f1311a.execute(bVar);
    }

    /* renamed from: b */
    private void m1556b(Uri uri, AppWakeUpListener appWakeUpListener) {
        this.f1311a.execute(new RunnableC3088b(this.f1312b, new CallableC3065j(this, uri), new C3066k(this, appWakeUpListener, uri)));
    }

    /* renamed from: b */
    private void m1555b(GetUpdateApkListener getUpdateApkListener) {
        String str = this.f1313c.getApplicationInfo().sourceDir;
        this.f1311a.execute(new RunnableC3060e(this, str, this.f1313c.getFilesDir() + File.separator + this.f1313c.getPackageName() + ".apk", getUpdateApkListener));
    }

    /* renamed from: e */
    private void m1553e(String str) {
        this.f1311a.execute(new RunnableC3058c(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public AppData m1552f(String str) {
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
    private void m1551j() {
        this.f1311a.execute(new RunnableC3064i(this));
    }

    /* renamed from: k */
    private void m1550k() {
        this.f1311a.execute(new RunnableC3059d(this));
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3069n
    /* renamed from: a */
    protected ThreadPoolExecutor mo1530a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadFactoryC3057b(this), new RejectedExecutionHandlerC3061f(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3069n
    /* renamed from: b */
    protected ThreadPoolExecutor mo1528b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadFactoryC3062g(this), new RejectedExecutionHandlerC3063h(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: c */
    public AppData m1554c() {
        AppData appData = new AppData();
        appData.setChannel("");
        appData.setData("");
        String a = this.f1319i.m1508a();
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
    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3069n
    /* renamed from: d */
    public void mo1526d() {
        super.mo1526d();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            m1551j();
        } else if (i == 2) {
            C3070o oVar = (C3070o) message.obj;
            m1556b((Uri) oVar.m1533a(), (AppWakeUpListener) oVar.m1531c());
        } else if (i == 3) {
            C3070o oVar2 = (C3070o) message.obj;
            m1557b(m1563a(oVar2.m1532b().longValue()), (AppInstallListener) oVar2.m1531c());
        } else if (i == 12) {
            m1553e(((Uri) ((C3070o) message.obj).m1533a()).toString());
        } else if (i == 11) {
            m1550k();
        } else if (i == 31) {
            m1555b((GetUpdateApkListener) ((C3070o) message.obj).m1531c());
        } else if (i == 0) {
            mo1526d();
        }
    }
}
