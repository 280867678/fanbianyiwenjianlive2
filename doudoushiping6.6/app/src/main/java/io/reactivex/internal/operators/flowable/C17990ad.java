package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.subscribers.AbstractC18506a;
import io.reactivex.internal.subscribers.AbstractC18507b;
import io.reactivex.p468c.AbstractC17784r;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ad */
/* loaded from: classes3.dex */
public final class C17990ad<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17784r<? super T> f57100c;

    public C17990ad(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        super(jVar);
        this.f57100c = rVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (cVar instanceof AbstractC17817a) {
            this.f57088b.m16385a((AbstractC18541o) new C17991a((AbstractC17817a) cVar, this.f57100c));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new C17992b(cVar, this.f57100c));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ad$b */
    /* loaded from: classes.dex */
    static final class C17992b<T> extends AbstractC18507b<T, T> implements AbstractC17817a<T> {

        /* renamed from: d */
        final AbstractC17784r<? super T> f57102d;

        C17992b(AbstractC20360c<? super T> cVar, AbstractC17784r<? super T> rVar) {
            super(cVar);
            this.f57102d = rVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t)) {
                this.f58916k.request(1L);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (this.f58918m) {
                return false;
            }
            if (this.f58919n != 0) {
                this.f58915j.onNext(null);
                return true;
            }
            try {
                boolean test = this.f57102d.test(t);
                if (test) {
                    this.f58915j.onNext(t);
                }
                return test;
            } catch (Throwable th) {
                m16596a(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16597a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            AbstractC17828l<T> lVar = this.f58917l;
            AbstractC17784r<? super T> rVar = this.f57102d;
            while (true) {
                T poll = lVar.poll();
                if (poll == null) {
                    return null;
                }
                if (rVar.test(poll)) {
                    return poll;
                }
                if (this.f58919n == 2) {
                    lVar.request(1L);
                }
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ad$a */
    /* loaded from: classes.dex */
    static final class C17991a<T> extends AbstractC18506a<T, T> {

        /* renamed from: d */
        final AbstractC17784r<? super T> f57101d;

        C17991a(AbstractC17817a<? super T> aVar, AbstractC17784r<? super T> rVar) {
            super(aVar);
            this.f57101d = rVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t)) {
                this.f58911k.request(1L);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (this.f58913m) {
                return false;
            }
            if (this.f58914n != 0) {
                return this.f58910j.tryOnNext(null);
            }
            try {
                return this.f57101d.test(t) && this.f58910j.tryOnNext(t);
            } catch (Throwable th) {
                m16600a(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16601a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            AbstractC17828l<T> lVar = this.f58912l;
            AbstractC17784r<? super T> rVar = this.f57101d;
            while (true) {
                T poll = lVar.poll();
                if (poll == null) {
                    return null;
                }
                if (rVar.test(poll)) {
                    return poll;
                }
                if (this.f58914n == 2) {
                    lVar.request(1L);
                }
            }
        }
    }
}
