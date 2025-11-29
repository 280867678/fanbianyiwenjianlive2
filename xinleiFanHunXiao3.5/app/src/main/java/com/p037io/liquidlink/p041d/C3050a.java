package com.p037io.liquidlink.p041d;

import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.alipay.sdk.util.C1047i;
import com.p037io.liquidlink.C3037a;
import com.p037io.liquidlink.C3044c;
import com.p037io.liquidlink.p039b.C3043b;
import com.p037io.liquidlink.p042e.HandlerC3069p;
import com.p054pm.liquidlink.p057c.C3579d;
import com.seven.movie.commonres.utils.CommonUtils;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.io.liquidlink.d.a */
/* loaded from: classes7.dex */
public class C3050a {

    /* renamed from: a */
    private LinkedBlockingQueue f1273a = new LinkedBlockingQueue(1);

    /* renamed from: b */
    private C3579d f1274b = C3579d.m1260a(C3050a.class);

    /* renamed from: c */
    private volatile boolean f1275c = true;

    /* renamed from: d */
    private Thread f1276d = new Thread(new RunnableC3051b(this));

    /* renamed from: e */
    private Application f1277e;

    /* renamed from: f */
    private int f1278f;

    /* renamed from: g */
    private Application.ActivityLifecycleCallbacks f1279g;

    /* renamed from: h */
    private HandlerC3069p f1280h;

    public C3050a(Context context, C3037a aVar, C3044c cVar, C3043b bVar) {
        this.f1277e = (Application) context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("EventsHandler-Thread");
        handlerThread.start();
        this.f1280h = new HandlerC3069p(context, handlerThread.getLooper(), aVar, cVar, bVar);
        m1448a();
    }

    /* renamed from: a */
    private void m1448a() {
        this.f1275c = true;
        this.f1276d.start();
        m1443b();
    }

    /* renamed from: b */
    private void m1443b() {
        this.f1278f = 0;
        this.f1279g = new C3052c(this);
        this.f1277e.registerActivityLifecycleCallbacks(this.f1279g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static /* synthetic */ int m1439e(C3050a aVar) {
        int i = aVar.f1278f;
        aVar.f1278f = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static /* synthetic */ int m1438f(C3050a aVar) {
        int i = aVar.f1278f;
        aVar.f1278f = i - 1;
        return i;
    }

    /* renamed from: a */
    public void m1447a(long j) {
        if (j > 1) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f1280h.m1415a(currentTimeMillis + CommonUtils.COMMA_STR + j + C1047i.f649b);
        }
    }

    /* renamed from: a */
    public void m1445a(String str) {
        this.f1280h.m1414b(str);
    }

    /* renamed from: a */
    public void m1444a(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f1280h.m1415a(str + CommonUtils.COMMA_STR + currentTimeMillis + CommonUtils.COMMA_STR + j + C1047i.f649b);
        }
    }
}
