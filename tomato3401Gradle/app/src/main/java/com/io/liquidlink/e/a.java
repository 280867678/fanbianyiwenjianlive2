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

/* loaded from: classes3.dex */
public class a extends n {
    public a(Context context, Looper looper, com.io.liquidlink.a aVar, c cVar, b bVar) {
        super(context, looper, aVar, cVar, bVar);
        d.a(a.class);
    }

    private long a(long j) {
        if (j <= 0) {
            return 10L;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.io.liquidlink.a.c a(com.io.liquidlink.a.c cVar) {
        com.io.liquidlink.a.c e = this.h.e();
        if (e != null) {
            return e;
        }
        this.h.a(cVar);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(boolean z, String str) {
        Object[] objArr = new Object[3];
        objArr[0] = z ? com.pm.liquidlink.c.b.f642a : "api.liquidlink.cn";
        objArr[1] = this.f;
        objArr[2] = str;
        return String.format("https://%s/api/v2/android/%s/%s", objArr);
    }

    private void b(long j, AppInstallListener appInstallListener) {
        com.io.liquidlink.h.b bVar = new com.io.liquidlink.h.b(this.f544b, new l(this, j), new m(this, appInstallListener));
        bVar.a(j);
        this.f543a.execute(bVar);
    }

    private void b(Uri uri, AppWakeUpListener appWakeUpListener) {
        this.f543a.execute(new com.io.liquidlink.h.b(this.f544b, new j(this, uri), new k(this, appWakeUpListener, uri)));
    }

    private void b(GetUpdateApkListener getUpdateApkListener) {
        String str = this.c.getApplicationInfo().sourceDir;
        this.f543a.execute(new e(this, str, this.c.getFilesDir() + File.separator + this.c.getPackageName() + ".apk", getUpdateApkListener));
    }

    private void e(String str) {
        this.f543a.execute(new c(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AppData f(String str) {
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

    private void j() {
        this.f543a.execute(new i(this));
    }

    private void k() {
        this.f543a.execute(new d(this));
    }

    @Override // com.io.liquidlink.e.n
    protected ThreadPoolExecutor a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new b(this), new f(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    @Override // com.io.liquidlink.e.n
    protected ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new g(this), new h(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public AppData c() {
        AppData appData = new AppData();
        appData.setChannel("");
        appData.setData("");
        String a2 = this.i.a();
        if (!TextUtils.isEmpty(a2)) {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(a2, 10)));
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
    @Override // com.io.liquidlink.e.n
    public void d() {
        super.d();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            j();
        } else if (i == 2) {
            o oVar = (o) message.obj;
            b((Uri) oVar.a(), (AppWakeUpListener) oVar.c());
        } else if (i == 3) {
            o oVar2 = (o) message.obj;
            b(a(oVar2.b().longValue()), (AppInstallListener) oVar2.c());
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
