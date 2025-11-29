package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: classes3.dex */
public class o00O000o<T> {
    public static Executor OooO0o0 = Executors.newCachedThreadPool();
    public final Set<o00<T>> OooO00o;
    public final Set<o00<Throwable>> OooO0O0;
    public final Handler OooO0OO;
    @Nullable
    public volatile o00O000<T> OooO0Oo;

    /* loaded from: classes3.dex */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o00O000o.this.OooO0Oo != null) {
                o00O000 o00o000 = o00O000o.this.OooO0Oo;
                if (o00o000.OooO0O0() != null) {
                    o00O000o.this.OooO(o00o000.OooO0O0());
                } else {
                    o00O000o.this.OooO0oO(o00o000.OooO00o());
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 extends FutureTask<o00O000<T>> {
        public OooO0O0(Callable<o00O000<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    o00O000o.this.OooOO0o(get());
                } catch (InterruptedException | ExecutionException e) {
                    o00O000o.this.OooOO0o(new o00O000(e));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public o00O000o(Callable<o00O000<T>> callable) {
        this(callable, false);
    }

    public final synchronized void OooO(T t) {
        for (o00 o00Var : new ArrayList(this.OooO00o)) {
            o00Var.OooO00o(t);
        }
    }

    public synchronized o00O000o<T> OooO0o(o00<T> o00Var) {
        if (!(this.OooO0Oo == null || this.OooO0Oo.OooO0O0() == null)) {
            o00Var.OooO00o(this.OooO0Oo.OooO0O0());
        }
        this.OooO00o.add(o00Var);
        return this;
    }

    public synchronized o00O000o<T> OooO0o0(o00<Throwable> o00Var) {
        if (!(this.OooO0Oo == null || this.OooO0Oo.OooO00o() == null)) {
            o00Var.OooO00o(this.OooO0Oo.OooO00o());
        }
        this.OooO0O0.add(o00Var);
        return this;
    }

    public final synchronized void OooO0oO(Throwable th) {
        ArrayList<o00> arrayList = new ArrayList(this.OooO0O0);
        if (arrayList.isEmpty()) {
            oO0OO0O.OooO0Oo("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        for (o00 o00Var : arrayList) {
            o00Var.OooO00o(th);
        }
    }

    public final void OooO0oo() {
        this.OooO0OO.post(new OooO00o());
    }

    public synchronized o00O000o<T> OooOO0(o00<Throwable> o00Var) {
        this.OooO0O0.remove(o00Var);
        return this;
    }

    public synchronized o00O000o<T> OooOO0O(o00<T> o00Var) {
        this.OooO00o.remove(o00Var);
        return this;
    }

    public final void OooOO0o(@Nullable o00O000<T> o00o000) {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = o00o000;
            OooO0oo();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public o00O000o(Callable<o00O000<T>> callable, boolean z) {
        this.OooO00o = new LinkedHashSet(1);
        this.OooO0O0 = new LinkedHashSet(1);
        this.OooO0OO = new Handler(Looper.getMainLooper());
        this.OooO0Oo = null;
        if (z) {
            try {
                OooOO0o(callable.call());
            } catch (Throwable th) {
                OooOO0o(new o00O000<>(th));
            }
        } else {
            OooO0o0.execute(new OooO0O0(callable));
        }
    }
}
