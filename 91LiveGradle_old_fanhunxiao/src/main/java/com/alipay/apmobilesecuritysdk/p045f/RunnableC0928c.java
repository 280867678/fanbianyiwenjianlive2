package com.alipay.apmobilesecuritysdk.p045f;

import android.os.Process;

/* renamed from: com.alipay.apmobilesecuritysdk.f.c */
final class RunnableC0928c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C0927b f885a;

    RunnableC0928c(C0927b bVar) {
        this.f885a = bVar;
    }

    public final void run() {
        try {
            Process.setThreadPriority(0);
            while (!C0927b.m1036a(this.f885a).isEmpty()) {
                Runnable runnable = (Runnable) C0927b.m1036a(this.f885a).get(0);
                C0927b.m1036a(this.f885a).remove(0);
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C0927b.m1037b(this.f885a);
            throw th;
        }
        C0927b.m1037b(this.f885a);
    }
}
