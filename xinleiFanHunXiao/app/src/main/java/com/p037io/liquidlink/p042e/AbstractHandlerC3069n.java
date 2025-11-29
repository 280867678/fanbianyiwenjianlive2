package com.p037io.liquidlink.p042e;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.cons.C1003c;
import com.p037io.liquidlink.C3039a;
import com.p037io.liquidlink.C3046c;
import com.p037io.liquidlink.C3079g;
import com.p037io.liquidlink.p038a.C3040a;
import com.p037io.liquidlink.p039b.C3045b;
import com.p037io.liquidlink.p043f.C3077d;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.io.liquidlink.e.n */
/* loaded from: classes6.dex */
public abstract class AbstractHandlerC3069n extends Handler {

    /* renamed from: a */
    protected ThreadPoolExecutor f1311a = mo1530a();

    /* renamed from: b */
    protected ThreadPoolExecutor f1312b = mo1528b();

    /* renamed from: c */
    protected Context f1313c;

    /* renamed from: d */
    protected C3039a f1314d;

    /* renamed from: e */
    protected C3045b f1315e;

    /* renamed from: f */
    protected String f1316f;

    /* renamed from: g */
    protected String f1317g;

    /* renamed from: h */
    protected C3046c f1318h;

    /* renamed from: i */
    protected C3079g f1319i;

    /* renamed from: j */
    protected C3040a f1320j;

    /* renamed from: k */
    protected C3077d f1321k;

    /* renamed from: l */
    protected Map f1322l;

    public AbstractHandlerC3069n(Context context, Looper looper, C3039a aVar, C3046c cVar, C3045b bVar) {
        super(looper);
        this.f1313c = context;
        this.f1314d = aVar;
        this.f1315e = bVar;
        this.f1318h = cVar;
        this.f1319i = C3079g.m1507a(context);
        this.f1320j = C3040a.m1645a(context);
        this.f1321k = C3077d.m1515a(context);
    }

    /* renamed from: a */
    protected abstract ThreadPoolExecutor mo1530a();

    /* renamed from: a */
    public void m1546a(long j, AppInstallListener appInstallListener) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = new C3070o(null, Long.valueOf(j), appInstallListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1545a(Uri uri) {
        Message obtain = Message.obtain();
        obtain.what = 12;
        obtain.obj = new C3070o(uri, null, null);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1544a(Uri uri, AppWakeUpListener appWakeUpListener) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = new C3070o(uri, null, appWakeUpListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1543a(GetUpdateApkListener getUpdateApkListener) {
        Message obtain = Message.obtain();
        obtain.what = 31;
        obtain.obj = new C3070o(null, null, getUpdateApkListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void m1542a(String str) {
        Message obtain = Message.obtain();
        obtain.what = 21;
        obtain.obj = new C3070o(str, null, null);
        sendMessage(obtain);
    }

    /* renamed from: b */
    protected abstract ThreadPoolExecutor mo1528b();

    /* renamed from: b */
    public void m1541b(String str) {
        this.f1316f = str;
    }

    /* renamed from: c */
    public void m1540c(String str) {
        this.f1317g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo1526d() {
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
    public void m1539d(String str) {
        if (!TextUtils.isEmpty(str)) {
            C3045b b = C3045b.m1609b(str);
            if (!this.f1315e.equals(b)) {
                this.f1315e.m1615a(b);
                this.f1318h.m1597a(this.f1315e);
                this.f1315e.m1600i();
            }
            if (!TextUtils.isEmpty(this.f1315e.m1601h())) {
                this.f1321k.m1512b(this.f1316f, this.f1315e.m1601h());
            }
        }
    }

    /* renamed from: e */
    public void m1538e() {
        Message obtain = Message.obtain();
        obtain.what = 1;
        sendMessage(obtain);
    }

    /* renamed from: f */
    public void m1537f() {
        Message obtain = Message.obtain();
        obtain.what = 11;
        obtain.obj = null;
        sendMessage(obtain);
    }

    /* renamed from: g */
    public void m1536g() {
        Message obtain = Message.obtain();
        obtain.what = 22;
        obtain.obj = null;
        sendMessage(obtain);
    }

    /* renamed from: h */
    public String m1535h() {
        if (this.f1317g == null) {
            this.f1317g = "";
        }
        return this.f1317g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public Map m1534i() {
        if (this.f1322l == null) {
            this.f1322l = new HashMap();
            this.f1322l.put("deviceId", this.f1319i.m1498j());
            this.f1322l.put("macAddress", this.f1319i.m1497k());
            this.f1322l.put("serialNumber", this.f1319i.m1496l());
            this.f1322l.put("androidId", this.f1319i.m1495m());
            this.f1322l.put("pkg", this.f1319i.m1506b());
            this.f1322l.put("certFinger", this.f1319i.m1505c());
            this.f1322l.put("version", this.f1319i.m1504d());
            this.f1322l.put("versionCode", String.valueOf(this.f1319i.m1503e()));
            this.f1322l.put(C1003c.f455m, "2.5.0");
            this.f1322l.put("dcc", m1535h());
        }
        this.f1322l.put("installId", TextUtils.isEmpty(this.f1315e.m1601h()) ? this.f1321k.m1514a(this.f1316f) : this.f1315e.m1601h());
        return this.f1322l;
    }
}
