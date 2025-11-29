package io.reactivex.internal.util;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.p468c.AbstractC17771e;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.util.n */
/* loaded from: classes.dex */
public final class C18533n {

    /* renamed from: a */
    static final long f59009a = Long.MIN_VALUE;

    /* renamed from: b */
    static final long f59010b = Long.MAX_VALUE;

    private C18533n() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, U> void m16525a(AbstractC17830n<T> nVar, AbstractC20360c<? super U> cVar, boolean z, AbstractC17789b bVar, AbstractC18532m<T, U> mVar) {
        int i = 1;
        while (true) {
            boolean d = mVar.mo16533d();
            T poll = nVar.poll();
            boolean z2 = poll == null;
            if (m16521a(d, z2, cVar, z, nVar, mVar)) {
                if (bVar != null) {
                    bVar.dispose();
                    return;
                }
                return;
            } else if (z2) {
                i = mVar.mo16537a(-i);
                if (i == 0) {
                    return;
                }
            } else {
                long h = mVar.mo16530h();
                if (h == 0) {
                    nVar.clear();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    cVar.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                } else if (mVar.mo16535a(cVar, poll) && h != Long.MAX_VALUE) {
                    mVar.mo16536a(1L);
                }
            }
        }
    }

    /* renamed from: a */
    public static <T, U> boolean m16521a(boolean z, boolean z2, AbstractC20360c<?> cVar, boolean z3, AbstractC17831o<?> oVar, AbstractC18532m<T, U> mVar) {
        if (mVar.mo16534c()) {
            oVar.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable g = mVar.mo16531g();
                if (g != null) {
                    oVar.clear();
                    cVar.onError(g);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    cVar.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable g2 = mVar.mo16531g();
                if (g2 != null) {
                    cVar.onError(g2);
                } else {
                    cVar.onComplete();
                }
                return true;
            }
        }
    }

    /* renamed from: a */
    public static <T, U> void m16526a(AbstractC17830n<T> nVar, AbstractC17742ag<? super U> agVar, boolean z, AbstractC17789b bVar, AbstractC18529j<T, U> jVar) {
        int i = 1;
        while (!m16522a(jVar.mo16549b(), nVar.isEmpty(), agVar, z, nVar, bVar, jVar)) {
            while (true) {
                boolean b = jVar.mo16549b();
                T poll = nVar.poll();
                boolean z2 = poll == null;
                if (!m16522a(b, z2, agVar, z, nVar, bVar, jVar)) {
                    if (z2) {
                        i = jVar.mo16551a(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        jVar.mo16550a(agVar, poll);
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static <T, U> boolean m16522a(boolean z, boolean z2, AbstractC17742ag<?> agVar, boolean z3, AbstractC17831o<?> oVar, AbstractC17789b bVar, AbstractC18529j<T, U> jVar) {
        if (jVar.mo16552a()) {
            oVar.clear();
            bVar.dispose();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable e = jVar.mo16547e();
                if (e != null) {
                    oVar.clear();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    agVar.onError(e);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    agVar.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                if (bVar != null) {
                    bVar.dispose();
                }
                Throwable e2 = jVar.mo16547e();
                if (e2 != null) {
                    agVar.onError(e2);
                } else {
                    agVar.onComplete();
                }
                return true;
            }
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17831o<T> m16529a(int i) {
        if (i < 0) {
            return new C18470a(-i);
        }
        return new SpscArrayQueue(i);
    }

    /* renamed from: a */
    public static void m16523a(AbstractC20361d dVar, int i) {
        dVar.request(i < 0 ? Long.MAX_VALUE : i);
    }

    /* renamed from: a */
    public static <T> boolean m16528a(long j, AbstractC20360c<? super T> cVar, Queue<T> queue, AtomicLong atomicLong, AbstractC17771e eVar) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, C18521b.m16578a(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
        if (j2 != Long.MIN_VALUE) {
            return false;
        }
        m16520b(j | Long.MIN_VALUE, cVar, queue, atomicLong, eVar);
        return true;
    }

    /* renamed from: a */
    static boolean m16527a(AbstractC17771e eVar) {
        try {
            return eVar.getAsBoolean();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            return true;
        }
    }

    /* renamed from: b */
    static <T> boolean m16520b(long j, AbstractC20360c<? super T> cVar, Queue<T> queue, AtomicLong atomicLong, AbstractC17771e eVar) {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                if (m16527a(eVar)) {
                    return true;
                }
                Object obj = (T) queue.poll();
                if (obj == null) {
                    cVar.onComplete();
                    return true;
                }
                cVar.onNext(obj);
                j2++;
            } else if (m16527a(eVar)) {
                return true;
            } else {
                if (queue.isEmpty()) {
                    cVar.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long addAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & addAndGet) == 0) {
                        return false;
                    }
                    j2 = addAndGet & Long.MIN_VALUE;
                    j = addAndGet;
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: a */
    public static <T> void m16524a(AbstractC20360c<? super T> cVar, Queue<T> queue, AtomicLong atomicLong, AbstractC17771e eVar) {
        long j;
        long j2;
        if (queue.isEmpty()) {
            cVar.onComplete();
        } else if (!m16520b(atomicLong.get(), cVar, queue, atomicLong, eVar)) {
            do {
                j = atomicLong.get();
                if ((j & Long.MIN_VALUE) == 0) {
                    j2 = j | Long.MIN_VALUE;
                } else {
                    return;
                }
            } while (!atomicLong.compareAndSet(j, j2));
            if (j != 0) {
                m16520b(j2, cVar, queue, atomicLong, eVar);
            }
        }
    }
}
