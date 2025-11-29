package tencent.p079bs;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p175es.SpscArrayQueue;
import tencent.p175es.SpscLinkedArrayQueue;
import tencent.p269hs.SubscriptionHelper;
import tencent.p300is.AtomicThrowable;
import tencent.p300is.ExceptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.FlowableSubscriber;
import tencent.p702vr.AbstractC5961d;
import tencent.p795yr.SimplePlainQueue;
import tencent.p795yr.SimpleQueue;
import tencent.p828zt.AbstractC7293a;
import tencent.p828zt.AbstractC7294b;
import tencent.p828zt.AbstractC7295c;

/* compiled from: FlowableFlatMap.java */
/* renamed from: tencent.bs.f */
/* loaded from: classes.dex */
public final class C1154f<T, U> extends AtomicInteger implements FlowableSubscriber<T>, AbstractC7295c {

    /* renamed from: a */
    public static final FlowableFlatMap<?, ?>[] f6201a = new FlowableFlatMap[0];

    /* renamed from: b */
    public static final FlowableFlatMap<?, ?>[] f6202b = new FlowableFlatMap[0];
    private static final long serialVersionUID = -2117620485640801370L;
    public final int bufferSize;
    public volatile boolean cancelled;
    public final boolean delayErrors;
    public volatile boolean done;
    public final AbstractC7294b<? super U> downstream;
    public long lastId;
    public int lastIndex;
    public final AbstractC5961d<? super T, ? extends AbstractC7293a<? extends U>> mapper;
    public final int maxConcurrency;
    public volatile SimplePlainQueue<U> queue;
    public int scalarEmitted;
    public final int scalarLimit;
    public final AtomicReference<FlowableFlatMap<?, ?>[]> subscribers;
    public long uniqueId;
    public AbstractC7295c upstream;
    public final AtomicThrowable errs = new AtomicThrowable();
    public final AtomicLong requested = new AtomicLong();

    public C1154f(AbstractC7294b<? super U> bVar, AbstractC5961d<? super T, ? extends AbstractC7293a<? extends U>> dVar, boolean z, int i, int i2) {
        AtomicReference<FlowableFlatMap<?, ?>[]> atomicReference = new AtomicReference<>();
        this.subscribers = atomicReference;
        this.downstream = bVar;
        this.mapper = dVar;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
        this.scalarLimit = Math.max(1, i >> 1);
        atomicReference.lazySet(f6201a);
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: a */
    public void mo18a(Throwable th) {
        if (this.done) {
            RxJavaPlugins.m7678m(th);
        } else if (this.errs.m8071a(th)) {
            this.done = true;
            m9640h();
        } else {
            RxJavaPlugins.m7678m(th);
        }
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: b */
    public void mo17b() {
        if (!this.done) {
            this.done = true;
            m9640h();
        }
    }

    @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
    /* renamed from: c */
    public void mo16c(AbstractC7295c cVar) {
        if (SubscriptionHelper.m8221h(this.upstream, cVar)) {
            this.upstream = cVar;
            this.downstream.mo16c(this);
            if (!this.cancelled) {
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    cVar.mo14f(RecyclerView.FOREVER_NS);
                } else {
                    cVar.mo14f(i);
                }
            }
        }
    }

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
        SimplePlainQueue<U> fVar;
        FlowableFlatMap<?, ?>[] andSet;
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            FlowableFlatMap<?, ?>[] eVarArr = this.subscribers.get();
            FlowableFlatMap<?, ?>[] eVarArr2 = f6202b;
            if (!(eVarArr == eVarArr2 || (andSet = this.subscribers.getAndSet(eVarArr2)) == eVarArr2)) {
                for (FlowableFlatMap<?, ?> eVar : andSet) {
                    eVar.mo21f();
                }
                Throwable b = this.errs.m8070b();
                if (!(b == null || b == ExceptionHelper.f10994a)) {
                    RxJavaPlugins.m7678m(b);
                }
            }
            if (getAndIncrement() == 0 && (fVar = this.queue) != null) {
                fVar.clear();
            }
        }
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: d */
    public void mo15d(T t) {
        if (!this.done) {
            try {
                AbstractC7293a<? extends U> apply = this.mapper.apply(t);
                Objects.requireNonNull(apply, "The mapper returned a null Publisher");
                AbstractC7293a<? extends U> aVar = apply;
                boolean z = false;
                if (aVar instanceof Callable) {
                    try {
                        U u = (U) ((Callable) aVar).call();
                        if (u != null) {
                            if (get() == 0 && compareAndSet(0, 1)) {
                                long j = this.requested.get();
                                SimpleQueue<U> gVar = this.queue;
                                if (j == 0 || (gVar != null && !gVar.isEmpty())) {
                                    if (gVar == null) {
                                        gVar = m9638j();
                                    }
                                    if (!gVar.mo32h(u)) {
                                        mo18a(new IllegalStateException("Scalar queue full?!"));
                                        return;
                                    }
                                } else {
                                    this.downstream.mo15d(u);
                                    if (j != RecyclerView.FOREVER_NS) {
                                        this.requested.decrementAndGet();
                                    }
                                    if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                                        int i = this.scalarEmitted + 1;
                                        this.scalarEmitted = i;
                                        int i2 = this.scalarLimit;
                                        if (i == i2) {
                                            this.scalarEmitted = 0;
                                            this.upstream.mo14f(i2);
                                        }
                                    }
                                }
                                if (decrementAndGet() == 0) {
                                    return;
                                }
                            } else if (!m9638j().mo32h(u)) {
                                mo18a(new IllegalStateException("Scalar queue full?!"));
                                return;
                            } else if (getAndIncrement() != 0) {
                                return;
                            }
                            m9639i();
                        } else if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                            int i3 = this.scalarEmitted + 1;
                            this.scalarEmitted = i3;
                            int i4 = this.scalarLimit;
                            if (i3 == i4) {
                                this.scalarEmitted = 0;
                                this.upstream.mo14f(i4);
                            }
                        }
                    } catch (Throwable th) {
                        C4209e.m5271h(th);
                        this.errs.m8071a(th);
                        m9640h();
                    }
                } else {
                    long j2 = this.uniqueId;
                    this.uniqueId = 1 + j2;
                    FlowableFlatMap<?, ?> eVar = new FlowableFlatMap<>(this, j2);
                    while (true) {
                        FlowableFlatMap<?, ?>[] eVarArr = this.subscribers.get();
                        if (eVarArr != f6202b) {
                            int length = eVarArr.length;
                            FlowableFlatMap<?, ?>[] eVarArr2 = new FlowableFlatMap[length + 1];
                            System.arraycopy(eVarArr, 0, eVarArr2, 0, length);
                            eVarArr2[length] = eVar;
                            if (this.subscribers.compareAndSet(eVarArr, eVarArr2)) {
                                z = true;
                                break;
                            }
                        } else {
                            SubscriptionHelper.m8224a(eVar);
                            break;
                        }
                    }
                    if (z) {
                        aVar.mo19a(eVar);
                    }
                }
            } catch (Throwable th2) {
                C4209e.m5271h(th2);
                this.upstream.cancel();
                mo18a(th2);
            }
        }
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
        if (SubscriptionHelper.m8222g(j)) {
            C4209e.m5278a(this.requested, j);
            m9640h();
        }
    }

    /* renamed from: g */
    public boolean m9641g() {
        if (this.cancelled) {
            SimplePlainQueue<U> fVar = this.queue;
            if (fVar != null) {
                fVar.clear();
            }
            return true;
        } else if (this.delayErrors || this.errs.get() == null) {
            return false;
        } else {
            SimplePlainQueue<U> fVar2 = this.queue;
            if (fVar2 != null) {
                fVar2.clear();
            }
            Throwable b = this.errs.m8070b();
            if (b != ExceptionHelper.f10994a) {
                this.downstream.mo18a(b);
            }
            return true;
        }
    }

    /* renamed from: h */
    public void m9640h() {
        if (getAndIncrement() == 0) {
            m9639i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0135, code lost:
        if (r10 == r14) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0137, code lost:
        if (r9 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0139, code lost:
        r5 = r24.requested.addAndGet(-r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0141, code lost:
        r5 = androidx.recyclerview.widget.RecyclerView.FOREVER_NS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0146, code lost:
        r7.m9642g(r10);
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014c, code lost:
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014f, code lost:
        if (r5 == r10) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0151, code lost:
        if (r22 != null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0154, code lost:
        r10 = r13;
        r11 = r22;
        r14 = 0;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m9639i() {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p079bs.C1154f.m9639i():void");
    }

    /* renamed from: j */
    public SimpleQueue<U> m9638j() {
        SimplePlainQueue<U> fVar = this.queue;
        if (fVar == null) {
            if (this.maxConcurrency == Integer.MAX_VALUE) {
                fVar = new SpscLinkedArrayQueue<>(this.bufferSize);
            } else {
                fVar = new SpscArrayQueue<>(this.maxConcurrency);
            }
            this.queue = fVar;
        }
        return fVar;
    }

    /* renamed from: k */
    public void m9637k(FlowableFlatMap<T, U> eVar) {
        FlowableFlatMap<?, ?>[] eVarArr;
        FlowableFlatMap<?, ?>[] eVarArr2;
        do {
            eVarArr = this.subscribers.get();
            int length = eVarArr.length;
            if (length != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (eVarArr[i] == eVar) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        eVarArr2 = f6201a;
                    } else {
                        FlowableFlatMap<?, ?>[] eVarArr3 = new FlowableFlatMap[length - 1];
                        System.arraycopy(eVarArr, 0, eVarArr3, 0, i);
                        System.arraycopy(eVarArr, i + 1, eVarArr3, i, (length - i) - 1);
                        eVarArr2 = eVarArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.subscribers.compareAndSet(eVarArr, eVarArr2));
    }
}
