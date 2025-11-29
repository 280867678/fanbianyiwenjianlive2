package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class g40 extends e40 {
    public final Runnable OooO0o;

    public g40(Runnable runnable, long j, f40 f40Var) {
        super(j, f40Var);
        this.OooO0o = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.OooO0o.run();
        } finally {
            this.OooO0o0.OooO0O0();
        }
    }

    public String toString() {
        return "Task[" + d00.OooO00o(this.OooO0o) + '@' + d00.OooO0O0(this.OooO0o) + ", " + this.OooO0Oo + ", " + this.OooO0o0 + ']';
    }
}
