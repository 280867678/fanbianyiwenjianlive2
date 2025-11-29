package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.t50;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okio.AsyncTimeout;

/* loaded from: classes5.dex */
public final class b70 {
    public w60 OooO;
    public final w50 OooO00o;
    public final x60 OooO0O0;
    public final c50 OooO0OO;
    public final o50 OooO0Oo;
    @Nullable
    public Object OooO0o;
    public final AsyncTimeout OooO0o0 = new OooO00o();
    public z50 OooO0oO;
    public v60 OooO0oo;
    @Nullable
    public u60 OooOO0;
    public boolean OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public boolean OooOOOO;

    /* loaded from: classes5.dex */
    public class OooO00o extends AsyncTimeout {
        public OooO00o() {
        }

        @Override // okio.AsyncTimeout
        public void timedOut() {
            b70.this.OooO0Oo();
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends WeakReference<b70> {
        public final Object OooO00o;

        public OooO0O0(b70 b70Var, Object obj) {
            super(b70Var);
            this.OooO00o = obj;
        }
    }

    public b70(w50 w50Var, c50 c50Var) {
        this.OooO00o = w50Var;
        this.OooO0O0 = h60.OooO00o.OooO0oo(w50Var.OooOO0O());
        this.OooO0OO = c50Var;
        this.OooO0Oo = w50Var.OooOOOo().OooO00o(c50Var);
        this.OooO0o0.timeout(w50Var.OooO0oo(), TimeUnit.MILLISECONDS);
    }

    public boolean OooO() {
        boolean z;
        synchronized (this.OooO0O0) {
            z = this.OooOOO0;
        }
        return z;
    }

    public void OooO00o(w60 w60Var) {
        if (this.OooO == null) {
            this.OooO = w60Var;
            w60Var.OooOOOo.add(new OooO0O0(this, this.OooO0o));
            return;
        }
        throw new IllegalStateException();
    }

    public void OooO0O0() {
        this.OooO0o = i80.OooOOO0().OooOOo0("response.body().close()");
        this.OooO0Oo.OooO0OO(this.OooO0OO);
    }

    public boolean OooO0OO() {
        return this.OooO0oo.OooO0o() && this.OooO0oo.OooO0o0();
    }

    public void OooO0Oo() {
        u60 u60Var;
        w60 w60Var;
        synchronized (this.OooO0O0) {
            this.OooOOO0 = true;
            u60Var = this.OooOO0;
            if (this.OooO0oo == null || this.OooO0oo.OooO00o() == null) {
                w60Var = this.OooO;
            } else {
                w60Var = this.OooO0oo.OooO00o();
            }
        }
        if (u60Var != null) {
            u60Var.OooO0O0();
        } else if (w60Var != null) {
            w60Var.OooO0Oo();
        }
    }

    public void OooO0o() {
        synchronized (this.OooO0O0) {
            if (!this.OooOOOO) {
                this.OooOO0 = null;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public final x40 OooO0o0(s50 s50Var) {
        e50 e50Var;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (s50Var.OooOOO()) {
            sSLSocketFactory = this.OooO00o.Oooo000();
            hostnameVerifier = this.OooO00o.OooOOoo();
            e50Var = this.OooO00o.OooO();
        } else {
            hostnameVerifier = null;
            e50Var = null;
        }
        return new x40(s50Var.OooOOO0(), s50Var.OooOoO0(), this.OooO00o.OooOOOO(), this.OooO00o.OooOooo(), sSLSocketFactory, hostnameVerifier, e50Var, this.OooO00o.OooOoOO(), this.OooO00o.OooOoO(), this.OooO00o.OooOoO0(), this.OooO00o.OooOO0o(), this.OooO00o.OooOoo0());
    }

    @Nullable
    public IOException OooO0oO(u60 u60Var, boolean z, boolean z2, @Nullable IOException iOException) {
        boolean z3;
        synchronized (this.OooO0O0) {
            if (u60Var != this.OooOO0) {
                return iOException;
            }
            boolean z4 = true;
            if (z) {
                z3 = !this.OooOO0O;
                this.OooOO0O = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!this.OooOO0o) {
                    z3 = true;
                }
                this.OooOO0o = true;
            }
            if (!this.OooOO0O || !this.OooOO0o || !z3) {
                z4 = false;
            } else {
                this.OooOO0.OooO0OO().OooOOO0++;
                this.OooOO0 = null;
            }
            return z4 ? OooOO0(iOException, false) : iOException;
        }
    }

    public boolean OooO0oo() {
        boolean z;
        synchronized (this.OooO0O0) {
            z = this.OooOO0 != null;
        }
        return z;
    }

    @Nullable
    public final IOException OooOO0(@Nullable IOException iOException, boolean z) {
        w60 w60Var;
        Socket OooOOO;
        boolean z2;
        boolean z3;
        synchronized (this.OooO0O0) {
            if (z) {
                if (this.OooOO0 != null) {
                    throw new IllegalStateException("cannot release connection while it is in use");
                }
            }
            w60Var = this.OooO;
            OooOOO = (this.OooO == null || this.OooOO0 != null || (!z && !this.OooOOOO)) ? null : OooOOO();
            if (this.OooO != null) {
                w60Var = null;
            }
            z2 = true;
            z3 = this.OooOOOO && this.OooOO0 == null;
        }
        j60.OooO0oO(OooOOO);
        if (w60Var != null) {
            this.OooO0Oo.OooO0oo(this.OooO0OO, w60Var);
        }
        if (z3) {
            if (iOException == null) {
                z2 = false;
            }
            iOException = OooOOo0(iOException);
            if (z2) {
                this.OooO0Oo.OooO0O0(this.OooO0OO, iOException);
            } else {
                this.OooO0Oo.OooO00o(this.OooO0OO);
            }
        }
        return iOException;
    }

    public u60 OooOO0O(t50.OooO00o oooO00o, boolean z) {
        synchronized (this.OooO0O0) {
            if (this.OooOOOO) {
                throw new IllegalStateException("released");
            } else if (this.OooOO0 != null) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        u60 u60Var = new u60(this, this.OooO0OO, this.OooO0Oo, this.OooO0oo, this.OooO0oo.OooO0O0(this.OooO00o, oooO00o, z));
        synchronized (this.OooO0O0) {
            this.OooOO0 = u60Var;
            this.OooOO0O = false;
            this.OooOO0o = false;
        }
        return u60Var;
    }

    @Nullable
    public IOException OooOO0o(@Nullable IOException iOException) {
        synchronized (this.OooO0O0) {
            this.OooOOOO = true;
        }
        return OooOO0(iOException, false);
    }

    @Nullable
    public Socket OooOOO() {
        int i = 0;
        int size = this.OooO.OooOOOo.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (this.OooO.OooOOOo.get(i).get() == this) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            w60 w60Var = this.OooO;
            w60Var.OooOOOo.remove(i);
            this.OooO = null;
            if (!w60Var.OooOOOo.isEmpty()) {
                return null;
            }
            w60Var.OooOOo0 = System.nanoTime();
            if (this.OooO0O0.OooO0OO(w60Var)) {
                return w60Var.OooOo00();
            }
            return null;
        }
        throw new IllegalStateException();
    }

    public void OooOOO0(z50 z50Var) {
        z50 z50Var2 = this.OooO0oO;
        if (z50Var2 != null) {
            if (j60.OooOooO(z50Var2.OooOO0(), z50Var.OooOO0()) && this.OooO0oo.OooO0o0()) {
                return;
            }
            if (this.OooOO0 != null) {
                throw new IllegalStateException();
            } else if (this.OooO0oo != null) {
                OooOO0(null, true);
                this.OooO0oo = null;
            }
        }
        this.OooO0oO = z50Var;
        this.OooO0oo = new v60(this, this.OooO0O0, OooO0o0(z50Var.OooOO0()), this.OooO0OO, this.OooO0Oo);
    }

    public void OooOOOO() {
        if (!this.OooOOO) {
            this.OooOOO = true;
            this.OooO0o0.exit();
            return;
        }
        throw new IllegalStateException();
    }

    public void OooOOOo() {
        this.OooO0o0.enter();
    }

    @Nullable
    public final IOException OooOOo0(@Nullable IOException iOException) {
        if (this.OooOOO || !this.OooO0o0.exit()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
