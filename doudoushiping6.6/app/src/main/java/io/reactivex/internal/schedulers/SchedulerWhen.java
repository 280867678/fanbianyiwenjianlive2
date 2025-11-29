package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.processors.AbstractC18569a;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes3.dex */
public class SchedulerWhen extends AbstractC17743ah implements AbstractC17789b {

    /* renamed from: b */
    static final AbstractC17789b f58808b = new C18478d();

    /* renamed from: c */
    static final AbstractC17789b f58809c = C17790c.m17122b();

    /* renamed from: d */
    private final AbstractC17743ah f58810d;

    /* renamed from: e */
    private final AbstractC18569a<AbstractC18536j<AbstractC17725a>> f58811e = UnicastProcessor.m15828T().m15818ac();

    /* renamed from: f */
    private AbstractC17789b f58812f;

    public SchedulerWhen(AbstractC17774h<AbstractC18536j<AbstractC18536j<AbstractC17725a>>, AbstractC17725a> hVar, AbstractC17743ah ahVar) {
        this.f58810d = ahVar;
        try {
            this.f58812f = hVar.apply(this.f58811e).m17325k();
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        this.f58812f.dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f58812f.isDisposed();
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        AbstractC17743ah.AbstractC17746c b = this.f58810d.mo16608b();
        AbstractC18569a<T> ac = UnicastProcessor.m15828T().m15818ac();
        AbstractC18536j<AbstractC17725a> u = ac.m16034u(new C18474a(b));
        C18477c cVar = new C18477c(ac, b);
        this.f58811e.onNext(u);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class ScheduledAction extends AtomicReference<AbstractC17789b> implements AbstractC17789b {
        protected abstract AbstractC17789b callActual(AbstractC17743ah.AbstractC17746c cVar, AbstractC17785d dVar);

        ScheduledAction() {
            super(SchedulerWhen.f58808b);
        }

        void call(AbstractC17743ah.AbstractC17746c cVar, AbstractC17785d dVar) {
            AbstractC17789b bVar = get();
            if (bVar != SchedulerWhen.f58809c && bVar == SchedulerWhen.f58808b) {
                AbstractC17789b callActual = callActual(cVar, dVar);
                if (!compareAndSet(SchedulerWhen.f58808b, callActual)) {
                    callActual.dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get().isDisposed();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b bVar;
            AbstractC17789b bVar2 = SchedulerWhen.f58809c;
            do {
                bVar = get();
                if (bVar == SchedulerWhen.f58809c) {
                    return;
                }
            } while (!compareAndSet(bVar, bVar2));
            if (bVar != SchedulerWhen.f58808b) {
                bVar.dispose();
            }
        }
    }

    /* loaded from: classes.dex */
    static class ImmediateAction extends ScheduledAction {
        private final Runnable action;

        ImmediateAction(Runnable runnable) {
            this.action = runnable;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        protected AbstractC17789b callActual(AbstractC17743ah.AbstractC17746c cVar, AbstractC17785d dVar) {
            return cVar.mo16605a(new RunnableC18476b(this.action, dVar));
        }
    }

    /* loaded from: classes.dex */
    static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j;
            this.unit = timeUnit;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        protected AbstractC17789b callActual(AbstractC17743ah.AbstractC17746c cVar, AbstractC17785d dVar) {
            return cVar.mo16603a(new RunnableC18476b(this.action, dVar), this.delayTime, this.unit);
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$b */
    /* loaded from: classes.dex */
    static class RunnableC18476b implements Runnable {

        /* renamed from: a */
        final AbstractC17785d f58816a;

        /* renamed from: b */
        final Runnable f58817b;

        RunnableC18476b(Runnable runnable, AbstractC17785d dVar) {
            this.f58817b = runnable;
            this.f58816a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f58817b.run();
            } finally {
                this.f58816a.onComplete();
            }
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$a */
    /* loaded from: classes.dex */
    static final class C18474a implements AbstractC17774h<ScheduledAction, AbstractC17725a> {

        /* renamed from: a */
        final AbstractC17743ah.AbstractC17746c f58813a;

        C18474a(AbstractC17743ah.AbstractC17746c cVar) {
            this.f58813a = cVar;
        }

        /* renamed from: a */
        public AbstractC17725a apply(ScheduledAction scheduledAction) {
            return new C18475a(scheduledAction);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$a$a */
        /* loaded from: classes.dex */
        public final class C18475a extends AbstractC17725a {

            /* renamed from: a */
            final ScheduledAction f58814a;

            C18475a(ScheduledAction scheduledAction) {
                this.f58814a = scheduledAction;
            }

            @Override // io.reactivex.AbstractC17725a
            /* renamed from: b */
            protected void mo15648b(AbstractC17785d dVar) {
                dVar.onSubscribe(this.f58814a);
                this.f58814a.call(C18474a.this.f58813a, dVar);
            }
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$c */
    /* loaded from: classes.dex */
    static final class C18477c extends AbstractC17743ah.AbstractC17746c {

        /* renamed from: a */
        private final AtomicBoolean f58818a = new AtomicBoolean();

        /* renamed from: b */
        private final AbstractC18569a<ScheduledAction> f58819b;

        /* renamed from: c */
        private final AbstractC17743ah.AbstractC17746c f58820c;

        C18477c(AbstractC18569a<ScheduledAction> aVar, AbstractC17743ah.AbstractC17746c cVar) {
            this.f58819b = aVar;
            this.f58820c = cVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.f58818a.compareAndSet(false, true)) {
                this.f58819b.onComplete();
                this.f58820c.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58818a.get();
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j, timeUnit);
            this.f58819b.onNext(delayedAction);
            return delayedAction;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.f58819b.onNext(immediateAction);
            return immediateAction;
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$d */
    /* loaded from: classes.dex */
    static final class C18478d implements AbstractC17789b {
        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return false;
        }

        C18478d() {
        }
    }
}
