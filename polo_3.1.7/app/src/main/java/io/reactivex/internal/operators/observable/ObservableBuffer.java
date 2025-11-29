package io.reactivex.internal.operators.observable;

import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends f.a.b0.e.d.a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    public final int f14838c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14839d;

    /* renamed from: e  reason: collision with root package name */
    public final Callable<U> f14840e;

    /* loaded from: classes2.dex */
    public static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements r<T>, b {
        public static final long serialVersionUID = -8223395059921494546L;
        public final Callable<U> bufferSupplier;
        public final ArrayDeque<U> buffers = new ArrayDeque<>();
        public final int count;
        public final r<? super U> downstream;
        public long index;
        public final int skip;
        public b upstream;

        public BufferSkipObserver(r<? super U> rVar, int i2, int i3, Callable<U> callable) {
            this.downstream = rVar;
            this.count = i2;
            this.skip = i3;
            this.bufferSupplier = callable;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.upstream.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.buffers.clear();
            this.downstream.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            long j = this.index;
            this.index = 1 + j;
            if (j % this.skip == 0) {
                try {
                    U call = this.bufferSupplier.call();
                    f.a.b0.b.b.a(call, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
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

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class a<T, U extends Collection<? super T>> implements r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super U> f14841b;

        /* renamed from: c  reason: collision with root package name */
        public final int f14842c;

        /* renamed from: d  reason: collision with root package name */
        public final Callable<U> f14843d;

        /* renamed from: e  reason: collision with root package name */
        public U f14844e;

        /* renamed from: f  reason: collision with root package name */
        public int f14845f;

        /* renamed from: g  reason: collision with root package name */
        public b f14846g;

        public a(r<? super U> rVar, int i2, Callable<U> callable) {
            this.f14841b = rVar;
            this.f14842c = i2;
            this.f14843d = callable;
        }

        public boolean a() {
            try {
                U call = this.f14843d.call();
                f.a.b0.b.b.a(call, "Empty buffer supplied");
                this.f14844e = call;
                return true;
            } catch (Throwable th) {
                f.a.z.a.b(th);
                this.f14844e = null;
                b bVar = this.f14846g;
                if (bVar == null) {
                    EmptyDisposable.error(th, this.f14841b);
                    return false;
                }
                bVar.dispose();
                this.f14841b.onError(th);
                return false;
            }
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14846g.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14846g.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            U u = this.f14844e;
            if (u != null) {
                this.f14844e = null;
                if (!u.isEmpty()) {
                    this.f14841b.onNext(u);
                }
                this.f14841b.onComplete();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14844e = null;
            this.f14841b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            U u = this.f14844e;
            if (u != null) {
                u.add(t);
                int i2 = this.f14845f + 1;
                this.f14845f = i2;
                if (i2 >= this.f14842c) {
                    this.f14841b.onNext(u);
                    this.f14845f = 0;
                    a();
                }
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14846g, bVar)) {
                this.f14846g = bVar;
                this.f14841b.onSubscribe(this);
            }
        }
    }

    public ObservableBuffer(p<T> pVar, int i2, int i3, Callable<U> callable) {
        super(pVar);
        this.f14838c = i2;
        this.f14839d = i3;
        this.f14840e = callable;
    }

    @Override // f.a.m
    public void b(r<? super U> rVar) {
        int i2 = this.f14839d;
        int i3 = this.f14838c;
        if (i2 == i3) {
            a aVar = new a(rVar, i3, this.f14840e);
            if (aVar.a()) {
                this.f14330b.a(aVar);
                return;
            }
            return;
        }
        this.f14330b.a(new BufferSkipObserver(rVar, i3, i2, this.f14840e));
    }
}
