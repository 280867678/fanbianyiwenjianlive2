package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscribers.AbstractC18506a;
import io.reactivex.internal.subscribers.AbstractC18507b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.x */
/* loaded from: classes3.dex */
public final class C18114x<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17773g<? super T> f57445c;

    /* renamed from: d */
    final AbstractC17773g<? super Throwable> f57446d;

    /* renamed from: e */
    final AbstractC17767a f57447e;

    /* renamed from: f */
    final AbstractC17767a f57448f;

    public C18114x(AbstractC18536j<T> jVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2) {
        super(jVar);
        this.f57445c = gVar;
        this.f57446d = gVar2;
        this.f57447e = aVar;
        this.f57448f = aVar2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (cVar instanceof AbstractC17817a) {
            this.f57088b.m16385a((AbstractC18541o) new C18115a((AbstractC17817a) cVar, this.f57445c, this.f57446d, this.f57447e, this.f57448f));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new C18116b(cVar, this.f57445c, this.f57446d, this.f57447e, this.f57448f));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.x$b */
    /* loaded from: classes.dex */
    static final class C18116b<T> extends AbstractC18507b<T, T> {

        /* renamed from: d */
        final AbstractC17773g<? super T> f57453d;

        /* renamed from: g */
        final AbstractC17773g<? super Throwable> f57454g;

        /* renamed from: h */
        final AbstractC17767a f57455h;

        /* renamed from: i */
        final AbstractC17767a f57456i;

        C18116b(AbstractC20360c<? super T> cVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2) {
            super(cVar);
            this.f57453d = gVar;
            this.f57454g = gVar2;
            this.f57455h = aVar;
            this.f57456i = aVar2;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58918m) {
                if (this.f58919n != 0) {
                    this.f58915j.onNext(null);
                    return;
                }
                try {
                    this.f57453d.accept(t);
                    this.f58915j.onNext(t);
                } catch (Throwable th) {
                    m16596a(th);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18507b, org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58918m) {
                C17793a.m17090a(th);
                return;
            }
            boolean z = true;
            this.f58918m = true;
            try {
                this.f57454g.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f58915j.onError(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f58915j.onError(th);
            }
            try {
                this.f57456i.run();
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                C17793a.m17090a(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18507b, org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58918m) {
                try {
                    this.f57455h.run();
                    this.f58918m = true;
                    this.f58915j.onComplete();
                    try {
                        this.f57456i.run();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        C17793a.m17090a(th);
                    }
                } catch (Throwable th2) {
                    m16596a(th2);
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
            try {
                T poll = this.f58917l.poll();
                if (poll != null) {
                    try {
                        this.f57453d.accept(poll);
                    } catch (Throwable th) {
                        try {
                            C17797a.m17024b(th);
                            this.f57454g.accept(th);
                            throw ExceptionHelper.m16585c(th);
                        } finally {
                            this.f57456i.run();
                        }
                    }
                } else if (this.f58919n == 1) {
                    this.f57455h.run();
                }
                return poll;
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                try {
                    this.f57454g.accept(th2);
                    throw ExceptionHelper.m16585c(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.x$a */
    /* loaded from: classes.dex */
    static final class C18115a<T> extends AbstractC18506a<T, T> {

        /* renamed from: d */
        final AbstractC17773g<? super T> f57449d;

        /* renamed from: g */
        final AbstractC17773g<? super Throwable> f57450g;

        /* renamed from: h */
        final AbstractC17767a f57451h;

        /* renamed from: i */
        final AbstractC17767a f57452i;

        C18115a(AbstractC17817a<? super T> aVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar2, AbstractC17767a aVar3) {
            super(aVar);
            this.f57449d = gVar;
            this.f57450g = gVar2;
            this.f57451h = aVar2;
            this.f57452i = aVar3;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58913m) {
                if (this.f58914n != 0) {
                    this.f58910j.onNext(null);
                    return;
                }
                try {
                    this.f57449d.accept(t);
                    this.f58910j.onNext(t);
                } catch (Throwable th) {
                    m16600a(th);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (this.f58913m) {
                return false;
            }
            try {
                this.f57449d.accept(t);
                return this.f58910j.tryOnNext(t);
            } catch (Throwable th) {
                m16600a(th);
                return false;
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18506a, org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58913m) {
                C17793a.m17090a(th);
                return;
            }
            boolean z = true;
            this.f58913m = true;
            try {
                this.f57450g.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f58910j.onError(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f58910j.onError(th);
            }
            try {
                this.f57452i.run();
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                C17793a.m17090a(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18506a, org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58913m) {
                try {
                    this.f57451h.run();
                    this.f58913m = true;
                    this.f58910j.onComplete();
                    try {
                        this.f57452i.run();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        C17793a.m17090a(th);
                    }
                } catch (Throwable th2) {
                    m16600a(th2);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16601a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            try {
                T poll = this.f58912l.poll();
                if (poll != null) {
                    try {
                        this.f57449d.accept(poll);
                    } catch (Throwable th) {
                        try {
                            C17797a.m17024b(th);
                            this.f57450g.accept(th);
                            throw ExceptionHelper.m16585c(th);
                        } finally {
                            this.f57452i.run();
                        }
                    }
                } else if (this.f58914n == 1) {
                    this.f57451h.run();
                }
                return poll;
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                try {
                    this.f57450g.accept(th2);
                    throw ExceptionHelper.m16585c(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }
    }
}
