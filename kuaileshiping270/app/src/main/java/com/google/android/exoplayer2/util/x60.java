package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b70;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class x60 {
    public static final Executor OooO0oO = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), j60.Oooo00o("OkHttp ConnectionPool", true));
    public final int OooO00o;
    public final long OooO0O0;
    public boolean OooO0o;
    public final Runnable OooO0OO = new Runnable() { // from class: com.google.android.exoplayer2.util.r60
        @Override // java.lang.Runnable
        public final void run() {
            x60.this.OooO0Oo();
        }
    };
    public final Deque<w60> OooO0Oo = new ArrayDeque();
    public final y60 OooO0o0 = new y60();

    public x60(int i, long j, TimeUnit timeUnit) {
        this.OooO00o = i;
        this.OooO0O0 = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    public long OooO00o(long j) {
        synchronized (this) {
            w60 w60Var = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (w60 w60Var2 : this.OooO0Oo) {
                if (OooO0o0(w60Var2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - w60Var2.OooOOo0;
                    if (j3 > j2) {
                        w60Var = w60Var2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.OooO0O0 && i <= this.OooO00o) {
                if (i > 0) {
                    return this.OooO0O0 - j2;
                } else if (i2 > 0) {
                    return this.OooO0O0;
                } else {
                    this.OooO0o = false;
                    return -1L;
                }
            }
            this.OooO0Oo.remove(w60Var);
            j60.OooO0oO(w60Var.OooOo00());
            return 0L;
        }
    }

    public void OooO0O0(d60 d60Var, IOException iOException) {
        if (d60Var.OooO0O0().type() != Proxy.Type.DIRECT) {
            x40 OooO00o = d60Var.OooO00o();
            OooO00o.OooO().connectFailed(OooO00o.OooOO0o().OooOooo(), d60Var.OooO0O0().address(), iOException);
        }
        this.OooO0o0.OooO0O0(d60Var);
    }

    public boolean OooO0OO(w60 w60Var) {
        if (w60Var.OooOO0O || this.OooO00o == 0) {
            this.OooO0Oo.remove(w60Var);
            return true;
        }
        notifyAll();
        return false;
    }

    public /* synthetic */ void OooO0Oo() {
        while (true) {
            long OooO00o = OooO00o(System.nanoTime());
            if (OooO00o != -1) {
                if (OooO00o > 0) {
                    long j = OooO00o / 1000000;
                    long j2 = OooO00o - (1000000 * j);
                    synchronized (this) {
                        try {
                            wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public void OooO0o(w60 w60Var) {
        if (!this.OooO0o) {
            this.OooO0o = true;
            OooO0oO.execute(this.OooO0OO);
        }
        this.OooO0Oo.add(w60Var);
    }

    public final int OooO0o0(w60 w60Var, long j) {
        List<Reference<b70>> list = w60Var.OooOOOo;
        int i = 0;
        while (i < list.size()) {
            Reference<b70> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                i80.OooOOO0().OooOo0O("A connection to " + w60Var.OooOOo().OooO00o().OooOO0o() + " was leaked. Did you forget to close a response body?", ((b70.OooO0O0) reference).OooO00o);
                list.remove(i);
                w60Var.OooOO0O = true;
                if (list.isEmpty()) {
                    w60Var.OooOOo0 = j - this.OooO0O0;
                    return 0;
                }
            }
        }
        return list.size();
    }

    public boolean OooO0oO(x40 x40Var, b70 b70Var, @Nullable List<d60> list, boolean z) {
        for (w60 w60Var : this.OooO0Oo) {
            if (!z || w60Var.OooOOOO()) {
                if (w60Var.OooOOO0(x40Var, list)) {
                    b70Var.OooO00o(w60Var);
                    return true;
                }
            }
        }
        return false;
    }
}
