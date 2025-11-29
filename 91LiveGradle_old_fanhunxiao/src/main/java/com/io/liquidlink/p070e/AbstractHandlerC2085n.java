package com.io.liquidlink.p070e;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.io.liquidlink.C2055a;
import com.io.liquidlink.C2062c;
import com.io.liquidlink.C2095g;
import com.io.liquidlink.p066a.C2056a;
import com.io.liquidlink.p067b.C2061b;
import com.io.liquidlink.p071f.C2093d;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.io.liquidlink.e.n */
public abstract class AbstractHandlerC2085n extends Handler {

    /* renamed from: a */
    protected ThreadPoolExecutor f1475a = mo33415a();

    /* renamed from: b */
    protected ThreadPoolExecutor f1476b = mo33416b();

    /* renamed from: c */
    protected Context f1477c;

    /* renamed from: d */
    protected C2055a f1478d;

    /* renamed from: e */
    protected C2061b f1479e;

    /* renamed from: f */
    protected String f1480f;

    /* renamed from: g */
    protected String f1481g;

    /* renamed from: h */
    protected C2062c f1482h;

    /* renamed from: i */
    protected C2095g f1483i;

    /* renamed from: j */
    protected C2056a f1484j;

    /* renamed from: k */
    protected C2093d f1485k;

    /* renamed from: l */
    protected Map f1486l;

    public AbstractHandlerC2085n(Context context, Looper looper, C2055a aVar, C2062c cVar, C2061b bVar) {
        super(looper);
        this.f1477c = context;
        this.f1478d = aVar;
        this.f1479e = bVar;
        this.f1482h = cVar;
        this.f1483i = C2095g.m1871a(context);
        this.f1484j = C2056a.m1725a(context);
        this.f1485k = C2093d.m1864a(context);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public abstract ThreadPoolExecutor mo33415a();

    /* renamed from: a */
    public void mo33433a(long j, AppInstallListener appInstallListener) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = new C2086o(null, Long.valueOf(j), appInstallListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void mo33434a(Uri uri) {
        Message obtain = Message.obtain();
        obtain.what = 12;
        obtain.obj = new C2086o(uri, null, null);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void mo33435a(Uri uri, AppWakeUpListener appWakeUpListener) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = new C2086o(uri, null, appWakeUpListener);
        sendMessage(obtain);
    }

    /* renamed from: a */
    public void mo33436a(String str) {
        Message obtain = Message.obtain();
        obtain.what = 21;
        obtain.obj = new C2086o(str, null, null);
        sendMessage(obtain);
    }

    /* access modifiers changed from: protected */
    /* renamed from: b */
    public abstract ThreadPoolExecutor mo33416b();

    /* renamed from: b */
    public void mo33437b(String str) {
        this.f1480f = str;
    }

    /* access modifiers changed from: protected */
    /* renamed from: d */
    public void mo33418d() {
        ThreadPoolExecutor threadPoolExecutor = this.f1475a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.f1476b;
        if (threadPoolExecutor2 != null) {
            threadPoolExecutor2.shutdown();
        }
        getLooper().quit();
    }

    /* access modifiers changed from: protected */
    /* renamed from: d */
    public void mo33438d(String str) {
        if (!TextUtils.isEmpty(str)) {
            C2061b b = C2061b.m1749b(str);
            if (!this.f1479e.equals(b)) {
                this.f1479e.mo33368a(b);
                this.f1482h.mo33388a(this.f1479e);
                this.f1479e.mo33383i();
            }
            if (!TextUtils.isEmpty(this.f1479e.mo33381h())) {
                this.f1485k.mo33456b(this.f1480f, this.f1479e.mo33381h());
            }
        }
    }

    /* renamed from: e */
    public void mo33439e() {
        Message obtain = Message.obtain();
        obtain.what = 1;
        sendMessage(obtain);
    }

    /* renamed from: g */
    public void mo33440g() {
        Message obtain = Message.obtain();
        obtain.what = 22;
        obtain.obj = null;
        sendMessage(obtain);
    }

    /* renamed from: h */
    public String mo33441h() {
        if (this.f1481g == null) {
            this.f1481g = "";
        }
        return this.f1481g;
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public Map mo33442i() {
        if (this.f1486l == null) {
            this.f1486l = new HashMap();
            this.f1486l.put("deviceId", this.f1483i.mo33466j());
            this.f1486l.put("macAddress", this.f1483i.mo33467k());
            this.f1486l.put("serialNumber", this.f1483i.mo33468l());
            this.f1486l.put("androidId", this.f1483i.mo33469m());
            this.f1486l.put("pkg", this.f1483i.mo33458b());
            this.f1486l.put("certFinger", this.f1483i.mo33459c());
            this.f1486l.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, this.f1483i.mo33460d());
            this.f1486l.put("versionCode", String.valueOf(this.f1483i.mo33461e()));
            this.f1486l.put("apiVersion", "2.5.0");
            this.f1486l.put("dcc", mo33441h());
        }
        this.f1486l.put("installId", TextUtils.isEmpty(this.f1479e.mo33381h()) ? this.f1485k.mo33454a(this.f1480f) : this.f1479e.mo33381h());
        return this.f1486l;
    }
}
