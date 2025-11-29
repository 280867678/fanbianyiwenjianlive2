package org.eclipse.jetty.util.p579h;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.p573b.AbstractC20892d;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.h.c */
/* loaded from: classes.dex */
public class C20943c extends Thread {

    /* renamed from: a */
    private static final AbstractC20904e f65256a = C20902d.m3444a(C20943c.class);

    /* renamed from: b */
    private static final C20943c f65257b = new C20943c();

    /* renamed from: c */
    private boolean f65258c;

    /* renamed from: d */
    private final List<AbstractC20896h> f65259d = new CopyOnWriteArrayList();

    private C20943c() {
    }

    /* renamed from: b */
    private synchronized void m3145b() {
        try {
            if (!this.f65258c) {
                Runtime.getRuntime().addShutdownHook(this);
            }
            this.f65258c = true;
        } catch (Exception e) {
            f65256a.mo3390d(e);
            f65256a.mo3400b("shutdown already commenced", new Object[0]);
        }
    }

    /* renamed from: c */
    private synchronized void m3144c() {
        try {
            this.f65258c = false;
            Runtime.getRuntime().removeShutdownHook(this);
        } catch (Exception e) {
            f65256a.mo3390d(e);
            f65256a.mo3394c("shutdown already commenced", new Object[0]);
        }
    }

    /* renamed from: a */
    public static C20943c m3149a() {
        return f65257b;
    }

    /* renamed from: a */
    public static synchronized void m3146a(AbstractC20896h... hVarArr) {
        synchronized (C20943c.class) {
            f65257b.f65259d.addAll(Arrays.asList(hVarArr));
            if (f65257b.f65259d.size() > 0) {
                f65257b.m3145b();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m3148a(int i, AbstractC20896h... hVarArr) {
        synchronized (C20943c.class) {
            f65257b.f65259d.addAll(i, Arrays.asList(hVarArr));
            if (f65257b.f65259d.size() > 0) {
                f65257b.m3145b();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m3147a(AbstractC20896h hVar) {
        synchronized (C20943c.class) {
            f65257b.f65259d.remove(hVar);
            if (f65257b.f65259d.size() == 0) {
                f65257b.m3144c();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        for (AbstractC20896h hVar : f65257b.f65259d) {
            try {
                if (hVar.isStarted()) {
                    hVar.stop();
                    f65256a.mo3394c("Stopped {}", hVar);
                }
                if (hVar instanceof AbstractC20892d) {
                    ((AbstractC20892d) hVar).mo3455q();
                    f65256a.mo3394c("Destroyed {}", hVar);
                }
            } catch (Exception e) {
                f65256a.mo3393c(e);
            }
        }
    }
}
