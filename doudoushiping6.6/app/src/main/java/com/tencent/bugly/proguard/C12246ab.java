package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.bugly.proguard.ab */
/* loaded from: classes5.dex */
public final class C12246ab extends Thread {

    /* renamed from: a */
    private boolean f41708a = false;

    /* renamed from: b */
    private List<RunnableC12245aa> f41709b = new ArrayList();

    /* renamed from: c */
    private List<AbstractC12247ac> f41710c = new ArrayList();

    /* renamed from: d */
    private ArrayList<RunnableC12245aa> f41711d = new ArrayList<>();

    /* renamed from: a */
    public final void m30765a() {
        m30764a(new Handler(Looper.getMainLooper()), C6240h.f19327a);
    }

    /* renamed from: b */
    public final void m30762b() {
        for (int i = 0; i < this.f41709b.size(); i++) {
            try {
                if (this.f41709b.get(i).m30768d().equals(Looper.getMainLooper().getThread().getName())) {
                    C12296x.m30571c("remove handler::%s", this.f41709b.get(i));
                    this.f41709b.remove(i);
                }
            } catch (Exception e) {
                C12296x.m30572b(e);
                return;
            }
        }
    }

    /* renamed from: a */
    private void m30764a(Handler handler, long j) {
        if (handler == null) {
            C12296x.m30569e("addThread handler should not be null", new Object[0]);
            return;
        }
        String name = handler.getLooper().getThread().getName();
        for (int i = 0; i < this.f41709b.size(); i++) {
            try {
                if (this.f41709b.get(i).m30768d().equals(handler.getLooper().getThread().getName())) {
                    C12296x.m30569e("addThread fail ,this thread has been added in monitor queue", new Object[0]);
                    return;
                }
            } catch (Exception e) {
                C12296x.m30572b(e);
            }
        }
        this.f41709b.add(new RunnableC12245aa(handler, name, C6240h.f19327a));
    }

    /* renamed from: c */
    public final boolean m30760c() {
        this.f41708a = true;
        if (!isAlive()) {
            return false;
        }
        try {
            interrupt();
        } catch (Exception e) {
            C12296x.m30572b(e);
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m30759d() {
        if (isAlive()) {
            return false;
        }
        try {
            start();
            return true;
        } catch (Exception e) {
            C12296x.m30572b(e);
            return false;
        }
    }

    /* renamed from: e */
    private int m30758e() {
        int i = 0;
        for (int i2 = 0; i2 < this.f41709b.size(); i2++) {
            try {
                i = Math.max(i, this.f41709b.get(i2).m30769c());
            } catch (Exception e) {
                C12296x.m30572b(e);
            }
        }
        return i;
    }

    /* renamed from: a */
    public final void m30763a(AbstractC12247ac acVar) {
        if (this.f41710c.contains(acVar)) {
            C12296x.m30571c("addThreadMonitorListeners fail ,this threadMonitorListener has been added in monitor queue", new Object[0]);
        } else {
            this.f41710c.add(acVar);
        }
    }

    /* renamed from: b */
    public final void m30761b(AbstractC12247ac acVar) {
        this.f41710c.remove(acVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (!this.f41708a) {
            for (int i = 0; i < this.f41709b.size(); i++) {
                try {
                    this.f41709b.get(i).m30772a();
                } catch (Exception e) {
                    C12296x.m30572b(e);
                } catch (OutOfMemoryError e2) {
                    C12296x.m30572b(e2);
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            for (long j = 2000; j > 0 && !isInterrupted(); j = C6676a.f21793f - (SystemClock.uptimeMillis() - uptimeMillis)) {
                sleep(j);
            }
            int e3 = m30758e();
            if (!(e3 == 0 || e3 == 1)) {
                this.f41711d.clear();
                for (int i2 = 0; i2 < this.f41709b.size(); i2++) {
                    RunnableC12245aa aaVar = this.f41709b.get(i2);
                    if (aaVar.m30770b()) {
                        this.f41711d.add(aaVar);
                        aaVar.m30771a(Long.MAX_VALUE);
                    }
                }
                int i3 = 0;
                boolean z = false;
                while (i3 < this.f41711d.size()) {
                    RunnableC12245aa aaVar2 = this.f41711d.get(i3);
                    boolean z2 = z;
                    for (int i4 = 0; i4 < this.f41710c.size(); i4++) {
                        if (this.f41710c.get(i4).mo30757a(aaVar2)) {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        aaVar2.m30766f();
                        C12296x.m30571c("although thread is blocked ,may not be anr error,so restore handler check wait time and restart check main thread", new Object[0]);
                    }
                    i3++;
                    z = z2;
                }
            }
        }
    }
}
