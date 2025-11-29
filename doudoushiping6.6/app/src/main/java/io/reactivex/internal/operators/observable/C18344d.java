package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.C18589y;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p470e.C17793a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.internal.operators.observable.d */
/* loaded from: classes3.dex */
public final class C18344d<T> implements Iterable<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58350a;

    public C18344d(AbstractC17740ae<T> aeVar) {
        this.f58350a = aeVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new C18345a(this.f58350a, new C18346b());
    }

    /* renamed from: io.reactivex.internal.operators.observable.d$a */
    /* loaded from: classes.dex */
    static final class C18345a<T> implements Iterator<T> {

        /* renamed from: a */
        private final C18346b<T> f58351a;

        /* renamed from: b */
        private final AbstractC17740ae<T> f58352b;

        /* renamed from: c */
        private T f58353c;

        /* renamed from: d */
        private boolean f58354d = true;

        /* renamed from: e */
        private boolean f58355e = true;

        /* renamed from: f */
        private Throwable f58356f;

        /* renamed from: g */
        private boolean f58357g;

        C18345a(AbstractC17740ae<T> aeVar, C18346b<T> bVar) {
            this.f58352b = aeVar;
            this.f58351a = bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f58356f;
            if (th != null) {
                throw ExceptionHelper.m16589a(th);
            } else if (!this.f58354d) {
                return false;
            } else {
                return !this.f58355e || m16700a();
            }
        }

        /* renamed from: a */
        private boolean m16700a() {
            if (!this.f58357g) {
                this.f58357g = true;
                this.f58351a.m16697b();
                new C18281az(this.f58352b).subscribe(this.f58351a);
            }
            try {
                C18589y<T> a = this.f58351a.m16699a();
                if (a.m15533c()) {
                    this.f58355e = false;
                    this.f58353c = a.m15532d();
                    return true;
                }
                this.f58354d = false;
                if (a.m15537a()) {
                    return false;
                }
                this.f58356f = a.m15531e();
                throw ExceptionHelper.m16589a(this.f58356f);
            } catch (InterruptedException e) {
                this.f58351a.dispose();
                this.f58356f = e;
                throw ExceptionHelper.m16589a(e);
            }
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f58356f;
            if (th != null) {
                throw ExceptionHelper.m16589a(th);
            } else if (hasNext()) {
                this.f58355e = true;
                return this.f58353c;
            } else {
                throw new NoSuchElementException("No more elements");
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.d$b */
    /* loaded from: classes.dex */
    public static final class C18346b<T> extends AbstractC18552d<C18589y<T>> {

        /* renamed from: b */
        private final BlockingQueue<C18589y<T>> f58359b = new ArrayBlockingQueue(1);

        /* renamed from: a */
        final AtomicInteger f58358a = new AtomicInteger();

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        C18346b() {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            C17793a.m17090a(th);
        }

        /* renamed from: a */
        public void onNext(C18589y<T> yVar) {
            if (this.f58358a.getAndSet(0) == 1 || !yVar.m15533c()) {
                while (!this.f58359b.offer(yVar)) {
                    C18589y<T> poll = this.f58359b.poll();
                    if (poll != null && !poll.m15533c()) {
                        yVar = poll;
                    }
                }
            }
        }

        /* renamed from: a */
        public C18589y<T> m16699a() throws InterruptedException {
            m16697b();
            C18522c.m16572a();
            return this.f58359b.take();
        }

        /* renamed from: b */
        void m16697b() {
            this.f58358a.set(1);
        }
    }
}
