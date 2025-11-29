package com.io.liquidlink.e;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.io.liquidlink.a;
import com.io.liquidlink.b.b;
import com.io.liquidlink.c;
import com.io.liquidlink.f.d;
import com.io.liquidlink.g;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public abstract class n extends Handler {

    /* renamed from: a  reason: collision with root package name */
    protected ThreadPoolExecutor f543a = a();

    /* renamed from: b  reason: collision with root package name */
    protected ThreadPoolExecutor f544b = b();
    protected Context c;
    protected a d;
    protected b e;
    protected String f;
    protected String g;
    protected c h;
    protected g i;
    protected com.io.liquidlink.a.a j;
    protected d k;
    protected Map l;

    public n(Context context, Looper looper, a aVar, c cVar, b bVar) {
        super(looper);
        this.c = context;
        this.d = aVar;
        this.e = bVar;
        this.h = cVar;
        this.i = g.a(context);
        this.j = com.io.liquidlink.a.a.a(context);
        this.k = d.a(context);
    }

    protected abstract ThreadPoolExecutor a();

    public void a(long j, AppInstallListener appInstallListener) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = new o(null, Long.valueOf(j), appInstallListener);
        sendMessage(obtain);
    }

    public void a(Uri uri) {
        Message obtain = Message.obtain();
        obtain.what = 12;
        obtain.obj = new o(uri, null, null);
        sendMessage(obtain);
    }

    public void a(Uri uri, AppWakeUpListener appWakeUpListener) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = new o(uri, null, appWakeUpListener);
        sendMessage(obtain);
    }

    public void a(String str) {
        Message obtain = Message.obtain();
        obtain.what = 21;
        obtain.obj = new o(str, null, null);
        sendMessage(obtain);
    }

    protected abstract ThreadPoolExecutor b();

    public void b(String str) {
        this.f = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        ThreadPoolExecutor threadPoolExecutor = this.f543a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.f544b;
        if (threadPoolExecutor2 != null) {
            threadPoolExecutor2.shutdown();
        }
        getLooper().quit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            b b2 = b.b(str);
            if (!this.e.equals(b2)) {
                this.e.a(b2);
                this.h.a(this.e);
                this.e.i();
            }
            if (!TextUtils.isEmpty(this.e.h())) {
                this.k.b(this.f, this.e.h());
            }
        }
    }

    public void e() {
        Message obtain = Message.obtain();
        obtain.what = 1;
        sendMessage(obtain);
    }

    public void g() {
        Message obtain = Message.obtain();
        obtain.what = 22;
        obtain.obj = null;
        sendMessage(obtain);
    }

    public String h() {
        if (this.g == null) {
            this.g = "";
        }
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map i() {
        if (this.l == null) {
            this.l = new HashMap();
            this.l.put("deviceId", this.i.j());
            this.l.put("macAddress", this.i.k());
            this.l.put("serialNumber", this.i.l());
            this.l.put("androidId", this.i.m());
            this.l.put("pkg", this.i.b());
            this.l.put("certFinger", this.i.c());
            this.l.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, this.i.d());
            this.l.put("versionCode", String.valueOf(this.i.e()));
            this.l.put("apiVersion", "2.5.0");
            this.l.put("dcc", h());
        }
        this.l.put("installId", TextUtils.isEmpty(this.e.h()) ? this.k.a(this.f) : this.e.h());
        return this.l;
    }
}
