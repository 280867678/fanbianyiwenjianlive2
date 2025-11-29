package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenerCallQueue;
import com.google.common.util.concurrent.Monitor;
import com.google.common.util.concurrent.Service;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class AbstractService implements Service {

    /* renamed from: a */
    public static final ListenerCallQueue.Event<Service.Listener> f26452a = new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.1
        public String toString() {
            return "starting()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo16736a(Service.Listener listener) {
            listener.mo16745b();
        }
    };

    /* renamed from: b */
    public static final ListenerCallQueue.Event<Service.Listener> f26453b = new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.2
        public String toString() {
            return "running()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo16736a(Service.Listener listener) {
            listener.mo16748a();
        }
    };

    /* renamed from: c */
    public static final ListenerCallQueue.Event<Service.Listener> f26454c = m16882b(Service.State.STARTING);

    /* renamed from: d */
    public static final ListenerCallQueue.Event<Service.Listener> f26455d = m16882b(Service.State.RUNNING);

    /* renamed from: e */
    public static final ListenerCallQueue.Event<Service.Listener> f26456e = m16881c(Service.State.NEW);

    /* renamed from: f */
    public static final ListenerCallQueue.Event<Service.Listener> f26457f = m16881c(Service.State.STARTING);

    /* renamed from: g */
    public static final ListenerCallQueue.Event<Service.Listener> f26458g = m16881c(Service.State.RUNNING);

    /* renamed from: h */
    public static final ListenerCallQueue.Event<Service.Listener> f26459h = m16881c(Service.State.STOPPING);

    /* renamed from: i */
    public final Monitor f26460i = new Monitor();

    /* renamed from: j */
    public final Monitor.Guard f26461j = new IsStartableGuard();

    /* renamed from: k */
    public final Monitor.Guard f26462k = new IsStoppableGuard();

    /* renamed from: l */
    public final Monitor.Guard f26463l = new HasReachedRunningGuard();

    /* renamed from: m */
    public final Monitor.Guard f26464m = new IsStoppedGuard();

    /* renamed from: n */
    public final ListenerCallQueue<Service.Listener> f26465n = new ListenerCallQueue<>();

    /* renamed from: o */
    public volatile StateSnapshot f26466o = new StateSnapshot(Service.State.NEW);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.common.util.concurrent.AbstractService$6 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C38956 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26471a = new int[Service.State.values().length];

        static {
            try {
                f26471a[Service.State.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26471a[Service.State.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26471a[Service.State.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26471a[Service.State.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26471a[Service.State.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26471a[Service.State.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    private final class HasReachedRunningGuard extends Monitor.Guard {
        public HasReachedRunningGuard() {
            super(AbstractService.this.f26460i);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* renamed from: a */
        public boolean mo16735a() {
            return AbstractService.this.mo16759a().compareTo(Service.State.RUNNING) >= 0;
        }
    }

    /* loaded from: classes2.dex */
    private final class IsStartableGuard extends Monitor.Guard {
        public IsStartableGuard() {
            super(AbstractService.this.f26460i);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* renamed from: a */
        public boolean mo16735a() {
            return AbstractService.this.mo16759a() == Service.State.NEW;
        }
    }

    /* loaded from: classes2.dex */
    private final class IsStoppableGuard extends Monitor.Guard {
        public IsStoppableGuard() {
            super(AbstractService.this.f26460i);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* renamed from: a */
        public boolean mo16735a() {
            return AbstractService.this.mo16759a().compareTo(Service.State.RUNNING) <= 0;
        }
    }

    /* loaded from: classes2.dex */
    private final class IsStoppedGuard extends Monitor.Guard {
        public IsStoppedGuard() {
            super(AbstractService.this.f26460i);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* renamed from: a */
        public boolean mo16735a() {
            return AbstractService.this.mo16759a().mo16758c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class StateSnapshot {

        /* renamed from: a */
        public final Service.State f26472a;

        /* renamed from: b */
        public final boolean f26473b;

        /* renamed from: c */
        public final Throwable f26474c;

        public StateSnapshot(Service.State state) {
            this(state, false, null);
        }

        /* renamed from: a */
        public Service.State m16871a() {
            if (!this.f26473b || this.f26472a != Service.State.STARTING) {
                return this.f26472a;
            }
            return Service.State.STOPPING;
        }

        public StateSnapshot(Service.State state, boolean z, Throwable th) {
            boolean z2 = false;
            Preconditions.m19026a(!z || state == Service.State.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", state);
            Preconditions.m19024a(!((th != null) ^ (state == Service.State.FAILED)) ? true : z2, "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", state, th);
            this.f26472a = state;
            this.f26473b = z;
            this.f26474c = th;
        }
    }

    /* renamed from: b */
    public static ListenerCallQueue.Event<Service.Listener> m16882b(final Service.State state) {
        return new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.4
            public String toString() {
                return "stopping({from = " + Service.State.this + "})";
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo16736a(Service.Listener listener) {
                listener.mo16747a(Service.State.this);
            }
        };
    }

    /* renamed from: c */
    public static ListenerCallQueue.Event<Service.Listener> m16881c(final Service.State state) {
        return new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.3
            public String toString() {
                return "terminated({from = " + Service.State.this + "})";
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo16736a(Service.Listener listener) {
                listener.mo16744b(Service.State.this);
            }
        };
    }

    /* renamed from: c */
    public abstract void mo16749c();

    /* renamed from: d */
    public final void m16880d() {
        this.f26465n.m16789a(f26453b);
    }

    /* renamed from: e */
    public final boolean m16879e() {
        return mo16759a() == Service.State.RUNNING;
    }

    /* renamed from: f */
    public final void m16878f() {
        this.f26460i.m16784a();
        try {
            if (this.f26466o.f26472a == Service.State.STARTING) {
                if (this.f26466o.f26473b) {
                    this.f26466o = new StateSnapshot(Service.State.STOPPING);
                    mo16749c();
                } else {
                    this.f26466o = new StateSnapshot(Service.State.RUNNING);
                    m16880d();
                }
                return;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStarted() when the service is " + this.f26466o.f26472a);
            m16884a(illegalStateException);
            throw illegalStateException;
        } finally {
            this.f26460i.m16780c();
            m16883b();
        }
    }

    /* renamed from: g */
    public final void m16877g() {
        this.f26460i.m16784a();
        try {
            Service.State a = mo16759a();
            switch (C38956.f26471a[a.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    throw new IllegalStateException("Cannot notifyStopped() when the service is " + a);
                case 2:
                case 3:
                case 4:
                    this.f26466o = new StateSnapshot(Service.State.TERMINATED);
                    m16886a(a);
                    break;
            }
        } finally {
            this.f26460i.m16780c();
            m16883b();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + mo16759a() + "]";
    }

    /* renamed from: a */
    public final void m16884a(Throwable th) {
        Preconditions.m19035a(th);
        this.f26460i.m16784a();
        try {
            Service.State a = mo16759a();
            int i = C38956.f26471a[a.ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3 || i == 4) {
                    this.f26466o = new StateSnapshot(Service.State.FAILED, false, th);
                    m16885a(a, th);
                } else if (i != 5) {
                }
                return;
            }
            throw new IllegalStateException("Failed while in state:" + a, th);
        } finally {
            this.f26460i.m16780c();
            m16883b();
        }
    }

    /* renamed from: b */
    public final void m16883b() {
        if (!this.f26460i.m16781b()) {
            this.f26465n.m16787b();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    /* renamed from: a */
    public final Service.State mo16759a() {
        return this.f26466o.m16871a();
    }

    /* renamed from: a */
    public final void m16886a(Service.State state) {
        switch (C38956.f26471a[state.ordinal()]) {
            case 1:
                this.f26465n.m16789a(f26456e);
                return;
            case 2:
                this.f26465n.m16789a(f26457f);
                return;
            case 3:
                this.f26465n.m16789a(f26458g);
                return;
            case 4:
                this.f26465n.m16789a(f26459h);
                return;
            case 5:
            case 6:
                throw new AssertionError();
            default:
                return;
        }
    }

    /* renamed from: a */
    public final void m16885a(final Service.State state, final Throwable th) {
        this.f26465n.m16789a(new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.5
            public String toString() {
                return "failed({from = " + state + ", cause = " + th + "})";
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo16736a(Service.Listener listener) {
                listener.mo16746a(state, th);
            }
        });
    }
}
