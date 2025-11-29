package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.C18527h;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableCache<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final C18192a<T> f57754b;

    /* renamed from: c */
    final AtomicBoolean f57755c = new AtomicBoolean();

    /* renamed from: a */
    public static <T> AbstractC18590z<T> m16780a(AbstractC18590z<T> zVar) {
        return m16779a((AbstractC18590z) zVar, 16);
    }

    /* renamed from: a */
    public static <T> AbstractC18590z<T> m16779a(AbstractC18590z<T> zVar, int i) {
        C17871a.m16936a(i, "capacityHint");
        return C17793a.m17093a(new ObservableCache(zVar, new C18192a(zVar, i)));
    }

    private ObservableCache(AbstractC18590z<T> zVar, C18192a<T> aVar) {
        super(zVar);
        this.f57754b = aVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(agVar, this.f57754b);
        agVar.onSubscribe(replayDisposable);
        this.f57754b.m16775a((ReplayDisposable) replayDisposable);
        if (!this.f57755c.get() && this.f57755c.compareAndSet(false, true)) {
            this.f57754b.m16776a();
        }
        replayDisposable.replay();
    }

    /* renamed from: b */
    boolean m16778b() {
        return this.f57754b.f57761f;
    }

    /* renamed from: c */
    boolean m16777c() {
        return this.f57754b.f57760c.get().length != 0;
    }

    /* renamed from: R */
    int m16781R() {
        return this.f57754b.m16554c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableCache$a */
    /* loaded from: classes.dex */
    public static final class C18192a<T> extends C18527h implements AbstractC17742ag<T> {

        /* renamed from: d */
        static final ReplayDisposable[] f57756d = new ReplayDisposable[0];

        /* renamed from: e */
        static final ReplayDisposable[] f57757e = new ReplayDisposable[0];

        /* renamed from: a */
        final AbstractC18590z<? extends T> f57758a;

        /* renamed from: f */
        volatile boolean f57761f;

        /* renamed from: g */
        boolean f57762g;

        /* renamed from: c */
        final AtomicReference<ReplayDisposable<T>[]> f57760c = new AtomicReference<>(f57756d);

        /* renamed from: b */
        final SequentialDisposable f57759b = new SequentialDisposable();

        C18192a(AbstractC18590z<? extends T> zVar, int i) {
            super(i);
            this.f57758a = zVar;
        }

        /* renamed from: a */
        public boolean m16775a(ReplayDisposable<T> replayDisposable) {
            ReplayDisposable<T>[] replayDisposableArr;
            ReplayDisposable<T>[] replayDisposableArr2;
            do {
                replayDisposableArr = this.f57760c.get();
                if (replayDisposableArr == f57757e) {
                    return false;
                }
                int length = replayDisposableArr.length;
                replayDisposableArr2 = new ReplayDisposable[length + 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
                replayDisposableArr2[length] = replayDisposable;
            } while (!this.f57760c.compareAndSet(replayDisposableArr, replayDisposableArr2));
            return true;
        }

        /* renamed from: b */
        public void m16774b(ReplayDisposable<T> replayDisposable) {
            ReplayDisposable<T>[] replayDisposableArr;
            ReplayDisposable<T>[] replayDisposableArr2;
            do {
                replayDisposableArr = this.f57760c.get();
                int length = replayDisposableArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (replayDisposableArr[i2].equals(replayDisposable)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            replayDisposableArr2 = f57756d;
                        } else {
                            ReplayDisposable<T>[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                            System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i);
                            System.arraycopy(replayDisposableArr, i + 1, replayDisposableArr3, i, (length - i) - 1);
                            replayDisposableArr2 = replayDisposableArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f57760c.compareAndSet(replayDisposableArr, replayDisposableArr2));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57759b.update(bVar);
        }

        /* renamed from: a */
        public void m16776a() {
            this.f57758a.subscribe(this);
            this.f57761f = true;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f57762g) {
                m16556a(NotificationLite.next(t));
                for (ReplayDisposable<T> replayDisposable : this.f57760c.get()) {
                    replayDisposable.replay();
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.f57762g) {
                this.f57762g = true;
                m16556a(NotificationLite.error(th));
                this.f57759b.dispose();
                for (ReplayDisposable<T> replayDisposable : this.f57760c.getAndSet(f57757e)) {
                    replayDisposable.replay();
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f57762g) {
                this.f57762g = true;
                m16556a(NotificationLite.complete());
                this.f57759b.dispose();
                for (ReplayDisposable<T> replayDisposable : this.f57760c.getAndSet(f57757e)) {
                    replayDisposable.replay();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ReplayDisposable<T> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = 7058506693698832024L;
        volatile boolean cancelled;
        final AbstractC17742ag<? super T> child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        int index;
        final C18192a<T> state;

        ReplayDisposable(AbstractC17742ag<? super T> agVar, C18192a<T> aVar) {
            this.child = agVar;
            this.state = aVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.m16774b(this);
            }
        }

        public void replay() {
            if (getAndIncrement() == 0) {
                AbstractC17742ag<? super T> agVar = this.child;
                int i = 1;
                while (!this.cancelled) {
                    int c = this.state.m16554c();
                    if (c != 0) {
                        Object[] objArr = this.currentBuffer;
                        if (objArr == null) {
                            objArr = this.state.m16555b();
                            this.currentBuffer = objArr;
                        }
                        int length = objArr.length - 1;
                        int i2 = this.index;
                        int i3 = this.currentIndexInBuffer;
                        while (i2 < c) {
                            if (!this.cancelled) {
                                if (i3 == length) {
                                    objArr = (Object[]) objArr[length];
                                    i3 = 0;
                                }
                                if (!NotificationLite.accept(objArr[i3], agVar)) {
                                    i3++;
                                    i2++;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (!this.cancelled) {
                            this.index = i2;
                            this.currentIndexInBuffer = i3;
                            this.currentBuffer = objArr;
                        } else {
                            return;
                        }
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }
}
