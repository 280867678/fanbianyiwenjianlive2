package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* loaded from: classes2.dex */
public final class ObservableRangeLong extends Observable<Long> {

    /* renamed from: a */
    public final long f38620a;

    /* renamed from: b */
    public final long f38621b;

    /* loaded from: classes2.dex */
    static final class RangeDisposable extends BasicIntQueueDisposable<Long> {

        /* renamed from: a */
        public final Observer<? super Long> f38622a;

        /* renamed from: b */
        public final long f38623b;

        /* renamed from: c */
        public long f38624c;

        /* renamed from: d */
        public boolean f38625d;

        public RangeDisposable(Observer<? super Long> observer, long j, long j2) {
            this.f38622a = observer;
            this.f38624c = j;
            this.f38623b = j2;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            set(1);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38624c = this.f38623b;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() != 0;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f38624c == this.f38623b;
        }

        public void run() {
            if (!this.f38625d) {
                Observer<? super Long> observer = this.f38622a;
                long j = this.f38623b;
                for (long j2 = this.f38624c; j2 != j && get() == 0; j2++) {
                    observer.mo118a((Observer<? super Long>) Long.valueOf(j2));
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
            this.f38625d = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public Long poll() throws Exception {
            long j = this.f38624c;
            if (j != this.f38623b) {
                this.f38624c = 1 + j;
                return Long.valueOf(j);
            }
            lazySet(1);
            return null;
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Long> observer) {
        long j = this.f38620a;
        RangeDisposable rangeDisposable = new RangeDisposable(observer, j, j + this.f38621b);
        observer.mo119a((Disposable) rangeDisposable);
        rangeDisposable.run();
    }
}
