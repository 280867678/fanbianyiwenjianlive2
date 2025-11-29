package com.io.liquidlink.d;

import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.alipay.sdk.util.i;
import com.io.liquidlink.b.b;
import com.io.liquidlink.c;
import com.io.liquidlink.e.p;
import com.pm.liquidlink.c.d;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes6.dex */
public class a {
    private LinkedBlockingQueue a = new LinkedBlockingQueue(1);
    private d b = d.a(a.class);
    private volatile boolean c = true;
    private Thread d = new Thread(new b(this));
    private Application e;
    private int f;
    private Application.ActivityLifecycleCallbacks g;
    private p h;

    public a(Context context, com.io.liquidlink.a aVar, c cVar, b bVar) {
        this.e = (Application) context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("EventsHandler-Thread");
        handlerThread.start();
        this.h = new p(context, handlerThread.getLooper(), aVar, cVar, bVar);
        a();
    }

    private void a() {
        this.c = true;
        this.d.start();
        b();
    }

    private void b() {
        this.f = 0;
        this.g = new c(this);
        this.e.registerActivityLifecycleCallbacks(this.g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int e(a aVar) {
        int i = aVar.f;
        aVar.f = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int f(a aVar) {
        int i = aVar.f;
        aVar.f = i - 1;
        return i;
    }

    public void a(long j) {
        if (j > 1) {
            long currentTimeMillis = System.currentTimeMillis();
            this.h.a(currentTimeMillis + "," + j + i.b);
        }
    }

    public void a(String str) {
        this.h.b(str);
    }

    public void a(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            this.h.a(str + "," + currentTimeMillis + "," + j + i.b);
        }
    }
}
