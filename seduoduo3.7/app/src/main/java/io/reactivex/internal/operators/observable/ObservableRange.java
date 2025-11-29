package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* loaded from: classes2.dex */
public final class ObservableRange extends Observable<Integer> {

    /* renamed from: a */
    public final int f38614a;

    /* renamed from: b */
    public final long f38615b;

    /* loaded from: classes2.dex */
    static final class RangeDisposable extends BasicIntQueueDisposable<Integer> {

        /* renamed from: a */
        public final Observer<? super Integer> f38616a;

        /* renamed from: b */
        public final long f38617b;

        /* renamed from: c */
        public long f38618c;

        /* renamed from: d */
        public boolean f38619d;

        public RangeDisposable(Observer<? super Integer> observer, long j, long j2) {
            this.f38616a = observer;
            this.f38618c = j;
            this.f38617b = j2;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            set(1);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38618c = this.f38617b;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() != 0;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f38618c == this.f38617b;
        }

        public void run() {
            if (!this.f38619d) {
                Observer<? super Integer> observer = this.f38616a;
                long j = this.f38617b;
                for (long j2 = this.f38618c; j2 != j && get() == 0; j2++) {
                    observer.mo118a((Observer<? super Integer>) Integer.valueOf((int) j2));
                }
                if (get() == 0) {
                    lazySet(1);
                    observer.mo115c();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f38619d = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public Integer poll() throws Exception {
            long j = this.f38618c;
            if (j != this.f38617b) {
                this.f38618c = 1 + j;
                return Integer.valueOf((int) j);
            }
            lazySet(1);
            return null;
        }
    }

    public ObservableRange(int i, int i2) {
        this.f38614a = i;
        this.f38615b = i + i2;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Integer> observer) {
        RangeDisposable rangeDisposable = new RangeDisposable(observer, this.f38614a, this.f38615b);
        observer.mo119a((Disposable) rangeDisposable);
        rangeDisposable.run();
    }
}
