package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.C18589y;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p470e.C17793a;
import io.reactivex.subscribers.AbstractC18580b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.internal.operators.flowable.d */
/* loaded from: classes3.dex */
public final class C18066d<T> implements Iterable<T> {

    /* renamed from: a */
    final AbstractC20359b<? extends T> f57300a;

    public C18066d(AbstractC20359b<? extends T> bVar) {
        this.f57300a = bVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new C18067a(this.f57300a, new C18068b());
    }

    /* renamed from: io.reactivex.internal.operators.flowable.d$a */
    /* loaded from: classes.dex */
    static final class C18067a<T> implements Iterator<T> {

        /* renamed from: a */
        private final C18068b<T> f57301a;

        /* renamed from: b */
        private final AbstractC20359b<? extends T> f57302b;

        /* renamed from: c */
        private T f57303c;

        /* renamed from: d */
        private boolean f57304d = true;

        /* renamed from: e */
        private boolean f57305e = true;

        /* renamed from: f */
        private Throwable f57306f;

        /* renamed from: g */
        private boolean f57307g;

        C18067a(AbstractC20359b<? extends T> bVar, C18068b<T> bVar2) {
            this.f57302b = bVar;
            this.f57301a = bVar2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f57306f;
            if (th != null) {
                throw ExceptionHelper.m16589a(th);
            } else if (!this.f57304d) {
                return false;
            } else {
                return !this.f57305e || m16824a();
            }
        }

        /* renamed from: a */
        private boolean m16824a() {
            try {
                if (!this.f57307g) {
                    this.f57307g = true;
                    this.f57301a.m16821b();
                    AbstractC18536j.m16177d((AbstractC20359b) this.f57302b).m16027x().m16385a((AbstractC18541o<? super C18589y<T>>) this.f57301a);
                }
                C18589y<T> a = this.f57301a.m16823a();
                if (a.m15533c()) {
                    this.f57305e = false;
                    this.f57303c = a.m15532d();
                    return true;
                }
                this.f57304d = false;
                if (a.m15537a()) {
                    return false;
                }
                if (a.m15534b()) {
                    this.f57306f = a.m15531e();
                    throw ExceptionHelper.m16589a(this.f57306f);
                }
                throw new IllegalStateException("Should not reach here");
            } catch (InterruptedException e) {
                this.f57301a.dispose();
                this.f57306f = e;
                throw ExceptionHelper.m16589a(e);
            }
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f57306f;
            if (th != null) {
                throw ExceptionHelper.m16589a(th);
            } else if (hasNext()) {
                this.f57305e = true;
                return this.f57303c;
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
    /* renamed from: io.reactivex.internal.operators.flowable.d$b */
    /* loaded from: classes.dex */
    public static final class C18068b<T> extends AbstractC18580b<C18589y<T>> {

        /* renamed from: b */
        private final BlockingQueue<C18589y<T>> f57309b = new ArrayBlockingQueue(1);

        /* renamed from: a */
        final AtomicInteger f57308a = new AtomicInteger();

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
        }

        C18068b() {
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            C17793a.m17090a(th);
        }

        /* renamed from: a */
        public void onNext(C18589y<T> yVar) {
            if (this.f57308a.getAndSet(0) == 1 || !yVar.m15533c()) {
                while (!this.f57309b.offer(yVar)) {
                    C18589y<T> poll = this.f57309b.poll();
                    if (poll != null && !poll.m15533c()) {
                        yVar = poll;
                    }
                }
            }
        }

        /* renamed from: a */
        public C18589y<T> m16823a() throws InterruptedException {
            m16821b();
            C18522c.m16572a();
            return this.f57309b.take();
        }

        /* renamed from: b */
        void m16821b() {
            this.f57308a.set(1);
        }
    }
}
