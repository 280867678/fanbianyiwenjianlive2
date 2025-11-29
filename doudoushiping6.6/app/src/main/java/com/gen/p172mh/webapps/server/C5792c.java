package com.gen.p172mh.webapps.server;

import android.os.Handler;
import android.os.HandlerThread;
import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.V8Object;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* renamed from: com.gen.mh.webapps.server.c */
/* loaded from: classes4.dex */
public class C5792c {

    /* renamed from: a */
    boolean f16837a;

    /* renamed from: b */
    IWebFragmentController f16838b;

    /* renamed from: c */
    C5793d f16839c;

    /* renamed from: d */
    ExecutorService f16840d;

    /* renamed from: e */
    Handler f16841e;

    /* renamed from: f */
    C4580V8 f16842f;

    /* renamed from: b */
    public void m51465b() {
    }

    public C5792c(boolean z, IWebFragmentController iWebFragmentController) {
        this.f16837a = z;
        this.f16838b = iWebFragmentController;
        Logger.m51440i("init runtime", Boolean.valueOf(z));
        m51471a();
    }

    /* renamed from: a */
    public void m51471a() {
        if (this.f16837a) {
            m51465b();
        } else {
            m51463c();
        }
        Logger.m51440i("init runtime", Boolean.valueOf(this.f16837a));
    }

    /* renamed from: c */
    public void m51463c() {
        HandlerThread handlerThread = new HandlerThread("handler");
        handlerThread.start();
        this.f16841e = new Handler(handlerThread.getLooper());
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f16841e.post(new Runnable() { // from class: com.gen.mh.webapps.server.-$$Lambda$c$K5ikwBjJDMeAo--rm9EKt6gzZEE
            @Override // java.lang.Runnable
            public final void run() {
                C5792c.this.m51466a(countDownLatch);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m51466a(CountDownLatch countDownLatch) {
        this.f16842f = C4580V8.createV8Runtime();
        countDownLatch.countDown();
    }

    /* renamed from: a */
    public void m51470a(Runnable runnable) {
        if (this.f16837a) {
            this.f16840d.submit(runnable);
        } else {
            this.f16841e.post(runnable);
        }
    }

    /* renamed from: d */
    public C4580V8 m51462d() {
        return this.f16842f;
    }

    /* renamed from: a */
    public void m51469a(String str) {
        if (this.f16837a) {
            this.f16839c.m51460a(str);
        }
    }

    /* renamed from: a */
    public void m51468a(String str, String str2) {
        if (this.f16837a) {
            this.f16839c.m51459a(str, str2);
        }
    }

    /* renamed from: a */
    public void m51467a(String str, String str2, int i) {
        if (this.f16837a) {
            m51469a(str2);
        }
        try {
            this.f16842f.executeScript(str, str2, i);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public V8Object m51464b(String str, String str2, int i) {
        if (this.f16837a) {
            m51468a(str2, str);
        }
        return this.f16842f.executeObjectScript(str, str2, i);
    }

    /* renamed from: e */
    public void m51461e() {
        if (this.f16837a) {
            this.f16839c = null;
            this.f16840d.shutdown();
        }
    }
}
