package org.eclipse.jetty.util.p573b;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC20884a implements AbstractC20896h {
    public static final String FAILED = "FAILED";
    private static final AbstractC20904e LOG = C20902d.m3444a(AbstractC20884a.class);
    public static final String RUNNING = "RUNNING";
    public static final String STARTED = "STARTED";
    public static final String STARTING = "STARTING";
    public static final String STOPPED = "STOPPED";
    public static final String STOPPING = "STOPPING";
    private final Object _lock = new Object();
    private final int __FAILED = -1;
    private final int __STOPPED = 0;
    private final int __STARTING = 1;
    private final int __STARTED = 2;
    private final int __STOPPING = 3;
    private volatile int _state = 0;
    protected final CopyOnWriteArrayList<AbstractC20896h.AbstractC20897a> _listeners = new CopyOnWriteArrayList<>();

    /* renamed from: org.eclipse.jetty.util.b.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC20885a implements AbstractC20896h.AbstractC20897a {
        @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
        /* renamed from: a */
        public void mo3453a(AbstractC20896h hVar) {
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
        /* renamed from: a */
        public void mo3452a(AbstractC20896h hVar, Throwable th) {
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
        /* renamed from: b */
        public void mo3451b(AbstractC20896h hVar) {
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
        /* renamed from: c */
        public void mo3450c(AbstractC20896h hVar) {
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
        /* renamed from: d */
        public void mo3449d(AbstractC20896h hVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void doStart() throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void doStop() throws Exception {
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public final void start() throws Exception {
        synchronized (this._lock) {
            try {
                try {
                    if (!(this._state == 2 || this._state == 1)) {
                        setStarting();
                        doStart();
                        setStarted();
                    }
                } catch (Error e) {
                    setFailed(e);
                    throw e;
                } catch (Exception e2) {
                    setFailed(e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public final void stop() throws Exception {
        synchronized (this._lock) {
            try {
                try {
                    if (!(this._state == 3 || this._state == 0)) {
                        setStopping();
                        doStop();
                        setStopped();
                    }
                } catch (Error e) {
                    setFailed(e);
                    throw e;
                } catch (Exception e2) {
                    setFailed(e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public boolean isRunning() {
        int i = this._state;
        return i == 2 || i == 1;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public boolean isStarted() {
        return this._state == 2;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public boolean isStarting() {
        return this._state == 1;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public boolean isStopping() {
        return this._state == 3;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public boolean isStopped() {
        return this._state == 0;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public boolean isFailed() {
        return this._state == -1;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public void addLifeCycleListener(AbstractC20896h.AbstractC20897a aVar) {
        this._listeners.add(aVar);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h
    public void removeLifeCycleListener(AbstractC20896h.AbstractC20897a aVar) {
        this._listeners.remove(aVar);
    }

    public String getState() {
        int i = this._state;
        if (i == -1) {
            return FAILED;
        }
        if (i == 0) {
            return STOPPED;
        }
        if (i == 1) {
            return STARTING;
        }
        if (i == 2) {
            return STARTED;
        }
        if (i != 3) {
            return null;
        }
        return STOPPING;
    }

    public static String getState(AbstractC20896h hVar) {
        return hVar.isStarting() ? STARTING : hVar.isStarted() ? STARTED : hVar.isStopping() ? STOPPING : hVar.isStopped() ? STOPPED : FAILED;
    }

    private void setStarted() {
        this._state = 2;
        LOG.mo3394c("STARTED {}", this);
        Iterator<AbstractC20896h.AbstractC20897a> it2 = this._listeners.iterator();
        while (it2.hasNext()) {
            it2.next().mo3453a(this);
        }
    }

    private void setStarting() {
        LOG.mo3394c("starting {}", this);
        this._state = 1;
        Iterator<AbstractC20896h.AbstractC20897a> it2 = this._listeners.iterator();
        while (it2.hasNext()) {
            it2.next().mo3451b(this);
        }
    }

    private void setStopping() {
        LOG.mo3394c("stopping {}", this);
        this._state = 3;
        Iterator<AbstractC20896h.AbstractC20897a> it2 = this._listeners.iterator();
        while (it2.hasNext()) {
            it2.next().mo3449d(this);
        }
    }

    private void setStopped() {
        this._state = 0;
        LOG.mo3394c("{} {}", STOPPED, this);
        Iterator<AbstractC20896h.AbstractC20897a> it2 = this._listeners.iterator();
        while (it2.hasNext()) {
            it2.next().mo3450c(this);
        }
    }

    private void setFailed(Throwable th) {
        this._state = -1;
        AbstractC20904e eVar = LOG;
        eVar.mo3415a("FAILED " + this + ": " + th, th);
        Iterator<AbstractC20896h.AbstractC20897a> it2 = this._listeners.iterator();
        while (it2.hasNext()) {
            it2.next().mo3452a(this, th);
        }
    }
}
