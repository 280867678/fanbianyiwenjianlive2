package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscribers.AbstractC18506a;
import io.reactivex.internal.subscribers.AbstractC18507b;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.v */
/* loaded from: classes3.dex */
public final class C18108v<T, K> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super T, K> f57432c;

    /* renamed from: d */
    final AbstractC17770d<? super K, ? super K> f57433d;

    public C18108v(AbstractC18536j<T> jVar, AbstractC17774h<? super T, K> hVar, AbstractC17770d<? super K, ? super K> dVar) {
        super(jVar);
        this.f57432c = hVar;
        this.f57433d = dVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (cVar instanceof AbstractC17817a) {
            this.f57088b.m16385a((AbstractC18541o) new C18109a((AbstractC17817a) cVar, this.f57432c, this.f57433d));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new C18110b(cVar, this.f57432c, this.f57433d));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.v$b */
    /* loaded from: classes.dex */
    static final class C18110b<T, K> extends AbstractC18507b<T, T> implements AbstractC17817a<T> {

        /* renamed from: d */
        final AbstractC17774h<? super T, K> f57438d;

        /* renamed from: g */
        final AbstractC17770d<? super K, ? super K> f57439g;

        /* renamed from: h */
        K f57440h;

        /* renamed from: i */
        boolean f57441i;

        C18110b(AbstractC20360c<? super T> cVar, AbstractC17774h<? super T, K> hVar, AbstractC17770d<? super K, ? super K> dVar) {
            super(cVar);
            this.f57438d = hVar;
            this.f57439g = dVar;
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
                this.f58915j.onNext(t);
                return true;
            }
            try {
                K apply = this.f57438d.apply(t);
                if (this.f57441i) {
                    boolean a = this.f57439g.mo16929a((K) this.f57440h, apply);
                    this.f57440h = apply;
                    if (a) {
                        return false;
                    }
                } else {
                    this.f57441i = true;
                    this.f57440h = apply;
                }
                this.f58915j.onNext(t);
                return true;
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
            while (true) {
                T poll = this.f58917l.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f57438d.apply(poll);
                if (!this.f57441i) {
                    this.f57441i = true;
                    this.f57440h = apply;
                    return poll;
                } else if (!this.f57439g.mo16929a((K) this.f57440h, apply)) {
                    this.f57440h = apply;
                    return poll;
                } else {
                    this.f57440h = apply;
                    if (this.f58919n != 1) {
                        this.f58916k.request(1L);
                    }
                }
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.v$a */
    /* loaded from: classes.dex */
    static final class C18109a<T, K> extends AbstractC18506a<T, T> {

        /* renamed from: d */
        final AbstractC17774h<? super T, K> f57434d;

        /* renamed from: g */
        final AbstractC17770d<? super K, ? super K> f57435g;

        /* renamed from: h */
        K f57436h;

        /* renamed from: i */
        boolean f57437i;

        C18109a(AbstractC17817a<? super T> aVar, AbstractC17774h<? super T, K> hVar, AbstractC17770d<? super K, ? super K> dVar) {
            super(aVar);
            this.f57434d = hVar;
            this.f57435g = dVar;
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
                return this.f58910j.tryOnNext(t);
            }
            try {
                K apply = this.f57434d.apply(t);
                if (this.f57437i) {
                    boolean a = this.f57435g.mo16929a((K) this.f57436h, apply);
                    this.f57436h = apply;
                    if (a) {
                        return false;
                    }
                } else {
                    this.f57437i = true;
                    this.f57436h = apply;
                }
                this.f58910j.onNext(t);
                return true;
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
            while (true) {
                T poll = this.f58912l.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f57434d.apply(poll);
                if (!this.f57437i) {
                    this.f57437i = true;
                    this.f57436h = apply;
                    return poll;
                } else if (!this.f57435g.mo16929a((K) this.f57436h, apply)) {
                    this.f57436h = apply;
                    return poll;
                } else {
                    this.f57436h = apply;
                    if (this.f58914n != 1) {
                        this.f58911k.request(1L);
                    }
                }
            }
        }
    }
}
