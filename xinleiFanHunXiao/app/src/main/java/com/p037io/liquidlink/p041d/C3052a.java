package com.p037io.liquidlink.p041d;

import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.alipay.sdk.util.C1047i;
import com.p037io.liquidlink.C3039a;
import com.p037io.liquidlink.C3046c;
import com.p037io.liquidlink.p039b.C3045b;
import com.p037io.liquidlink.p042e.HandlerC3071p;
import com.p054pm.liquidlink.p057c.C3591d;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.io.liquidlink.d.a */
/* loaded from: classes6.dex */
public class C3052a {

    /* renamed from: a */
    private LinkedBlockingQueue f1273a = new LinkedBlockingQueue(1);

    /* renamed from: b */
    private C3591d f1274b = C3591d.m1387a(C3052a.class);

    /* renamed from: c */
    private volatile boolean f1275c = true;

    /* renamed from: d */
    private Thread f1276d = new Thread(new RunnableC3053b(this));

    /* renamed from: e */
    private Application f1277e;

    /* renamed from: f */
    private int f1278f;

    /* renamed from: g */
    private Application.ActivityLifecycleCallbacks f1279g;

    /* renamed from: h */
    private HandlerC3071p f1280h;

    public C3052a(Context context, C3039a aVar, C3046c cVar, C3045b bVar) {
        this.f1277e = (Application) context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("EventsHandler-Thread");
        handlerThread.start();
        this.f1280h = new HandlerC3071p(context, handlerThread.getLooper(), aVar, cVar, bVar);
        m1575a();
    }

    /* renamed from: a */
    private void m1575a() {
        this.f1275c = true;
        this.f1276d.start();
        m1570b();
    }

    /* renamed from: b */
    private void m1570b() {
        this.f1278f = 0;
        this.f1279g = new C3054c(this);
        this.f1277e.registerActivityLifecycleCallbacks(this.f1279g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static /* synthetic */ int m1566e(C3052a aVar) {
        int i = aVar.f1278f;
        aVar.f1278f = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static /* synthetic */ int m1565f(C3052a aVar) {
        int i = aVar.f1278f;
        aVar.f1278f = i - 1;
        return i;
    }

    /* renamed from: a */
    public void m1574a(long j) {
        if (j > 1) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f1280h.m1542a(currentTimeMillis + "," + j + C1047i.f649b);
        }
    }

    /* renamed from: a */
    public void m1572a(String str) {
        this.f1280h.m1541b(str);
    }

    /* renamed from: a */
    public void m1571a(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f1280h.m1542a(str + "," + currentTimeMillis + "," + j + C1047i.f649b);
        }
    }
}
