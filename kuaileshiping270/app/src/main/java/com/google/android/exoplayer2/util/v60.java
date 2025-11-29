package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.a70;
import com.google.android.exoplayer2.util.t50;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/* loaded from: classes5.dex */
public final class v60 {
    public boolean OooO;
    public final b70 OooO00o;
    public final x40 OooO0O0;
    public final x60 OooO0OO;
    public final c50 OooO0Oo;
    public a70.OooO00o OooO0o;
    public final o50 OooO0o0;
    public final a70 OooO0oO;
    public w60 OooO0oo;
    public d60 OooOO0;

    public v60(b70 b70Var, x60 x60Var, x40 x40Var, c50 c50Var, o50 o50Var) {
        this.OooO00o = b70Var;
        this.OooO0OO = x60Var;
        this.OooO0O0 = x40Var;
        this.OooO0Oo = c50Var;
        this.OooO0o0 = o50Var;
        this.OooO0oO = new a70(x40Var, x60Var.OooO0o0, c50Var, o50Var);
    }

    public w60 OooO00o() {
        return this.OooO0oo;
    }

    public e70 OooO0O0(w50 w50Var, t50.OooO00o oooO00o, boolean z) {
        try {
            return OooO0Oo(oooO00o.OooO0o(), oooO00o.OooO0OO(), oooO00o.OooO0Oo(), w50Var.OooOo(), w50Var.OooOooO(), z).OooOOOo(w50Var, oooO00o);
        } catch (z60 e) {
            OooO0oo();
            throw e;
        } catch (IOException e2) {
            OooO0oo();
            throw new z60(e2);
        }
    }

    public final w60 OooO0OO(int i, int i2, int i3, int i4, boolean z) throws IOException {
        Socket socket;
        Socket OooOOO;
        w60 w60Var;
        w60 w60Var2;
        boolean z2;
        d60 d60Var;
        boolean z3;
        List<d60> list;
        a70.OooO00o oooO00o;
        synchronized (this.OooO0OO) {
            if (!this.OooO00o.OooO()) {
                this.OooO = false;
                w60Var = this.OooO00o.OooO;
                socket = null;
                OooOOO = (this.OooO00o.OooO == null || !this.OooO00o.OooO.OooOO0O) ? null : this.OooO00o.OooOOO();
                if (this.OooO00o.OooO != null) {
                    w60Var2 = this.OooO00o.OooO;
                    w60Var = null;
                } else {
                    w60Var2 = null;
                }
                if (w60Var2 == null) {
                    if (this.OooO0OO.OooO0oO(this.OooO0O0, this.OooO00o, null, false)) {
                        w60Var2 = this.OooO00o.OooO;
                        d60Var = null;
                        z2 = true;
                    } else {
                        if (this.OooOO0 != null) {
                            d60Var = this.OooOO0;
                            this.OooOO0 = null;
                        } else if (OooO0oO()) {
                            d60Var = this.OooO00o.OooO.OooOOo();
                        }
                        z2 = false;
                    }
                }
                d60Var = null;
                z2 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        j60.OooO0oO(OooOOO);
        if (w60Var != null) {
            this.OooO0o0.OooO0oo(this.OooO0Oo, w60Var);
        }
        if (z2) {
            this.OooO0o0.OooO0oO(this.OooO0Oo, w60Var2);
        }
        if (w60Var2 != null) {
            return w60Var2;
        }
        if (d60Var != null || ((oooO00o = this.OooO0o) != null && oooO00o.OooO0O0())) {
            z3 = false;
        } else {
            this.OooO0o = this.OooO0oO.OooO0Oo();
            z3 = true;
        }
        synchronized (this.OooO0OO) {
            if (!this.OooO00o.OooO()) {
                if (z3) {
                    list = this.OooO0o.OooO00o();
                    if (this.OooO0OO.OooO0oO(this.OooO0O0, this.OooO00o, list, false)) {
                        w60Var2 = this.OooO00o.OooO;
                        z2 = true;
                    }
                } else {
                    list = null;
                }
                if (!z2) {
                    if (d60Var == null) {
                        d60Var = this.OooO0o.OooO0OO();
                    }
                    w60Var2 = new w60(this.OooO0OO, d60Var);
                    this.OooO0oo = w60Var2;
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.OooO0o0.OooO0oO(this.OooO0Oo, w60Var2);
            return w60Var2;
        }
        w60Var2.OooO0o0(i, i2, i3, i4, z, this.OooO0Oo, this.OooO0o0);
        this.OooO0OO.OooO0o0.OooO00o(w60Var2.OooOOo());
        synchronized (this.OooO0OO) {
            this.OooO0oo = null;
            if (this.OooO0OO.OooO0oO(this.OooO0O0, this.OooO00o, list, true)) {
                w60Var2.OooOO0O = true;
                socket = w60Var2.OooOo00();
                w60Var2 = this.OooO00o.OooO;
                this.OooOO0 = d60Var;
            } else {
                this.OooO0OO.OooO0o(w60Var2);
                this.OooO00o.OooO00o(w60Var2);
            }
        }
        j60.OooO0oO(socket);
        this.OooO0o0.OooO0oO(this.OooO0Oo, w60Var2);
        return w60Var2;
    }

    public final w60 OooO0Oo(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            w60 OooO0OO = OooO0OO(i, i2, i3, i4, z);
            synchronized (this.OooO0OO) {
                if (OooO0OO.OooOOO0 == 0 && !OooO0OO.OooOOOO()) {
                    return OooO0OO;
                }
                if (OooO0OO.OooOOO(z2)) {
                    return OooO0OO;
                }
                OooO0OO.OooOOo0();
            }
        }
    }

    public boolean OooO0o() {
        boolean z;
        synchronized (this.OooO0OO) {
            z = this.OooO;
        }
        return z;
    }

    public boolean OooO0o0() {
        synchronized (this.OooO0OO) {
            boolean z = true;
            if (this.OooOO0 != null) {
                return true;
            }
            if (OooO0oO()) {
                this.OooOO0 = this.OooO00o.OooO.OooOOo();
                return true;
            }
            if ((this.OooO0o == null || !this.OooO0o.OooO0O0()) && !this.OooO0oO.OooO0O0()) {
                z = false;
            }
            return z;
        }
    }

    public final boolean OooO0oO() {
        w60 w60Var = this.OooO00o.OooO;
        return w60Var != null && w60Var.OooOO0o == 0 && j60.OooOooO(w60Var.OooOOo().OooO00o().OooOO0o(), this.OooO0O0.OooOO0o());
    }

    public void OooO0oo() {
        synchronized (this.OooO0OO) {
            this.OooO = true;
        }
    }
}
