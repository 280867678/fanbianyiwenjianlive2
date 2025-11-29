package tencent.p079bs;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Objects;
import tencent.p269hs.BasicQueueSubscription;
import tencent.p269hs.EmptySubscription;
import tencent.p269hs.SubscriptionHelper;
import tencent.p485or.C4209e;
import tencent.p578rr.Flowable;
import tencent.p795yr.ConditionalSubscriber;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.bs.h */
/* loaded from: classes.dex */
public final class FlowableFromIterable<T> extends Flowable<T> {

    /* renamed from: b */
    public final Iterable<? extends T> f6205b;

    /* compiled from: FlowableFromIterable.java */
    /* renamed from: tencent.bs.h$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1155a<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        public volatile boolean cancelled;

        /* renamed from: it */
        public Iterator<? extends T> f6206it;
        public boolean once;

        public AbstractC1155a(Iterator<? extends T> it) {
            this.f6206it = it;
        }

        /* renamed from: a */
        public abstract void mo9636a();

        /* renamed from: b */
        public abstract void mo9635b(long j);

        @Override // tencent.p828zt.AbstractC7295c
        public final void cancel() {
            this.cancelled = true;
        }

        @Override // tencent.p795yr.SimpleQueue
        public final void clear() {
            this.f6206it = null;
        }

        @Override // tencent.p828zt.AbstractC7295c
        /* renamed from: f */
        public final void mo14f(long j) {
            if (SubscriptionHelper.m8222g(j) && C4209e.m5278a(this, j) == 0) {
                if (j == RecyclerView.FOREVER_NS) {
                    mo9636a();
                } else {
                    mo9635b(j);
                }
            }
        }

        @Override // tencent.p795yr.SimpleQueue
        /* renamed from: g */
        public final T mo487g() {
            Iterator<? extends T> it = this.f6206it;
            if (it == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.f6206it.next();
            Objects.requireNonNull(next, "Iterator.next() returned a null value");
            return next;
        }

        @Override // tencent.p795yr.SimpleQueue
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f6206it;
            return it == null || !it.hasNext();
        }

        @Override // tencent.p795yr.QueueFuseable
        /* renamed from: j */
        public final int mo488j(int i) {
            return i & 1;
        }
    }

    /* compiled from: FlowableFromIterable.java */
    /* renamed from: tencent.bs.h$b */
    /* loaded from: classes.dex */
    public static final class C1156b<T> extends AbstractC1155a<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        public final ConditionalSubscriber<? super T> downstream;

        public C1156b(ConditionalSubscriber<? super T> aVar, Iterator<? extends T> it) {
            super(it);
            this.downstream = aVar;
        }

        @Override // tencent.p079bs.FlowableFromIterable.AbstractC1155a
        /* renamed from: a */
        public void mo9636a() {
            Iterator<? extends T> it = this.f6206it;
            ConditionalSubscriber<? super T> aVar = this.downstream;
            while (!this.cancelled) {
                try {
                    Object obj = (T) it.next();
                    if (!this.cancelled) {
                        if (obj == null) {
                            aVar.mo18a(new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        aVar.mo489e(obj);
                        if (!this.cancelled) {
                            try {
                                if (!it.hasNext()) {
                                    if (!this.cancelled) {
                                        aVar.mo17b();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                C4209e.m5271h(th);
                                aVar.mo18a(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C4209e.m5271h(th2);
                    aVar.mo18a(th2);
                    return;
                }
            }
        }

        @Override // tencent.p079bs.FlowableFromIterable.AbstractC1155a
        /* renamed from: b */
        public void mo9635b(long j) {
            Iterator<? extends T> it = this.f6206it;
            ConditionalSubscriber<? super T> aVar = this.downstream;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            j = addAndGet(-j2);
                        }
                    } else if (!this.cancelled) {
                        try {
                            Object obj = (T) it.next();
                            if (!this.cancelled) {
                                if (obj == null) {
                                    aVar.mo18a(new NullPointerException("Iterator.next() returned a null value"));
                                    return;
                                }
                                boolean e = aVar.mo489e(obj);
                                if (!this.cancelled) {
                                    try {
                                        if (!it.hasNext()) {
                                            if (!this.cancelled) {
                                                aVar.mo17b();
                                                return;
                                            }
                                            return;
                                        } else if (e) {
                                            j2++;
                                        }
                                    } catch (Throwable th) {
                                        C4209e.m5271h(th);
                                        aVar.mo18a(th);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            C4209e.m5271h(th2);
                            aVar.mo18a(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } while (j != 0);
        }
    }

    /* compiled from: FlowableFromIterable.java */
    /* renamed from: tencent.bs.h$c */
    /* loaded from: classes.dex */
    public static final class C1157c<T> extends AbstractC1155a<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        public final AbstractC7294b<? super T> downstream;

        public C1157c(AbstractC7294b<? super T> bVar, Iterator<? extends T> it) {
            super(it);
            this.downstream = bVar;
        }

        @Override // tencent.p079bs.FlowableFromIterable.AbstractC1155a
        /* renamed from: a */
        public void mo9636a() {
            Iterator<? extends T> it = this.f6206it;
            AbstractC7294b<? super T> bVar = this.downstream;
            while (!this.cancelled) {
                try {
                    Object obj = (T) it.next();
                    if (!this.cancelled) {
                        if (obj == null) {
                            bVar.mo18a(new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        bVar.mo15d(obj);
                        if (!this.cancelled) {
                            try {
                                if (!it.hasNext()) {
                                    if (!this.cancelled) {
                                        bVar.mo17b();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                C4209e.m5271h(th);
                                bVar.mo18a(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C4209e.m5271h(th2);
                    bVar.mo18a(th2);
                    return;
                }
            }
        }

        @Override // tencent.p079bs.FlowableFromIterable.AbstractC1155a
        /* renamed from: b */
        public void mo9635b(long j) {
            Iterator<? extends T> it = this.f6206it;
            AbstractC7294b<? super T> bVar = this.downstream;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            j = addAndGet(-j2);
                        }
                    } else if (!this.cancelled) {
                        try {
                            Object obj = (T) it.next();
                            if (!this.cancelled) {
                                if (obj == null) {
                                    bVar.mo18a(new NullPointerException("Iterator.next() returned a null value"));
                                    return;
                                }
                                bVar.mo15d(obj);
                                if (!this.cancelled) {
                                    try {
                                        if (it.hasNext()) {
                                            j2++;
                                        } else if (!this.cancelled) {
                                            bVar.mo17b();
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        C4209e.m5271h(th);
                                        bVar.mo18a(th);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            C4209e.m5271h(th2);
                            bVar.mo18a(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } while (j != 0);
        }
    }

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.f6205b = iterable;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        EmptySubscription dVar = EmptySubscription.INSTANCE;
        try {
            Iterator<? extends T> it = this.f6205b.iterator();
            try {
                if (!it.hasNext()) {
                    bVar.mo16c(dVar);
                    bVar.mo17b();
                } else if (bVar instanceof ConditionalSubscriber) {
                    bVar.mo16c(new C1156b((ConditionalSubscriber) bVar, it));
                } else {
                    bVar.mo16c(new C1157c(bVar, it));
                }
            } catch (Throwable th) {
                C4209e.m5271h(th);
                bVar.mo16c(dVar);
                bVar.mo18a(th);
            }
        } catch (Throwable th2) {
            C4209e.m5271h(th2);
            bVar.mo16c(dVar);
            bVar.mo18a(th2);
        }
    }
}
