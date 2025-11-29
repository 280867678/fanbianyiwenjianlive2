package io1.reactivex.p484b0.p489e.p493d;

import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p488d.BasicQueueDisposable;

/* renamed from: f.a.b0.e.d.j */
/* loaded from: classes2.dex */
public final class ObservableFromArray<T> extends Observable<T> {

    /* renamed from: b */
    public final T[] f20626b;

    /* compiled from: ObservableFromArray.java */
    /* renamed from: f.a.b0.e.d.j$a */
    /* loaded from: classes2.dex */
    public static final class C6178a<T> extends BasicQueueDisposable<T> {

        /* renamed from: b */
        public final Observer<? super T> f20627b;

        /* renamed from: c */
        public final T[] f20628c;

        /* renamed from: d */
        public int f20629d;

        /* renamed from: e */
        public boolean f20630e;

        /* renamed from: f */
        public volatile boolean f20631f;

        public C6178a(Observer<? super T> rVar, T[] tArr) {
            this.f20627b = rVar;
            this.f20628c = tArr;
        }

        /* renamed from: a */
        public void m688a() {
            T[] tArr = this.f20628c;
            int length = tArr.length;
            for (int i = 0; i < length && !isDisposed(); i++) {
                T t = tArr[i];
                if (t == null) {
                    Observer<? super T> rVar = this.f20627b;
                    rVar.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                this.f20627b.onNext(t);
            }
            if (!isDisposed()) {
                this.f20627b.onComplete();
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public void clear() {
            this.f20629d = this.f20628c.length;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20631f = true;
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20631f;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public boolean isEmpty() {
            return this.f20629d == this.f20628c.length;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() {
            int i = this.f20629d;
            T[] tArr = this.f20628c;
            if (i == tArr.length) {
                return null;
            }
            this.f20629d = i + 1;
            T t = tArr[i];
            ObjectHelper.m694a((Object) t, "The array element is null");
            return t;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f20630e = true;
            return 1;
        }
    }

    public ObservableFromArray(T[] tArr) {
        this.f20626b = tArr;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        C6178a aVar = new C6178a(rVar, this.f20626b);
        rVar.onSubscribe(aVar);
        if (!aVar.f20630e) {
            aVar.m688a();
        }
    }
}
