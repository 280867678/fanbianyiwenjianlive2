package f.a.b0.e.b;

import f.a.a0.e;
import f.a.f;
import f.a.g;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;

/* compiled from: FlowableDoOnEach.java */
/* loaded from: classes2.dex */
public final class c<T> extends f.a.b0.e.b.a<T, T> {

    /* renamed from: d  reason: collision with root package name */
    public final e<? super T> f14301d;

    /* renamed from: e  reason: collision with root package name */
    public final e<? super Throwable> f14302e;

    /* renamed from: f  reason: collision with root package name */
    public final f.a.a0.a f14303f;

    /* renamed from: g  reason: collision with root package name */
    public final f.a.a0.a f14304g;

    /* compiled from: FlowableDoOnEach.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends f.a.b0.h.a<T, T> {

        /* renamed from: g  reason: collision with root package name */
        public final e<? super T> f14305g;

        /* renamed from: h  reason: collision with root package name */
        public final e<? super Throwable> f14306h;

        /* renamed from: i  reason: collision with root package name */
        public final f.a.a0.a f14307i;
        public final f.a.a0.a j;

        public a(f.a.b0.c.a<? super T> aVar, e<? super T> eVar, e<? super Throwable> eVar2, f.a.a0.a aVar2, f.a.a0.a aVar3) {
            super(aVar);
            this.f14305g = eVar;
            this.f14306h = eVar2;
            this.f14307i = aVar2;
            this.j = aVar3;
        }

        @Override // f.a.b0.c.a
        public boolean a(T t) {
            if (this.f14485e) {
                return false;
            }
            try {
                this.f14305g.accept(t);
                return this.f14482b.a(t);
            } catch (Throwable th) {
                a(th);
                return false;
            }
        }

        @Override // f.a.b0.h.a, h.b.b
        public void onComplete() {
            if (!this.f14485e) {
                try {
                    this.f14307i.run();
                    this.f14485e = true;
                    this.f14482b.onComplete();
                    try {
                        this.j.run();
                    } catch (Throwable th) {
                        f.a.z.a.b(th);
                        f.a.e0.a.b(th);
                    }
                } catch (Throwable th2) {
                    a(th2);
                }
            }
        }

        @Override // f.a.b0.h.a, h.b.b
        public void onError(Throwable th) {
            if (this.f14485e) {
                f.a.e0.a.b(th);
                return;
            }
            boolean z = true;
            this.f14485e = true;
            try {
                this.f14306h.accept(th);
            } catch (Throwable th2) {
                f.a.z.a.b(th2);
                this.f14482b.onError(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f14482b.onError(th);
            }
            try {
                this.j.run();
            } catch (Throwable th3) {
                f.a.z.a.b(th3);
                f.a.e0.a.b(th3);
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!this.f14485e) {
                if (this.f14486f != 0) {
                    this.f14482b.onNext(null);
                    return;
                }
                try {
                    this.f14305g.accept(t);
                    this.f14482b.onNext(t);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            try {
                T poll = this.f14484d.poll();
                if (poll != null) {
                    try {
                        this.f14305g.accept(poll);
                    } catch (Throwable th) {
                        try {
                            f.a.z.a.b(th);
                            this.f14306h.accept(th);
                            throw ExceptionHelper.a(th);
                        } finally {
                            this.j.run();
                        }
                    }
                } else if (this.f14486f == 1) {
                    this.f14307i.run();
                }
                return poll;
            } catch (Throwable th2) {
                f.a.z.a.b(th2);
                try {
                    this.f14306h.accept(th2);
                    throw ExceptionHelper.a(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    /* compiled from: FlowableDoOnEach.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends f.a.b0.h.b<T, T> {

        /* renamed from: g  reason: collision with root package name */
        public final e<? super T> f14308g;

        /* renamed from: h  reason: collision with root package name */
        public final e<? super Throwable> f14309h;

        /* renamed from: i  reason: collision with root package name */
        public final f.a.a0.a f14310i;
        public final f.a.a0.a j;

        public b(h.b.b<? super T> bVar, e<? super T> eVar, e<? super Throwable> eVar2, f.a.a0.a aVar, f.a.a0.a aVar2) {
            super(bVar);
            this.f14308g = eVar;
            this.f14309h = eVar2;
            this.f14310i = aVar;
            this.j = aVar2;
        }

        @Override // f.a.b0.h.b, h.b.b
        public void onComplete() {
            if (!this.f14490e) {
                try {
                    this.f14310i.run();
                    this.f14490e = true;
                    this.f14487b.onComplete();
                    try {
                        this.j.run();
                    } catch (Throwable th) {
                        f.a.z.a.b(th);
                        f.a.e0.a.b(th);
                    }
                } catch (Throwable th2) {
                    a(th2);
                }
            }
        }

        @Override // f.a.b0.h.b, h.b.b
        public void onError(Throwable th) {
            if (this.f14490e) {
                f.a.e0.a.b(th);
                return;
            }
            boolean z = true;
            this.f14490e = true;
            try {
                this.f14309h.accept(th);
            } catch (Throwable th2) {
                f.a.z.a.b(th2);
                this.f14487b.onError(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f14487b.onError(th);
            }
            try {
                this.j.run();
            } catch (Throwable th3) {
                f.a.z.a.b(th3);
                f.a.e0.a.b(th3);
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!this.f14490e) {
                if (this.f14491f != 0) {
                    this.f14487b.onNext(null);
                    return;
                }
                try {
                    this.f14308g.accept(t);
                    this.f14487b.onNext(t);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            try {
                T poll = this.f14489d.poll();
                if (poll != null) {
                    try {
                        this.f14308g.accept(poll);
                    } catch (Throwable th) {
                        try {
                            f.a.z.a.b(th);
                            this.f14309h.accept(th);
                            throw ExceptionHelper.a(th);
                        } finally {
                            this.j.run();
                        }
                    }
                } else if (this.f14491f == 1) {
                    this.f14310i.run();
                }
                return poll;
            } catch (Throwable th2) {
                f.a.z.a.b(th2);
                try {
                    this.f14309h.accept(th2);
                    throw ExceptionHelper.a(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    public c(f<T> fVar, e<? super T> eVar, e<? super Throwable> eVar2, f.a.a0.a aVar, f.a.a0.a aVar2) {
        super(fVar);
        this.f14301d = eVar;
        this.f14302e = eVar2;
        this.f14303f = aVar;
        this.f14304g = aVar2;
    }

    @Override // f.a.f
    public void b(h.b.b<? super T> bVar) {
        if (bVar instanceof f.a.b0.c.a) {
            this.f14285c.a((g) new a((f.a.b0.c.a) bVar, this.f14301d, this.f14302e, this.f14303f, this.f14304g));
        } else {
            this.f14285c.a((g) new b(bVar, this.f14301d, this.f14302e, this.f14303f, this.f14304g));
        }
    }
}
