package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.RealCall;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class Dispatcher {

    /* renamed from: c */
    public Runnable f41492c;

    /* renamed from: d */
    public ExecutorService f41493d;

    /* renamed from: a */
    public int f41490a = 64;

    /* renamed from: b */
    public int f41491b = 5;

    /* renamed from: e */
    public final Deque<RealCall.AsyncCall> f41494e = new ArrayDeque();

    /* renamed from: f */
    public final Deque<RealCall.AsyncCall> f41495f = new ArrayDeque();

    /* renamed from: g */
    public final Deque<RealCall> f41496g = new ArrayDeque();

    /* renamed from: a */
    public synchronized ExecutorService m3354a() {
        if (this.f41493d == null) {
            this.f41493d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.m3062a("OkHttp Dispatcher", false));
        }
        return this.f41493d;
    }

    /* renamed from: b */
    public final boolean m3349b() {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<RealCall.AsyncCall> it = this.f41494e.iterator();
            while (it.hasNext()) {
                RealCall.AsyncCall next = it.next();
                if (this.f41495f.size() >= this.f41490a) {
                    break;
                } else if (next.m3168c().get() < this.f41491b) {
                    it.remove();
                    next.m3168c().incrementAndGet();
                    arrayList.add(next);
                    this.f41495f.add(next);
                }
            }
            z = m3346c() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((RealCall.AsyncCall) arrayList.get(i)).m3170a(m3354a());
        }
        return z;
    }

    /* renamed from: c */
    public synchronized int m3346c() {
        return this.f41495f.size() + this.f41496g.size();
    }

    /* renamed from: a */
    public void m3351a(RealCall.AsyncCall asyncCall) {
        RealCall.AsyncCall a;
        synchronized (this) {
            this.f41494e.add(asyncCall);
            if (!asyncCall.m3167d().f41622d && (a = m3353a(asyncCall.m3166e())) != null) {
                asyncCall.m3169a(a);
            }
        }
        m3349b();
    }

    /* renamed from: a */
    public final RealCall.AsyncCall m3353a(String str) {
        for (RealCall.AsyncCall asyncCall : this.f41495f) {
            if (asyncCall.m3166e().equals(str)) {
                return asyncCall;
            }
        }
        for (RealCall.AsyncCall asyncCall2 : this.f41494e) {
            if (asyncCall2.m3166e().equals(str)) {
                return asyncCall2;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized void m3350a(RealCall realCall) {
        this.f41496g.add(realCall);
    }

    /* renamed from: b */
    public void m3348b(RealCall.AsyncCall asyncCall) {
        asyncCall.m3168c().decrementAndGet();
        m3352a(this.f41495f, asyncCall);
    }

    /* renamed from: a */
    public final <T> void m3352a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.f41492c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!m3349b() && runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: b */
    public void m3347b(RealCall realCall) {
        m3352a(this.f41496g, realCall);
    }
}
