package com.gg.ssp.net.x.a.a;

import android.os.Looper;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.d;
import com.gg.ssp.net.x.a.j;
import com.gg.ssp.net.x.b;

/* compiled from: TaskControllerImpl */
public final class i implements j {
    private static volatile j a;

    private i() {
    }

    public static void a() {
        if (a == null) {
            synchronized (j.class) {
                if (a == null) {
                    a = new i();
                }
            }
        }
        b.a(a);
    }

    @Override // com.gg.ssp.net.x.a.j
    public <T> a<T> a(a<T> aVar) {
        j jVar;
        if (aVar instanceof j) {
            jVar = (j) aVar;
        } else {
            jVar = new j(aVar);
        }
        try {
            jVar.doBackground();
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
        return jVar;
    }

    @Override // com.gg.ssp.net.x.a.j
    public <T> T b(a<T> aVar) {
        T t = null;
        try {
            aVar.onWaiting();
            aVar.onStarted();
            t = aVar.doBackground();
            aVar.onSuccess(t);
        } catch (d e) {
            aVar.onCancelled(e);
        } catch (Throwable th) {
            aVar.onFinished();
            throw th;
        }
        aVar.onFinished();
        return t;
    }

    @Override // com.gg.ssp.net.x.a.j
    public void a(Runnable runnable) {
        if (runnable != null) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                j.a.post(runnable);
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.j
    public void a(Runnable runnable, long j) {
        if (runnable != null) {
            j.a.postDelayed(runnable, j);
        }
    }

    @Override // com.gg.ssp.net.x.a.j
    public void b(Runnable runnable) {
        if (!j.b.a()) {
            j.b.execute(runnable);
        } else {
            new Thread(runnable).start();
        }
    }
}
