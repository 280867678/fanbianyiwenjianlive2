package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p489e.p493d.AbstractObservableWithUpstream;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: c */
    public final int f21155c;

    /* renamed from: d */
    public final int f21156d;

    /* renamed from: e */
    public final Callable<U> f21157e;

    /* loaded from: classes2.dex */
    public static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements Observer<T>, Disposable {
        public static final long serialVersionUID = -8223395059921494546L;
        public final Callable<U> bufferSupplier;
        public final ArrayDeque<U> buffers = new ArrayDeque<>();
        public final int count;
        public final Observer<? super U> downstream;
        public long index;
        public final int skip;
        public Disposable upstream;

        public BufferSkipObserver(Observer<? super U> rVar, int i, int i2, Callable<U> callable) {
            this.downstream = rVar;
            this.count = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.upstream.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.buffers.clear();
            this.downstream.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            long j = this.index;
            this.index = 1 + j;
            if (j % this.skip == 0) {
                try {
                    U call = this.bufferSupplier.call();
                    ObjectHelper.m694a(call, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    this.buffers.offer(call);
                } catch (Throwable th) {
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(th);
                    return;
                }
            }
            Iterator<U> it = this.buffers.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t);
                if (this.count <= next.size()) {
                    it.remove();
                    this.downstream.onNext(next);
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableBuffer$a */
    /* loaded from: classes2.dex */
    public static final class C6348a<T, U extends Collection<? super T>> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super U> f21158b;

        /* renamed from: c */
        public final int f21159c;

        /* renamed from: d */
        public final Callable<U> f21160d;

        /* renamed from: e */
        public U f21161e;

        /* renamed from: f */
        public int f21162f;

        /* renamed from: g */
        public Disposable f21163g;

        public C6348a(Observer<? super U> rVar, int i, Callable<U> callable) {
            this.f21158b = rVar;
            this.f21159c = i;
            this.f21160d = callable;
        }

        /* renamed from: a */
        public boolean m124a() {
            try {
                U call = this.f21160d.call();
                ObjectHelper.m694a(call, "Empty buffer supplied");
                this.f21161e = call;
                return true;
            } catch (Throwable th) {
                Exceptions.m440b(th);
                this.f21161e = null;
                Disposable bVar = this.f21163g;
                if (bVar == null) {
                    EmptyDisposable.error(th, this.f21158b);
                    return false;
                }
                bVar.dispose();
                this.f21158b.onError(th);
                return false;
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f21163g.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f21163g.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            U u = this.f21161e;
            if (u != null) {
                this.f21161e = null;
                if (!u.isEmpty()) {
                    this.f21158b.onNext(u);
                }
                this.f21158b.onComplete();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f21161e = null;
            this.f21158b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            U u = this.f21161e;
            if (u != null) {
                u.add(t);
                int i = this.f21162f + 1;
                this.f21162f = i;
                if (i >= this.f21159c) {
                    this.f21158b.onNext(u);
                    this.f21162f = 0;
                    m124a();
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f21163g, bVar)) {
                this.f21163g = bVar;
                this.f21158b.onSubscribe(this);
            }
        }
    }

    public ObservableBuffer(ObservableSource<T> pVar, int i, int i2, Callable<U> callable) {
        super(pVar);
        this.f21155c = i;
        this.f21156d = i2;
        this.f21157e = callable;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super U> rVar) {
        int i = this.f21156d;
        int i2 = this.f21155c;
        if (i == i2) {
            C6348a aVar = new C6348a(rVar, i2, this.f21157e);
            if (aVar.m124a()) {
                this.f20595b.mo118a(aVar);
                return;
            }
            return;
        }
        this.f20595b.mo118a(new BufferSkipObserver(rVar, i2, i, this.f21157e));
    }
}
