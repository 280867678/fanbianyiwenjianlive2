package com.google.android.exoplayer2.util;

import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public final class oOO0O0<T> {
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final Executor OooO00o;
    public final DiffUtil.ItemCallback<T> OooO0O0;

    /* loaded from: classes3.dex */
    public static final class OooO00o<T> {
        public static final Object OooO0Oo = new Object();
        public static Executor OooO0o0;
        public Executor OooO00o;
        public Executor OooO0O0;
        public final DiffUtil.ItemCallback<T> OooO0OO;

        public OooO00o(DiffUtil.ItemCallback<T> itemCallback) {
            C1907tw.OooO0o(itemCallback, "mDiffCallback");
            this.OooO0OO = itemCallback;
        }

        public final oOO0O0<T> OooO00o() {
            if (this.OooO0O0 == null) {
                synchronized (OooO0Oo) {
                    if (OooO0o0 == null) {
                        OooO0o0 = Executors.newFixedThreadPool(2);
                    }
                    C2122zs zsVar = C2122zs.OooO00o;
                }
                this.OooO0O0 = OooO0o0;
            }
            Executor executor = this.OooO00o;
            Executor executor2 = this.OooO0O0;
            if (executor2 != null) {
                return new oOO0O0<>(executor, executor2, this.OooO0OO);
            }
            C1907tw.OooOOO();
            throw null;
        }
    }

    public oOO0O0(Executor executor, Executor executor2, DiffUtil.ItemCallback<T> itemCallback) {
        C1907tw.OooO0o(executor2, "backgroundThreadExecutor");
        C1907tw.OooO0o(itemCallback, "diffCallback");
        this.OooO00o = executor;
        this.OooO0O0 = itemCallback;
    }

    public final DiffUtil.ItemCallback<T> OooO00o() {
        return this.OooO0O0;
    }

    public final Executor OooO0O0() {
        return this.OooO00o;
    }
}
