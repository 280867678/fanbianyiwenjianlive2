package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;

/* loaded from: classes2.dex */
public final class ObservableFromArray<T> extends Observable<T> {

    /* renamed from: a */
    public final T[] f38366a;

    /* loaded from: classes2.dex */
    static final class FromArrayDisposable<T> extends BasicQueueDisposable<T> {

        /* renamed from: a */
        public final Observer<? super T> f38367a;

        /* renamed from: b */
        public final T[] f38368b;

        /* renamed from: c */
        public int f38369c;

        /* renamed from: d */
        public boolean f38370d;

        /* renamed from: e */
        public volatile boolean f38371e;

        public FromArrayDisposable(Observer<? super T> observer, T[] tArr) {
            this.f38367a = observer;
            this.f38368b = tArr;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f38370d = true;
            return 1;
        }

        /* renamed from: b */
        public void m5051b() {
            T[] tArr = this.f38368b;
            int length = tArr.length;
            for (int i = 0; i < length && !mo123d(); i++) {
                T t = tArr[i];
                if (t == null) {
                    Observer<? super T> observer = this.f38367a;
                    observer.mo117a((Throwable) new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                this.f38367a.mo118a((Observer<? super T>) t);
            }
            if (!mo123d()) {
                this.f38367a.mo115c();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38369c = this.f38368b.length;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38371e;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f38369c == this.f38368b.length;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() {
            int i = this.f38369c;
            T[] tArr = this.f38368b;
            if (i == tArr.length) {
                return null;
            }
            this.f38369c = i + 1;
            T t = tArr[i];
            ObjectHelper.m5573a((Object) t, "The array element is null");
            return t;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38371e = true;
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        FromArrayDisposable fromArrayDisposable = new FromArrayDisposable(observer, this.f38366a);
        observer.mo119a((Disposable) fromArrayDisposable);
        if (!fromArrayDisposable.f38370d) {
            fromArrayDisposable.m5051b();
        }
    }
}
