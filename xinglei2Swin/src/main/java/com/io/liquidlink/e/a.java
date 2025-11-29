package com.io.liquidlink.e;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.io.liquidlink.b.b;
import com.io.liquidlink.c;
import com.pm.liquidlink.c.d;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import com.pm.liquidlink.model.AppData;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class a extends n {
    private d m = d.a(a.class);

    public a(Context context, Looper looper, com.io.liquidlink.a aVar, c cVar, b bVar) {
        super(context, looper, aVar, cVar, bVar);
    }

    private long a(long j) {
        return j <= 0 ? 10 : j;
    }

    private com.io.liquidlink.a.c a(com.io.liquidlink.a.c cVar) {
        com.io.liquidlink.a.c e = this.h.e();
        if (e != null) {
            return e;
        }
        this.h.a(cVar);
        return cVar;
    }

    private String a(boolean z, String str) {
        Object[] objArr = new Object[3];
        objArr[0] = z ? com.pm.liquidlink.c.b.a : "api.liquidlink.cn";
        objArr[1] = this.f;
        objArr[2] = str;
        return String.format("https://%s/api/v2/android/%s/%s", objArr);
    }

    private void b(long j, AppInstallListener appInstallListener) {
        Runnable bVar = new com.io.liquidlink.h.b(this.b, new l(this, j), new m(this, appInstallListener));
        bVar.a(j);
        this.a.execute(bVar);
    }

    private void b(Uri uri, AppWakeUpListener appWakeUpListener) {
        this.a.execute(new com.io.liquidlink.h.b(this.b, new j(this, uri), new k(this, appWakeUpListener, uri)));
    }

    private void b(GetUpdateApkListener getUpdateApkListener) {
        String str = this.c.getApplicationInfo().sourceDir;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.c.getFilesDir());
        stringBuilder.append(File.separator);
        stringBuilder.append(this.c.getPackageName());
        stringBuilder.append(".apk");
        this.a.execute(new e(this, str, stringBuilder.toString(), getUpdateApkListener));
    }

    private void e(String str) {
        this.a.execute(new c(this, str));
    }

    private AppData f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        AppData appData = new AppData();
        JSONObject jSONObject = new JSONObject(str);
        str = "c";
        if (jSONObject.has(str)) {
            appData.setChannel(jSONObject.optString(str));
        }
        str = "d";
        if (jSONObject.has(str) && !jSONObject.isNull(str)) {
            appData.setData(jSONObject.optString(str));
        }
        return appData;
    }

    private void j() {
        this.a.execute(new i(this));
    }

    private void k() {
        this.a.execute(new d(this));
    }

    protected ThreadPoolExecutor a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new b(this), new f(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    protected ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new g(this), new h(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public AppData c() {
        AppData appData = new AppData();
        String str = "";
        appData.setChannel(str);
        appData.setData(str);
        Object a = this.i.a();
        if (!TextUtils.isEmpty(a)) {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(a, 10)));
                Object string = jSONObject.getString("d");
                if (TextUtils.isEmpty(string)) {
                    appData.setData(str);
                } else {
                    appData.setData(string);
                }
                a = jSONObject.getString("c");
                if (TextUtils.isEmpty(a)) {
                    appData.setChannel(str);
                } else {
                    appData.setChannel(a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return appData;
        }
        appData.setData(str);
        return appData;
    }

    protected void d() {
        super.d();
    }

    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            j();
        } else if (i == 2) {
            r4 = (o) message.obj;
            b((Uri) r4.a(), (AppWakeUpListener) r4.c());
        } else if (i == 3) {
            r4 = (o) message.obj;
            b(a(r4.b().longValue()), (AppInstallListener) r4.c());
        } else if (i == 12) {
            e(((Uri) ((o) message.obj).a()).toString());
        } else if (i == 11) {
            k();
        } else if (i == 31) {
            b((GetUpdateApkListener) ((o) message.obj).c());
        } else if (i == 0) {
            d();
        }
    }
}
