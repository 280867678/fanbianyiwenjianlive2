package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.base.Stopwatch;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multiset;
import com.google.common.collect.SetMultimap;
import com.google.common.util.concurrent.ListenerCallQueue;
import com.google.common.util.concurrent.Monitor;
import com.google.common.util.concurrent.Service;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class ServiceManager {

    /* renamed from: a */
    public static final Logger f26649a = Logger.getLogger(ServiceManager.class.getName());

    /* renamed from: b */
    public static final ListenerCallQueue.Event<Listener> f26650b = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.1
        public String toString() {
            return "healthy()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo16736a(Listener listener) {
            listener.m16752a();
        }
    };

    /* renamed from: c */
    public static final ListenerCallQueue.Event<Listener> f26651c = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.2
        public String toString() {
            return "stopped()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo16736a(Listener listener) {
            listener.m16750b();
        }
    };

    /* renamed from: d */
    public final ImmutableList<Service> f26652d;

    /* loaded from: classes2.dex */
    private static final class EmptyServiceManagerWarning extends Throwable {
    }

    @Beta
    /* loaded from: classes2.dex */
    public static abstract class Listener {
        /* renamed from: a */
        public void m16752a() {
        }

        /* renamed from: a */
        public void m16751a(Service service) {
        }

        /* renamed from: b */
        public void m16750b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class NoOpService extends AbstractService {
        @Override // com.google.common.util.concurrent.AbstractService
        /* renamed from: c */
        public void mo16749c() {
            m16877g();
        }
    }

    public String toString() {
        return MoreObjects.m19063a((Class<?>) ServiceManager.class).m19055a("services", Collections2.m18675a((Collection) this.f26652d, Predicates.m19011a((Predicate) Predicates.m19008a((Class<?>) NoOpService.class)))).toString();
    }

    /* loaded from: classes2.dex */
    private static final class ServiceListener extends Service.Listener {

        /* renamed from: a */
        public final Service f26653a;

        /* renamed from: b */
        public final WeakReference<ServiceManagerState> f26654b;

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: a */
        public void mo16748a() {
            ServiceManagerState serviceManagerState = this.f26654b.get();
            if (serviceManagerState != null) {
                serviceManagerState.m16741a(this.f26653a, Service.State.STARTING, Service.State.RUNNING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: b */
        public void mo16745b() {
            ServiceManagerState serviceManagerState = this.f26654b.get();
            if (serviceManagerState != null) {
                serviceManagerState.m16741a(this.f26653a, Service.State.NEW, Service.State.STARTING);
                if (!(this.f26653a instanceof NoOpService)) {
                    ServiceManager.f26649a.log(Level.FINE, "Starting {0}.", this.f26653a);
                }
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: a */
        public void mo16747a(Service.State state) {
            ServiceManagerState serviceManagerState = this.f26654b.get();
            if (serviceManagerState != null) {
                serviceManagerState.m16741a(this.f26653a, state, Service.State.STOPPING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: a */
        public void mo16746a(Service.State state, Throwable th) {
            ServiceManagerState serviceManagerState = this.f26654b.get();
            if (serviceManagerState != null) {
                if (!(this.f26653a instanceof NoOpService)) {
                    Logger logger = ServiceManager.f26649a;
                    Level level = Level.SEVERE;
                    logger.log(level, "Service " + this.f26653a + " has failed in the " + state + " state.", th);
                }
                serviceManagerState.m16741a(this.f26653a, state, Service.State.FAILED);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: b */
        public void mo16744b(Service.State state) {
            ServiceManagerState serviceManagerState = this.f26654b.get();
            if (serviceManagerState != null) {
                if (!(this.f26653a instanceof NoOpService)) {
                    ServiceManager.f26649a.log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.f26653a, state});
                }
                serviceManagerState.m16741a(this.f26653a, state, Service.State.TERMINATED);
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class ServiceManagerState {

        /* renamed from: a */
        public final Monitor f26655a;

        /* renamed from: b */
        public final SetMultimap<Service.State, Service> f26656b;

        /* renamed from: c */
        public final Multiset<Service.State> f26657c;

        /* renamed from: d */
        public final Map<Service, Stopwatch> f26658d;

        /* renamed from: e */
        public boolean f26659e;

        /* renamed from: f */
        public boolean f26660f;

        /* renamed from: g */
        public final int f26661g;

        /* renamed from: h */
        public final ListenerCallQueue<Listener> f26662h;

        /* renamed from: com.google.common.util.concurrent.ServiceManager$ServiceManagerState$1 */
        /* loaded from: classes2.dex */
        public class C39381 implements Function<Map.Entry<Service, Long>, Long> {
            /* renamed from: a */
            public Long apply(Map.Entry<Service, Long> entry) {
                return entry.getValue();
            }
        }

        /* loaded from: classes2.dex */
        final class AwaitHealthGuard extends Monitor.Guard {
            public final /* synthetic */ ServiceManagerState this$0;

            @Override // com.google.common.util.concurrent.Monitor.Guard
            /* renamed from: a */
            public boolean mo16735a() {
                int a = this.this$0.f26657c.mo17621a(Service.State.RUNNING);
                ServiceManagerState serviceManagerState = this.this$0;
                return a == serviceManagerState.f26661g || serviceManagerState.f26657c.contains(Service.State.STOPPING) || this.this$0.f26657c.contains(Service.State.TERMINATED) || this.this$0.f26657c.contains(Service.State.FAILED);
            }
        }

        /* loaded from: classes2.dex */
        final class StoppedGuard extends Monitor.Guard {
            public final /* synthetic */ ServiceManagerState this$0;

            @Override // com.google.common.util.concurrent.Monitor.Guard
            /* renamed from: a */
            public boolean mo16735a() {
                return this.this$0.f26657c.mo17621a(Service.State.TERMINATED) + this.this$0.f26657c.mo17621a(Service.State.FAILED) == this.this$0.f26661g;
            }
        }

        /* renamed from: a */
        public void m16741a(Service service, Service.State state, Service.State state2) {
            Preconditions.m19035a(service);
            Preconditions.m19032a(state != state2);
            this.f26655a.m16784a();
            try {
                this.f26660f = true;
                if (this.f26659e) {
                    Preconditions.m19015b(this.f26656b.remove(state, service), "Service %s not at the expected location in the state map %s", service, state);
                    Preconditions.m19015b(this.f26656b.put(state2, service), "Service %s in the state map unexpectedly at %s", service, state2);
                    Stopwatch stopwatch = this.f26658d.get(service);
                    if (stopwatch == null) {
                        stopwatch = Stopwatch.m18969a();
                        this.f26658d.put(service, stopwatch);
                    }
                    if (state2.compareTo(Service.State.RUNNING) >= 0 && stopwatch.m18963d()) {
                        stopwatch.m18961f();
                        if (!(service instanceof NoOpService)) {
                            ServiceManager.f26649a.log(Level.FINE, "Started {0} in {1}.", new Object[]{service, stopwatch});
                        }
                    }
                    if (state2 == Service.State.FAILED) {
                        m16742a(service);
                    }
                    if (this.f26657c.mo17621a(Service.State.RUNNING) == this.f26661g) {
                        m16740b();
                    } else if (this.f26657c.mo17621a(Service.State.TERMINATED) + this.f26657c.mo17621a(Service.State.FAILED) == this.f26661g) {
                        m16739c();
                    }
                }
            } finally {
                this.f26655a.m16780c();
                m16743a();
            }
        }

        /* renamed from: b */
        public void m16740b() {
            this.f26662h.m16789a(ServiceManager.f26650b);
        }

        /* renamed from: c */
        public void m16739c() {
            this.f26662h.m16789a(ServiceManager.f26651c);
        }

        /* renamed from: a */
        public void m16742a(final Service service) {
            this.f26662h.m16789a(new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.2
                public String toString() {
                    return "failed({service=" + service + "})";
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo16736a(Listener listener) {
                    listener.m16751a(service);
                }
            });
        }

        /* renamed from: a */
        public void m16743a() {
            Preconditions.m19018b(!this.f26655a.m16781b(), "It is incorrect to execute listeners with the monitor held.");
            this.f26662h.m16787b();
        }
    }
}
