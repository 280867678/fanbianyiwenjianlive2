package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscribers.AbstractC18506a;
import io.reactivex.internal.subscribers.AbstractC18507b;
import io.reactivex.p468c.AbstractC17773g;
import org.p551b.AbstractC20360c;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.flowable.w */
/* loaded from: classes3.dex */
public final class C18111w<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17773g<? super T> f57442c;

    public C18111w(AbstractC18536j<T> jVar, AbstractC17773g<? super T> gVar) {
        super(jVar);
        this.f57442c = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (cVar instanceof AbstractC17817a) {
            this.f57088b.m16385a((AbstractC18541o) new C18112a((AbstractC17817a) cVar, this.f57442c));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new C18113b(cVar, this.f57442c));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.w$b */
    /* loaded from: classes.dex */
    static final class C18113b<T> extends AbstractC18507b<T, T> {

        /* renamed from: d */
        final AbstractC17773g<? super T> f57444d;

        C18113b(AbstractC20360c<? super T> cVar, AbstractC17773g<? super T> gVar) {
            super(cVar);
            this.f57444d = gVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58918m) {
                this.f58915j.onNext(t);
                if (this.f58919n == 0) {
                    try {
                        this.f57444d.accept(t);
                    } catch (Throwable th) {
                        m16596a(th);
                    }
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16597a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll = this.f58917l.poll();
            if (poll != null) {
                this.f57444d.accept(poll);
            }
            return poll;
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.w$a */
    /* loaded from: classes.dex */
    static final class C18112a<T> extends AbstractC18506a<T, T> {

        /* renamed from: d */
        final AbstractC17773g<? super T> f57443d;

        C18112a(AbstractC17817a<? super T> aVar, AbstractC17773g<? super T> gVar) {
            super(aVar);
            this.f57443d = gVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f58910j.onNext(t);
            if (this.f58914n == 0) {
                try {
                    this.f57443d.accept(t);
                } catch (Throwable th) {
                    m16600a(th);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            boolean tryOnNext = this.f58910j.tryOnNext(t);
            try {
                this.f57443d.accept(t);
            } catch (Throwable th) {
                m16600a(th);
            }
            return tryOnNext;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16601a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll = this.f58912l.poll();
            if (poll != null) {
                this.f57443d.accept(poll);
            }
            return poll;
        }
    }
}
