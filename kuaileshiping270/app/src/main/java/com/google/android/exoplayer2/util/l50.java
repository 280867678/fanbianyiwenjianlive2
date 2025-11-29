package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.y50;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class l50 {
    @Nullable
    public Runnable OooO0OO;
    @Nullable
    public ExecutorService OooO0Oo;
    public int OooO00o = 64;
    public int OooO0O0 = 5;
    public final Deque<y50.OooO00o> OooO0o0 = new ArrayDeque();
    public final Deque<y50.OooO00o> OooO0o = new ArrayDeque();
    public final Deque<y50> OooO0oO = new ArrayDeque();

    public void OooO00o(y50.OooO00o oooO00o) {
        y50.OooO00o OooO0OO;
        synchronized (this) {
            this.OooO0o0.add(oooO00o);
            if (!oooO00o.OooOOO().OooO0oO && (OooO0OO = OooO0OO(oooO00o.OooOOOO())) != null) {
                oooO00o.OooOOOo(OooO0OO);
            }
        }
        OooO0o();
    }

    public synchronized ExecutorService OooO0O0() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), j60.Oooo00o("OkHttp Dispatcher", false));
        }
        return this.OooO0Oo;
    }

    @Nullable
    public final y50.OooO00o OooO0OO(String str) {
        for (y50.OooO00o oooO00o : this.OooO0o) {
            if (oooO00o.OooOOOO().equals(str)) {
                return oooO00o;
            }
        }
        for (y50.OooO00o oooO00o2 : this.OooO0o0) {
            if (oooO00o2.OooOOOO().equals(str)) {
                return oooO00o2;
            }
        }
        return null;
    }

    public final <T> void OooO0Oo(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.OooO0OO;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!OooO0o() && runnable != null) {
            runnable.run();
        }
    }

    public final boolean OooO0o() {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<y50.OooO00o> it = this.OooO0o0.iterator();
            while (it.hasNext()) {
                y50.OooO00o next = it.next();
                if (this.OooO0o.size() >= this.OooO00o) {
                    break;
                } else if (next.OooOO0o().get() < this.OooO0O0) {
                    it.remove();
                    next.OooOO0o().incrementAndGet();
                    arrayList.add(next);
                    this.OooO0o.add(next);
                }
            }
            z = OooO0oO() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((y50.OooO00o) arrayList.get(i)).OooOOO0(OooO0O0());
        }
        return z;
    }

    public void OooO0o0(y50.OooO00o oooO00o) {
        oooO00o.OooOO0o().decrementAndGet();
        OooO0Oo(this.OooO0o, oooO00o);
    }

    public synchronized int OooO0oO() {
        return this.OooO0o.size() + this.OooO0oO.size();
    }
}
