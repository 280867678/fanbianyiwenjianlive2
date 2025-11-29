package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes5.dex */
public final class c20 extends d20 implements g00 {
    public final c20 OooO0Oo;
    public final String OooO0o;
    public final Handler OooO0o0;
    public final boolean OooO0oO;
    public volatile c20 _immediate;

    /* loaded from: classes5.dex */
    public static final class OooO00o implements Runnable {
        public final /* synthetic */ AbstractC1230az OooO0o0;

        public OooO00o(AbstractC1230az azVar) {
            this.OooO0o0 = azVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooO0o0.OooO0o(c20.this, C2122zs.OooO00o);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<Throwable, C2122zs> {
        public final /* synthetic */ Runnable OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Runnable runnable) {
            super(1);
            this.OooO0o0 = runnable;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
            invoke2(th);
            return C2122zs.OooO00o;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            c20.this.OooO0o0.removeCallbacks(this.OooO0o0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c20(Handler handler, String str, boolean z) {
        super(null);
        c20 c20Var = null;
        this.OooO0o0 = handler;
        this.OooO0o = str;
        this.OooO0oO = z;
        this._immediate = z ? this : c20Var;
        c20 c20Var2 = this._immediate;
        if (c20Var2 == null) {
            c20Var2 = new c20(this.OooO0o0, this.OooO0o, true);
            this._immediate = c20Var2;
            C2122zs zsVar = C2122zs.OooO00o;
        }
        this.OooO0Oo = c20Var2;
    }

    @Override // com.google.android.exoplayer2.util.g00
    public void OooO00o(long j, AbstractC1230az<? super C2122zs> azVar) {
        OooO00o oooO00o = new OooO00o(azVar);
        this.OooO0o0.postDelayed(oooO00o, C1550jx.OooO0Oo(j, 4611686018427387903L));
        azVar.OooO0O0(new OooO0O0(oooO00o));
    }

    /* renamed from: OooOOoo */
    public c20 OooOOOo() {
        return this.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        this.OooO0o0.post(runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof c20) && ((c20) obj).OooO0o0 == this.OooO0o0;
    }

    public int hashCode() {
        return System.identityHashCode(this.OooO0o0);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public boolean isDispatchNeeded(AbstractC1582ku kuVar) {
        return !this.OooO0oO || (C1907tw.OooO00o(Looper.myLooper(), this.OooO0o0.getLooper()) ^ true);
    }

    @Override // com.google.android.exoplayer2.util.m10, com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        String OooOOo0 = OooOOo0();
        if (OooOOo0 != null) {
            return OooOOo0;
        }
        String str = this.OooO0o;
        if (str == null) {
            str = this.OooO0o0.toString();
        }
        if (!this.OooO0oO) {
            return str;
        }
        return str + ".immediate";
    }

    public /* synthetic */ c20(Handler handler, String str, int i, C1728ow owVar) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public c20(Handler handler, String str) {
        this(handler, str, false);
    }
}
