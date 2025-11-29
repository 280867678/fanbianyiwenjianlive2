package com.p037io.liquidlink.p042e;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.cons.C1003c;
import com.p037io.liquidlink.C3037a;
import com.p037io.liquidlink.C3044c;
import com.p037io.liquidlink.C3077g;
import com.p037io.liquidlink.p038a.C3038a;
import com.p037io.liquidlink.p039b.C3043b;
import com.p037io.liquidlink.p043f.C3075d;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.io.liquidlink.e.n */
/* loaded from: classes7.dex */
public abstract class AbstractHandlerC3067n extends Handler {

    /* renamed from: a */
    protected ThreadPoolExecutor f1311a = mo1403a();

    /* renamed from: b */
    protected ThreadPoolExecutor f1312b = mo1401b();

    /* renamed from: c */
    protected Context f1313c;

    /* renamed from: d */
    protected C3037a f1314d;

    /* renamed from: e */
    protected C3043b f1315e;

    /* renamed from: f */
    protected String f1316f;

    /* renamed from: g */
    protected String f1317g;

    /* renamed from: h */
    protected C3044c f1318h;

    /* renamed from: i */
    protected C3077g f1319i;

    /* renamed from: j */
    protected C3038a f1320j;

    /* renamed from: k */
    protected C3075d f1321k;

    /* renamed from: l */
    protected Map f1322l;

    public AbstractHandlerC3067n(Context context, Looper looper, C3037a aVar, C3044c cVar, C3043b bVar) {
        super(looper);
        this.f1313c = context;
        this.f1314d = aVar;
        this.f1315e = bVar;
        this.f1318h = cVar;
        this.f1319i = C3077g.m1380a(context);
        this.f1320j = C3038a.m1518a(context);
        this.f1321k = C3075d.m1388a(context);
    }

    /* renamed from: a */
    protected abstract ThreadPoolExecutor mo1403a();

    /* renamed from: a */
    public void m1419a(long j, AppInstallListener appInstallListener) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = new C3068o(null, Long.valueOf(j), appInstallListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1418a(Uri uri) {
        Message obtain = Message.obtain();
        obtain.what = 12;
        obtain.obj = new C3068o(uri, null, null);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1417a(Uri uri, AppWakeUpListener appWakeUpListener) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = new C3068o(uri, null, appWakeUpListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1416a(GetUpdateApkListener getUpdateApkListener) {
        Message obtain = Message.obtain();
        obtain.what = 31;
        obtain.obj = new C3068o(null, null, getUpdateApkListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1415a(String str) {
        Message obtain = Message.obtain();
        obtain.what = 21;
        obtain.obj = new C3068o(str, null, null);
        sendMessage(obtain);
    }

    /* renamed from: b */
    protected abstract ThreadPoolExecutor mo1401b();

    /* renamed from: b */
    public void m1414b(String str) {
        this.f1316f = str;
    }

    /* renamed from: c */
    public void m1413c(String str) {
        this.f1317g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo1399d() {
        ThreadPoolExecutor threadPoolExecutor = this.f1311a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.f1312b;
        if (threadPoolExecutor2 != null) {
            threadPoolExecutor2.shutdown();
        }
        getLooper().quit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m1412d(String str) {
        if (!TextUtils.isEmpty(str)) {
            C3043b b = C3043b.m1482b(str);
            if (!this.f1315e.equals(b)) {
                this.f1315e.m1488a(b);
                this.f1318h.m1470a(this.f1315e);
                this.f1315e.m1473i();
            }
            if (!TextUtils.isEmpty(this.f1315e.m1474h())) {
                this.f1321k.m1385b(this.f1316f, this.f1315e.m1474h());
            }
        }
    }

    /* renamed from: e */
    public void m1411e() {
        Message obtain = Message.obtain();
        obtain.what = 1;
        sendMessage(obtain);
    }

    /* renamed from: f */
    public void m1410f() {
        Message obtain = Message.obtain();
        obtain.what = 11;
        obtain.obj = null;
        sendMessage(obtain);
    }

    /* renamed from: g */
    public void m1409g() {
        Message obtain = Message.obtain();
        obtain.what = 22;
        obtain.obj = null;
        sendMessage(obtain);
    }

    /* renamed from: h */
    public String m1408h() {
        if (this.f1317g == null) {
            this.f1317g = "";
        }
        return this.f1317g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public Map m1407i() {
        if (this.f1322l == null) {
            this.f1322l = new HashMap();
            this.f1322l.put("deviceId", this.f1319i.m1371j());
            this.f1322l.put("macAddress", this.f1319i.m1370k());
            this.f1322l.put("serialNumber", this.f1319i.m1369l());
            this.f1322l.put("androidId", this.f1319i.m1368m());
            this.f1322l.put("pkg", this.f1319i.m1379b());
            this.f1322l.put("certFinger", this.f1319i.m1378c());
            this.f1322l.put("version", this.f1319i.m1377d());
            this.f1322l.put("versionCode", String.valueOf(this.f1319i.m1376e()));
            this.f1322l.put(C1003c.f455m, "2.5.0");
            this.f1322l.put("dcc", m1408h());
        }
        this.f1322l.put("installId", TextUtils.isEmpty(this.f1315e.m1474h()) ? this.f1321k.m1387a(this.f1316f) : this.f1315e.m1474h());
        return this.f1322l;
    }
}
