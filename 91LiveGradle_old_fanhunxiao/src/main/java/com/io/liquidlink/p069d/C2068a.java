package com.io.liquidlink.p069d;

import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import com.io.liquidlink.C2055a;
import com.io.liquidlink.C2062c;
import com.io.liquidlink.p067b.C2061b;
import com.io.liquidlink.p070e.HandlerC2087p;
import com.pm.liquidlink.p089c.C2719d;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.io.liquidlink.d.a */
public class C2068a {

    /* renamed from: a */
    private LinkedBlockingQueue f1444a = new LinkedBlockingQueue(1);

    /* renamed from: c */
    private volatile boolean f1445c;

    /* renamed from: d */
    private Thread f1446d;

    /* renamed from: e */
    private Application f1447e;

    /* renamed from: f */
    private int f1448f;

    /* renamed from: g */
    private Application.ActivityLifecycleCallbacks f1449g;

    /* renamed from: h */
    private HandlerC2087p f1450h;

    public C2068a(Context context, C2055a aVar, C2062c cVar, C2061b bVar) {
        C2719d.m2095a(C2068a.class);
        this.f1445c = true;
        this.f1447e = (Application) context.getApplicationContext();
        this.f1446d = new Thread(new RunnableC2069b(this));
        HandlerThread handlerThread = new HandlerThread("EventsHandler-Thread");
        handlerThread.start();
        this.f1450h = new HandlerC2087p(context, handlerThread.getLooper(), aVar, cVar, bVar);
        m1791a();
    }

    /* renamed from: a */
    private void m1791a() {
        this.f1445c = true;
        this.f1446d.start();
        m1794b();
    }

    /* renamed from: b */
    private void m1794b() {
        this.f1448f = 0;
        this.f1449g = new C2070c(this);
        this.f1447e.registerActivityLifecycleCallbacks(this.f1449g);
    }

    /* renamed from: e */
    static /* synthetic */ int m1797e(C2068a aVar) {
        int i = aVar.f1448f;
        aVar.f1448f = i + 1;
        return i;
    }

    /* renamed from: f */
    static /* synthetic */ int m1798f(C2068a aVar) {
        int i = aVar.f1448f;
        aVar.f1448f = i - 1;
        return i;
    }

    /* renamed from: a */
    public void mo33403a(long j) {
        if (j > 1) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f1450h.mo33436a(currentTimeMillis + "," + j + ";");
        }
    }

    /* renamed from: a */
    public void mo33404a(String str) {
        this.f1450h.mo33437b(str);
    }
}
