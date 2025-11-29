package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.ab */
/* loaded from: classes.dex */
public final class C3924ab extends Thread {

    /* renamed from: a */
    private boolean f18374a = false;

    /* renamed from: b */
    private boolean f18375b = false;

    /* renamed from: c */
    private List<RunnableC3923aa> f18376c = new ArrayList();

    /* renamed from: d */
    private List<AbstractC3925ac> f18377d = new ArrayList();

    /* renamed from: e */
    private ArrayList<RunnableC3923aa> f18378e = new ArrayList<>();

    /* renamed from: a */
    public final void m6039a() {
        m6038a(new Handler(Looper.getMainLooper()), 5000L);
    }

    /* renamed from: b */
    public final void m6035b() {
        for (int i = 0; i < this.f18376c.size(); i++) {
            try {
                if (this.f18376c.get(i).m6041d().equals(Looper.getMainLooper().getThread().getName())) {
                    C3971x.m5866c("remove handler::%s", this.f18376c.get(i));
                    this.f18376c.remove(i);
                }
            } catch (Exception e) {
                C3971x.m5867b(e);
                return;
            }
        }
    }

    /* renamed from: a */
    private void m6038a(Handler handler, long j) {
        if (handler == null) {
            C3971x.m5864e("addThread handler should not be null", new Object[0]);
            return;
        }
        String name = handler.getLooper().getThread().getName();
        for (int i = 0; i < this.f18376c.size(); i++) {
            try {
                if (this.f18376c.get(i).m6041d().equals(handler.getLooper().getThread().getName())) {
                    C3971x.m5864e("addThread fail ,this thread has been added in monitor queue", new Object[0]);
                    return;
                }
            } catch (Exception e) {
                C3971x.m5867b(e);
            }
        }
        this.f18376c.add(new RunnableC3923aa(handler, name, 5000L));
    }

    /* renamed from: c */
    public final boolean m6033c() {
        this.f18374a = true;
        if (!isAlive()) {
            return false;
        }
        try {
            interrupt();
        } catch (Exception e) {
            C3971x.m5867b(e);
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m6032d() {
        if (isAlive()) {
            return false;
        }
        try {
            start();
            return true;
        } catch (Exception e) {
            C3971x.m5867b(e);
            return false;
        }
    }

    /* renamed from: e */
    private int m6031e() {
        int i = 0;
        for (int i2 = 0; i2 < this.f18376c.size(); i2++) {
            try {
                i = Math.max(i, this.f18376c.get(i2).m6042c());
            } catch (Exception e) {
                C3971x.m5867b(e);
            }
        }
        return i;
    }

    /* renamed from: a */
    public final void m6037a(AbstractC3925ac acVar) {
        if (this.f18377d.contains(acVar)) {
            C3971x.m5866c("addThreadMonitorListeners fail ,this threadMonitorListener has been added in monitor queue", new Object[0]);
        } else {
            this.f18377d.add(acVar);
        }
    }

    /* renamed from: b */
    public final void m6034b(AbstractC3925ac acVar) {
        this.f18377d.remove(acVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (!this.f18374a) {
            for (int i = 0; i < this.f18376c.size(); i++) {
                try {
                    this.f18376c.get(i).m6045a();
                } catch (Exception e) {
                    C3971x.m5867b(e);
                } catch (OutOfMemoryError e2) {
                    C3971x.m5867b(e2);
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            for (long j = 2000; j > 0 && !isInterrupted(); j = 2000 - (SystemClock.uptimeMillis() - uptimeMillis)) {
                sleep(j);
            }
            int e3 = m6031e();
            if (!(e3 == 0 || e3 == 1)) {
                this.f18378e.clear();
                for (int i2 = 0; i2 < this.f18376c.size(); i2++) {
                    RunnableC3923aa aaVar = this.f18376c.get(i2);
                    if (aaVar.m6043b()) {
                        this.f18378e.add(aaVar);
                        aaVar.m6044a(Long.MAX_VALUE);
                    }
                }
                NativeCrashHandler instance = NativeCrashHandler.getInstance();
                if (instance == null || !instance.isEnableCatchAnrTrace()) {
                    C3971x.m5866c("do not enable jni mannual dump anr trace", new Object[0]);
                } else {
                    instance.dumpAnrNativeStack();
                    C3971x.m5866c("jni mannual dump anr trace", new Object[0]);
                }
                int i3 = 0;
                while (true) {
                    if (this.f18375b) {
                        break;
                    }
                    C3971x.m5866c("do not enable anr continue check", new Object[0]);
                    sleep(2000L);
                    i3++;
                    if (i3 == 15) {
                        this.f18378e.clear();
                        break;
                    }
                }
                for (int i4 = 0; i4 < this.f18378e.size(); i4++) {
                    RunnableC3923aa aaVar2 = this.f18378e.get(i4);
                    for (int i5 = 0; i5 < this.f18377d.size(); i5++) {
                        C3971x.m5864e("main thread blocked,now begin to upload anr stack", new Object[0]);
                        this.f18377d.get(i5).mo6030a(aaVar2);
                        this.f18375b = false;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m6036a(boolean z) {
        this.f18375b = true;
    }
}
