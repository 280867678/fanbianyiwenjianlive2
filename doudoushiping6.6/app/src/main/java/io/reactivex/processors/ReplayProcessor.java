package io.reactivex.processors;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ReplayProcessor<T> extends AbstractC18569a<T> {

    /* renamed from: b */
    final AbstractC18565a<T> f59088b;

    /* renamed from: c */
    boolean f59089c;

    /* renamed from: d */
    final AtomicReference<ReplaySubscription<T>[]> f59090d = new AtomicReference<>(f59085e);

    /* renamed from: g */
    private static final Object[] f59087g = new Object[0];

    /* renamed from: e */
    static final ReplaySubscription[] f59085e = new ReplaySubscription[0];

    /* renamed from: f */
    static final ReplaySubscription[] f59086f = new ReplaySubscription[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.processors.ReplayProcessor$a */
    /* loaded from: classes.dex */
    public interface AbstractC18565a<T> {
        /* renamed from: a */
        void mo15838a();

        /* renamed from: a */
        void mo15837a(ReplaySubscription<T> replaySubscription);

        /* renamed from: a */
        void mo15836a(T t);

        /* renamed from: a */
        void mo15835a(Throwable th);

        /* renamed from: a */
        T[] mo15834a(T[] tArr);

        /* renamed from: b */
        int mo15833b();

        @AbstractC17759f
        /* renamed from: c */
        T mo15832c();

        /* renamed from: d */
        boolean mo15831d();

        /* renamed from: e */
        Throwable mo15830e();

        /* renamed from: f */
        void mo15829f();
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: T */
    public static <T> ReplayProcessor<T> m15858T() {
        return new ReplayProcessor<>(new C18568d(16));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: m */
    public static <T> ReplayProcessor<T> m15846m(int i) {
        return new ReplayProcessor<>(new C18568d(i));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: n */
    public static <T> ReplayProcessor<T> m15845n(int i) {
        return new ReplayProcessor<>(new C18567c(i));
    }

    /* renamed from: Y */
    static <T> ReplayProcessor<T> m15857Y() {
        return new ReplayProcessor<>(new C18567c(Integer.MAX_VALUE));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: s */
    public static <T> ReplayProcessor<T> m15844s(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new ReplayProcessor<>(new C18566b(Integer.MAX_VALUE, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public static <T> ReplayProcessor<T> m15849b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        return new ReplayProcessor<>(new C18566b(i, j, timeUnit, ahVar));
    }

    ReplayProcessor(AbstractC18565a<T> aVar) {
        this.f59088b = aVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        ReplaySubscription<T> replaySubscription = new ReplaySubscription<>(cVar, this);
        cVar.onSubscribe(replaySubscription);
        if (!m15855a((ReplaySubscription) replaySubscription) || !replaySubscription.cancelled) {
            this.f59088b.mo15837a((ReplaySubscription) replaySubscription);
        } else {
            m15848b((ReplaySubscription) replaySubscription);
        }
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (this.f59089c) {
            dVar.cancel();
        } else {
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f59089c) {
            AbstractC18565a<T> aVar = this.f59088b;
            aVar.mo15836a((AbstractC18565a<T>) t);
            for (ReplaySubscription<T> replaySubscription : this.f59090d.get()) {
                aVar.mo15837a((ReplaySubscription) replaySubscription);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59089c) {
            C17793a.m17090a(th);
            return;
        }
        this.f59089c = true;
        AbstractC18565a<T> aVar = this.f59088b;
        aVar.mo15835a(th);
        for (ReplaySubscription<T> replaySubscription : this.f59090d.getAndSet(f59086f)) {
            aVar.mo15837a((ReplaySubscription) replaySubscription);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f59089c) {
            this.f59089c = true;
            AbstractC18565a<T> aVar = this.f59088b;
            aVar.mo15838a();
            for (ReplaySubscription<T> replaySubscription : this.f59090d.getAndSet(f59086f)) {
                aVar.mo15837a((ReplaySubscription) replaySubscription);
            }
        }
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: U */
    public boolean mo15816U() {
        return this.f59090d.get().length != 0;
    }

    /* renamed from: Z */
    int m15856Z() {
        return this.f59090d.get().length;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    @AbstractC17759f
    /* renamed from: X */
    public Throwable mo15813X() {
        AbstractC18565a<T> aVar = this.f59088b;
        if (aVar.mo15831d()) {
            return aVar.mo15830e();
        }
        return null;
    }

    @AbstractC17757d
    /* renamed from: aa */
    public void m15854aa() {
        this.f59088b.mo15829f();
    }

    /* renamed from: ab */
    public T m15853ab() {
        return this.f59088b.mo15832c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ad */
    public Object[] m15852ad() {
        Object[] c = m15847c(f59087g);
        return c == f59087g ? new Object[0] : c;
    }

    /* renamed from: c */
    public T[] m15847c(T[] tArr) {
        return this.f59088b.mo15834a((Object[]) tArr);
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: W */
    public boolean mo15814W() {
        AbstractC18565a<T> aVar = this.f59088b;
        return aVar.mo15831d() && aVar.mo15830e() == null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: V */
    public boolean mo15815V() {
        AbstractC18565a<T> aVar = this.f59088b;
        return aVar.mo15831d() && aVar.mo15830e() != null;
    }

    /* renamed from: ae */
    public boolean m15851ae() {
        return this.f59088b.mo15833b() != 0;
    }

    /* renamed from: af */
    int m15850af() {
        return this.f59088b.mo15833b();
    }

    /* renamed from: a */
    boolean m15855a(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription<T>[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.f59090d.get();
            if (replaySubscriptionArr == f59086f) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replaySubscriptionArr2 = new ReplaySubscription[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
        } while (!this.f59090d.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
        return true;
    }

    /* renamed from: b */
    void m15848b(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription<T>[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.f59090d.get();
            if (replaySubscriptionArr != f59086f && replaySubscriptionArr != f59085e) {
                int length = replaySubscriptionArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (replaySubscriptionArr[i2] == replaySubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        replaySubscriptionArr2 = f59085e;
                    } else {
                        ReplaySubscription<T>[] replaySubscriptionArr3 = new ReplaySubscription[length - 1];
                        System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i);
                        System.arraycopy(replaySubscriptionArr, i + 1, replaySubscriptionArr3, i, (length - i) - 1);
                        replaySubscriptionArr2 = replaySubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f59090d.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ReplaySubscription<T> extends AtomicInteger implements AbstractC20361d {
        private static final long serialVersionUID = 466549804534799122L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        long emitted;
        Object index;
        final AtomicLong requested = new AtomicLong();
        final ReplayProcessor<T> state;

        ReplaySubscription(AbstractC20360c<? super T> cVar, ReplayProcessor<T> replayProcessor) {
            this.actual = cVar;
            this.state = replayProcessor;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                this.state.f59088b.mo15837a((ReplaySubscription) this);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.m15848b((ReplaySubscription) this);
            }
        }
    }

    /* renamed from: io.reactivex.processors.ReplayProcessor$d */
    /* loaded from: classes.dex */
    static final class C18568d<T> implements AbstractC18565a<T> {

        /* renamed from: a */
        final List<T> f59106a;

        /* renamed from: b */
        Throwable f59107b;

        /* renamed from: c */
        volatile boolean f59108c;

        /* renamed from: d */
        volatile int f59109d;

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: f */
        public void mo15829f() {
        }

        C18568d(int i) {
            this.f59106a = new ArrayList(C17871a.m16936a(i, "capacityHint"));
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15836a(T t) {
            this.f59106a.add(t);
            this.f59109d++;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15835a(Throwable th) {
            this.f59107b = th;
            this.f59108c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15838a() {
            this.f59108c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        @AbstractC17759f
        /* renamed from: c */
        public T mo15832c() {
            int i = this.f59109d;
            if (i == 0) {
                return null;
            }
            return this.f59106a.get(i - 1);
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public T[] mo15834a(T[] tArr) {
            int i = this.f59109d;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<T> list = this.f59106a;
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            for (int i2 = 0; i2 < i; i2++) {
                tArr[i2] = list.get(i2);
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15837a(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() == 0) {
                List<T> list = this.f59106a;
                AbstractC20360c<? super T> cVar = replaySubscription.actual;
                Integer num = (Integer) replaySubscription.index;
                int i = 0;
                if (num != null) {
                    i = num.intValue();
                } else {
                    replaySubscription.index = 0;
                }
                long j = replaySubscription.emitted;
                int i2 = 1;
                do {
                    long j2 = replaySubscription.requested.get();
                    while (j != j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z = this.f59108c;
                        int i3 = this.f59109d;
                        if (z && i == i3) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th = this.f59107b;
                            if (th == null) {
                                cVar.onComplete();
                                return;
                            } else {
                                cVar.onError(th);
                                return;
                            }
                        } else if (i == i3) {
                            break;
                        } else {
                            cVar.onNext(list.get(i));
                            i++;
                            j++;
                        }
                    }
                    if (j == j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z2 = this.f59108c;
                        int i4 = this.f59109d;
                        if (z2 && i == i4) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th2 = this.f59107b;
                            if (th2 == null) {
                                cVar.onComplete();
                                return;
                            } else {
                                cVar.onError(th2);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = Integer.valueOf(i);
                    replaySubscription.emitted = j;
                    i2 = replaySubscription.addAndGet(-i2);
                } while (i2 != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: b */
        public int mo15833b() {
            return this.f59109d;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: d */
        public boolean mo15831d() {
            return this.f59108c;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: e */
        public Throwable mo15830e() {
            return this.f59107b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        Node(T t) {
            this.value = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        TimedNode(T t, long j) {
            this.value = t;
            this.time = j;
        }
    }

    /* renamed from: io.reactivex.processors.ReplayProcessor$c */
    /* loaded from: classes.dex */
    static final class C18567c<T> implements AbstractC18565a<T> {

        /* renamed from: a */
        final int f59100a;

        /* renamed from: b */
        int f59101b;

        /* renamed from: c */
        volatile Node<T> f59102c;

        /* renamed from: d */
        Node<T> f59103d;

        /* renamed from: e */
        Throwable f59104e;

        /* renamed from: f */
        volatile boolean f59105f;

        C18567c(int i) {
            this.f59100a = C17871a.m16936a(i, "maxSize");
            Node<T> node = new Node<>(null);
            this.f59103d = node;
            this.f59102c = node;
        }

        /* renamed from: g */
        void m15839g() {
            int i = this.f59101b;
            if (i > this.f59100a) {
                this.f59101b = i - 1;
                this.f59102c = this.f59102c.get();
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15836a(T t) {
            Node<T> node = new Node<>(t);
            Node<T> node2 = this.f59103d;
            this.f59103d = node;
            this.f59101b++;
            node2.set(node);
            m15839g();
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15835a(Throwable th) {
            this.f59104e = th;
            mo15829f();
            this.f59105f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15838a() {
            mo15829f();
            this.f59105f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: f */
        public void mo15829f() {
            if (this.f59102c.value != null) {
                Node<T> node = new Node<>(null);
                node.lazySet(this.f59102c.get());
                this.f59102c = node;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: d */
        public boolean mo15831d() {
            return this.f59105f;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: e */
        public Throwable mo15830e() {
            return this.f59104e;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: c */
        public T mo15832c() {
            Node<T> node = this.f59102c;
            while (true) {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    return node.value;
                }
                node = node2;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public T[] mo15834a(T[] tArr) {
            Node<T> node = this.f59102c;
            Node<T> node2 = node;
            int i = 0;
            while (true) {
                node2 = node2.get();
                if (node2 == null) {
                    break;
                }
                i++;
            }
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            for (int i2 = 0; i2 < i; i2++) {
                node = node.get();
                tArr[i2] = node.value;
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15837a(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() == 0) {
                AbstractC20360c<? super T> cVar = replaySubscription.actual;
                Node<T> node = (Node) replaySubscription.index;
                if (node == null) {
                    node = this.f59102c;
                }
                long j = replaySubscription.emitted;
                int i = 1;
                do {
                    long j2 = replaySubscription.requested.get();
                    while (j != j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z = this.f59105f;
                        Node<T> node2 = node.get();
                        boolean z2 = node2 == null;
                        if (z && z2) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th = this.f59104e;
                            if (th == null) {
                                cVar.onComplete();
                                return;
                            } else {
                                cVar.onError(th);
                                return;
                            }
                        } else if (z2) {
                            break;
                        } else {
                            cVar.onNext((T) node2.value);
                            j++;
                            node = node2;
                        }
                    }
                    if (j == j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else if (this.f59105f && node.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th2 = this.f59104e;
                            if (th2 == null) {
                                cVar.onComplete();
                                return;
                            } else {
                                cVar.onError(th2);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = node;
                    replaySubscription.emitted = j;
                    i = replaySubscription.addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: b */
        public int mo15833b() {
            Node<T> node = this.f59102c;
            int i = 0;
            while (i != Integer.MAX_VALUE && (node = node.get()) != null) {
                i++;
            }
            return i;
        }
    }

    /* renamed from: io.reactivex.processors.ReplayProcessor$b */
    /* loaded from: classes.dex */
    static final class C18566b<T> implements AbstractC18565a<T> {

        /* renamed from: a */
        final int f59091a;

        /* renamed from: b */
        final long f59092b;

        /* renamed from: c */
        final TimeUnit f59093c;

        /* renamed from: d */
        final AbstractC17743ah f59094d;

        /* renamed from: e */
        int f59095e;

        /* renamed from: f */
        volatile TimedNode<T> f59096f;

        /* renamed from: g */
        TimedNode<T> f59097g;

        /* renamed from: h */
        Throwable f59098h;

        /* renamed from: i */
        volatile boolean f59099i;

        C18566b(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f59091a = C17871a.m16936a(i, "maxSize");
            this.f59092b = C17871a.m16934a(j, "maxAge");
            this.f59093c = (TimeUnit) C17871a.m16931a(timeUnit, "unit is null");
            this.f59094d = (AbstractC17743ah) C17871a.m16931a(ahVar, "scheduler is null");
            TimedNode<T> timedNode = new TimedNode<>(null, 0L);
            this.f59097g = timedNode;
            this.f59096f = timedNode;
        }

        /* renamed from: g */
        void m15842g() {
            int i = this.f59095e;
            if (i > this.f59091a) {
                this.f59095e = i - 1;
                this.f59096f = this.f59096f.get();
            }
            long a = this.f59094d.mo17008a(this.f59093c) - this.f59092b;
            TimedNode<T> timedNode = this.f59096f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f59096f = timedNode;
                    return;
                } else if (timedNode2.time > a) {
                    this.f59096f = timedNode;
                    return;
                } else {
                    timedNode = timedNode2;
                }
            }
        }

        /* renamed from: h */
        void m15841h() {
            long a = this.f59094d.mo17008a(this.f59093c) - this.f59092b;
            TimedNode<T> timedNode = this.f59096f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    if (timedNode.value != null) {
                        this.f59096f = new TimedNode<>(null, 0L);
                        return;
                    } else {
                        this.f59096f = timedNode;
                        return;
                    }
                } else if (timedNode2.time <= a) {
                    timedNode = timedNode2;
                } else if (timedNode.value != null) {
                    TimedNode<T> timedNode3 = new TimedNode<>(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.f59096f = timedNode3;
                    return;
                } else {
                    this.f59096f = timedNode;
                    return;
                }
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: f */
        public void mo15829f() {
            if (this.f59096f.value != null) {
                TimedNode<T> timedNode = new TimedNode<>(null, 0L);
                timedNode.lazySet(this.f59096f.get());
                this.f59096f = timedNode;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15836a(T t) {
            TimedNode<T> timedNode = new TimedNode<>(t, this.f59094d.mo17008a(this.f59093c));
            TimedNode<T> timedNode2 = this.f59097g;
            this.f59097g = timedNode;
            this.f59095e++;
            timedNode2.set(timedNode);
            m15842g();
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15835a(Throwable th) {
            m15841h();
            this.f59098h = th;
            this.f59099i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15838a() {
            m15841h();
            this.f59099i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        @AbstractC17759f
        /* renamed from: c */
        public T mo15832c() {
            TimedNode<T> timedNode = this.f59096f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    break;
                }
                timedNode = timedNode2;
            }
            if (timedNode.time < this.f59094d.mo17008a(this.f59093c) - this.f59092b) {
                return null;
            }
            return timedNode.value;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public T[] mo15834a(T[] tArr) {
            TimedNode<T> i = m15840i();
            int a = m15843a((TimedNode) i);
            if (a != 0) {
                if (tArr.length < a) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), a));
                }
                for (int i2 = 0; i2 != a; i2++) {
                    i = i.get();
                    tArr[i2] = i.value;
                }
                if (tArr.length > a) {
                    tArr[a] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        /* renamed from: i */
        TimedNode<T> m15840i() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f59096f;
            long a = this.f59094d.mo17008a(this.f59093c) - this.f59092b;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                timedNode2 = timedNode3;
                timedNode = timedNode2;
                if (timedNode2 == null || timedNode2.time > a) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: a */
        public void mo15837a(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() == 0) {
                AbstractC20360c<? super T> cVar = replaySubscription.actual;
                TimedNode<T> timedNode = (TimedNode) replaySubscription.index;
                if (timedNode == null) {
                    timedNode = m15840i();
                }
                long j = replaySubscription.emitted;
                int i = 1;
                do {
                    long j2 = replaySubscription.requested.get();
                    while (j != j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z = this.f59099i;
                        TimedNode<T> timedNode2 = timedNode.get();
                        boolean z2 = timedNode2 == null;
                        if (z && z2) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th = this.f59098h;
                            if (th == null) {
                                cVar.onComplete();
                                return;
                            } else {
                                cVar.onError(th);
                                return;
                            }
                        } else if (z2) {
                            break;
                        } else {
                            cVar.onNext((T) timedNode2.value);
                            j++;
                            timedNode = timedNode2;
                        }
                    }
                    if (j == j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else if (this.f59099i && timedNode.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th2 = this.f59098h;
                            if (th2 == null) {
                                cVar.onComplete();
                                return;
                            } else {
                                cVar.onError(th2);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = timedNode;
                    replaySubscription.emitted = j;
                    i = replaySubscription.addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: b */
        public int mo15833b() {
            return m15843a((TimedNode) m15840i());
        }

        /* renamed from: a */
        int m15843a(TimedNode<T> timedNode) {
            int i = 0;
            while (i != Integer.MAX_VALUE && (timedNode = timedNode.get()) != null) {
                i++;
            }
            return i;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: e */
        public Throwable mo15830e() {
            return this.f59098h;
        }

        @Override // io.reactivex.processors.ReplayProcessor.AbstractC18565a
        /* renamed from: d */
        public boolean mo15831d() {
            return this.f59099i;
        }
    }
}
