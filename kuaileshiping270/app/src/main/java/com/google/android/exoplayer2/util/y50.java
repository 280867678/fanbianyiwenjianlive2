package com.google.android.exoplayer2.util;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public final class y50 implements c50 {
    public final w50 OooO0Oo;
    public final z50 OooO0o;
    public b70 OooO0o0;
    public final boolean OooO0oO;
    public boolean OooO0oo;

    /* loaded from: classes5.dex */
    public final class OooO00o extends i60 {
        public volatile AtomicInteger OooO0o = new AtomicInteger(0);
        public final d50 OooO0o0;

        public OooO00o(d50 d50Var) {
            super("OkHttp %s", y50.this.OooOO0());
            this.OooO0o0 = d50Var;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            boolean z;
            IOException e;
            Throwable th;
            y50.this.OooO0o0.OooOOOo();
            try {
                try {
                    z = true;
                    try {
                        this.OooO0o0.onResponse(y50.this, y50.this.OooO0oo());
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                            i80 OooOOO0 = i80.OooOOO0();
                            OooOOO0.OooOo0(4, "Callback failure for " + y50.this.OooOO0O(), e);
                        } else {
                            this.OooO0o0.onFailure(y50.this, e);
                        }
                        y50.this.OooO0Oo.OooOOO().OooO0o0(this);
                    } catch (Throwable th2) {
                        th = th2;
                        y50.this.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.addSuppressed(th);
                            this.OooO0o0.onFailure(y50.this, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    y50.this.OooO0Oo.OooOOO().OooO0o0(this);
                    throw th3;
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
            y50.this.OooO0Oo.OooOOO().OooO0o0(this);
        }

        public AtomicInteger OooOO0o() {
            return this.OooO0o;
        }

        public y50 OooOOO() {
            return y50.this;
        }

        public void OooOOO0(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    y50.this.OooO0o0.OooOO0o(interruptedIOException);
                    this.OooO0o0.onFailure(y50.this, interruptedIOException);
                    y50.this.OooO0Oo.OooOOO().OooO0o0(this);
                }
            } catch (Throwable th) {
                y50.this.OooO0Oo.OooOOO().OooO0o0(this);
                throw th;
            }
        }

        public String OooOOOO() {
            return y50.this.OooO0o.OooOO0().OooOOO0();
        }

        public void OooOOOo(OooO00o oooO00o) {
            this.OooO0o = oooO00o.OooO0o;
        }
    }

    public y50(w50 w50Var, z50 z50Var, boolean z) {
        this.OooO0Oo = w50Var;
        this.OooO0o = z50Var;
        this.OooO0oO = z;
    }

    public static y50 OooO(w50 w50Var, z50 z50Var, boolean z) {
        y50 y50Var = new y50(w50Var, z50Var, z);
        y50Var.OooO0o0 = new b70(w50Var, y50Var);
        return y50Var;
    }

    @Override // com.google.android.exoplayer2.util.c50
    public z50 OooO00o() {
        return this.OooO0o;
    }

    @Override // com.google.android.exoplayer2.util.c50
    public boolean OooO0O0() {
        return this.OooO0o0.OooO();
    }

    @Override // com.google.android.exoplayer2.util.c50
    public void OooO0OO(d50 d50Var) {
        synchronized (this) {
            if (!this.OooO0oo) {
                this.OooO0oo = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.OooO0o0.OooO0O0();
        this.OooO0Oo.OooOOO().OooO00o(new OooO00o(d50Var));
    }

    /* renamed from: OooO0oO */
    public y50 clone() {
        return OooO(this.OooO0Oo, this.OooO0o, this.OooO0oO);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.util.b60 OooO0oo() throws java.io.IOException {
        /*
            r11 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.android.exoplayer2.util.w50 r0 = r11.OooO0Oo
            java.util.List r0 = r0.OooOo00()
            r1.addAll(r0)
            com.google.android.exoplayer2.util.l70 r0 = new com.google.android.exoplayer2.util.l70
            com.google.android.exoplayer2.util.w50 r2 = r11.OooO0Oo
            r0.<init>(r2)
            r1.add(r0)
            com.google.android.exoplayer2.util.c70 r0 = new com.google.android.exoplayer2.util.c70
            com.google.android.exoplayer2.util.w50 r2 = r11.OooO0Oo
            com.google.android.exoplayer2.util.k50 r2 = r2.OooOOO0()
            r0.<init>(r2)
            r1.add(r0)
            com.google.android.exoplayer2.util.l60 r0 = new com.google.android.exoplayer2.util.l60
            com.google.android.exoplayer2.util.w50 r2 = r11.OooO0Oo
            com.google.android.exoplayer2.util.q60 r2 = r2.OooOo0()
            r0.<init>(r2)
            r1.add(r0)
            com.google.android.exoplayer2.util.s60 r0 = new com.google.android.exoplayer2.util.s60
            com.google.android.exoplayer2.util.w50 r2 = r11.OooO0Oo
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r11.OooO0oO
            if (r0 != 0) goto L4b
            com.google.android.exoplayer2.util.w50 r0 = r11.OooO0Oo
            java.util.List r0 = r0.OooOo0O()
            r1.addAll(r0)
        L4b:
            com.google.android.exoplayer2.util.d70 r0 = new com.google.android.exoplayer2.util.d70
            boolean r2 = r11.OooO0oO
            r0.<init>(r2)
            r1.add(r0)
            com.google.android.exoplayer2.util.i70 r10 = new com.google.android.exoplayer2.util.i70
            com.google.android.exoplayer2.util.b70 r2 = r11.OooO0o0
            r3 = 0
            r4 = 0
            com.google.android.exoplayer2.util.z50 r5 = r11.OooO0o
            com.google.android.exoplayer2.util.w50 r0 = r11.OooO0Oo
            int r7 = r0.OooOO0()
            com.google.android.exoplayer2.util.w50 r0 = r11.OooO0Oo
            int r8 = r0.OooOoo()
            com.google.android.exoplayer2.util.w50 r0 = r11.OooO0Oo
            int r9 = r0.Oooo00O()
            r0 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 0
            r1 = 0
            com.google.android.exoplayer2.util.z50 r2 = r11.OooO0o     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            com.google.android.exoplayer2.util.b60 r2 = r10.OooO0o0(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            com.google.android.exoplayer2.util.b70 r3 = r11.OooO0o0     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            boolean r3 = r3.OooO()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            if (r3 != 0) goto L8a
            com.google.android.exoplayer2.util.b70 r0 = r11.OooO0o0
            r0.OooOO0o(r1)
            return r2
        L8a:
            com.google.android.exoplayer2.util.j60.OooO0o(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            throw r2     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
        L95:
            r2 = move-exception
            goto La3
        L97:
            r0 = move-exception
            r2 = 1
            com.google.android.exoplayer2.util.b70 r3 = r11.OooO0o0     // Catch: java.lang.Throwable -> La0
            java.io.IOException r0 = r3.OooOO0o(r0)     // Catch: java.lang.Throwable -> La0
            throw r0     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            r2 = r0
            r0 = 1
        La3:
            if (r0 != 0) goto Laa
            com.google.android.exoplayer2.util.b70 r0 = r11.OooO0o0
            r0.OooOO0o(r1)
        Laa:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.y50.OooO0oo():com.google.android.exoplayer2.util.b60");
    }

    public String OooOO0() {
        return this.OooO0o.OooOO0().OooOoo0();
    }

    public String OooOO0O() {
        StringBuilder sb = new StringBuilder();
        sb.append(OooO0O0() ? "canceled " : "");
        sb.append(this.OooO0oO ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(OooOO0());
        return sb.toString();
    }

    @Override // com.google.android.exoplayer2.util.c50
    public void cancel() {
        this.OooO0o0.OooO0Oo();
    }
}
