package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.t50;
import com.google.android.exoplayer2.util.z50;
import com.tencent.smtt.sdk.TbsListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.annotation.Nullable;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes6.dex */
public final class l70 implements t50 {
    public final w50 OooO00o;

    public l70(w50 w50Var) {
        this.OooO00o = w50Var;
    }

    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws IOException {
        u60 OooO0o;
        z50 OooO0O0;
        z50 OooO00o = oooO00o.OooO00o();
        i70 i70Var = (i70) oooO00o;
        b70 OooO = i70Var.OooO();
        b60 b60Var = null;
        int i = 0;
        while (true) {
            OooO.OooOOO0(OooO00o);
            if (!OooO.OooO()) {
                try {
                    try {
                        b60 OooO0oo = i70Var.OooO0oo(OooO00o, OooO, null);
                        if (b60Var != null) {
                            b60.OooO00o OooOOO = OooO0oo.OooOOO();
                            b60.OooO00o OooOOO2 = b60Var.OooOOO();
                            OooOOO2.OooO0O0(null);
                            OooOOO.OooOOO(OooOOO2.OooO0OO());
                            OooO0oo = OooOOO.OooO0OO();
                        }
                        b60Var = OooO0oo;
                        OooO0o = h60.OooO00o.OooO0o(b60Var);
                        OooO0O0 = OooO0O0(b60Var, OooO0o != null ? OooO0o.OooO0OO().OooOOo() : null);
                    } catch (z60 e) {
                        if (!OooO0Oo(e.OooO0OO(), OooO, false, OooO00o)) {
                            throw e.OooO0O0();
                        }
                    } catch (IOException e2) {
                        if (!OooO0Oo(e2, OooO, !(e2 instanceof o70), OooO00o)) {
                            throw e2;
                        }
                    }
                    if (OooO0O0 == null) {
                        if (OooO0o != null && OooO0o.OooO0oo()) {
                            OooO.OooOOOO();
                        }
                        return b60Var;
                    }
                    a60 OooO00o2 = OooO0O0.OooO00o();
                    if (OooO00o2 != null && OooO00o2.OooO0oo()) {
                        return b60Var;
                    }
                    j60.OooO0o(b60Var.OooO00o());
                    if (OooO.OooO0oo()) {
                        OooO0o.OooO0o0();
                    }
                    i++;
                    if (i <= 20) {
                        OooO00o = OooO0O0;
                    } else {
                        throw new ProtocolException("Too many follow-up requests: " + i);
                    }
                } finally {
                    OooO.OooO0o();
                }
            } else {
                throw new IOException("Canceled");
            }
        }
    }

    public final z50 OooO0O0(b60 b60Var, @Nullable d60 d60Var) throws IOException {
        String OooO0o0;
        s50 OooOoo;
        Proxy proxy;
        if (b60Var != null) {
            int OooO0OO = b60Var.OooO0OO();
            String OooO0oO = b60Var.OooOOo().OooO0oO();
            a60 a60Var = null;
            if (OooO0OO == 307 || OooO0OO == 308) {
                if (!OooO0oO.equals("GET") && !OooO0oO.equals("HEAD")) {
                    return null;
                }
            } else if (OooO0OO == 401) {
                return this.OooO00o.OooO0oO().OooO00o(d60Var, b60Var);
            } else {
                if (OooO0OO != 503) {
                    if (OooO0OO == 407) {
                        if (d60Var != null) {
                            proxy = d60Var.OooO0O0();
                        } else {
                            proxy = this.OooO00o.OooOoO();
                        }
                        if (proxy.type() == Proxy.Type.HTTP) {
                            return this.OooO00o.OooOoOO().OooO00o(d60Var, b60Var);
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    } else if (OooO0OO != 408) {
                        switch (OooO0OO) {
                            case 300:
                            case 301:
                            case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                            case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                                break;
                            default:
                                return null;
                        }
                    } else if (!this.OooO00o.OooOooO()) {
                        return null;
                    } else {
                        a60 OooO00o = b60Var.OooOOo().OooO00o();
                        if (OooO00o != null && OooO00o.OooO0oo()) {
                            return null;
                        }
                        if ((b60Var.OooOOOO() == null || b60Var.OooOOOO().OooO0OO() != 408) && OooO0o(b60Var, 0) <= 0) {
                            return b60Var.OooOOo();
                        }
                        return null;
                    }
                } else if ((b60Var.OooOOOO() == null || b60Var.OooOOOO().OooO0OO() != 503) && OooO0o(b60Var, Integer.MAX_VALUE) == 0) {
                    return b60Var.OooOOo();
                } else {
                    return null;
                }
            }
            if (!this.OooO00o.OooOOo0() || (OooO0o0 = b60Var.OooO0o0("Location")) == null || (OooOoo = b60Var.OooOOo().OooOO0().OooOoo(OooO0o0)) == null) {
                return null;
            }
            if (!OooOoo.OooOooO().equals(b60Var.OooOOo().OooOO0().OooOooO()) && !this.OooO00o.OooOOo()) {
                return null;
            }
            z50.OooO00o OooO0oo = b60Var.OooOOo().OooO0oo();
            if (h70.OooO0O0(OooO0oO)) {
                boolean OooO0Oo = h70.OooO0Oo(OooO0oO);
                if (h70.OooO0OO(OooO0oO)) {
                    OooO0oo.OooO0o0("GET", null);
                } else {
                    if (OooO0Oo) {
                        a60Var = b60Var.OooOOo().OooO00o();
                    }
                    OooO0oo.OooO0o0(OooO0oO, a60Var);
                }
                if (!OooO0Oo) {
                    OooO0oo.OooO0oO("Transfer-Encoding");
                    OooO0oo.OooO0oO("Content-Length");
                    OooO0oo.OooO0oO("Content-Type");
                }
            }
            if (!j60.OooOooO(b60Var.OooOOo().OooOO0(), OooOoo)) {
                OooO0oo.OooO0oO("Authorization");
            }
            OooO0oo.OooOO0(OooOoo);
            return OooO0oo.OooO0O0();
        }
        throw new IllegalStateException();
    }

    public final boolean OooO0OO(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    public final boolean OooO0Oo(IOException iOException, b70 b70Var, boolean z, z50 z50Var) {
        if (!this.OooO00o.OooOooO()) {
            return false;
        }
        return (!z || !OooO0o0(iOException, z50Var)) && OooO0OO(iOException, z) && b70Var.OooO0OO();
    }

    public final int OooO0o(b60 b60Var, int i) {
        String OooO0o0 = b60Var.OooO0o0("Retry-After");
        if (OooO0o0 == null) {
            return i;
        }
        if (OooO0o0.matches("\\d+")) {
            return Integer.valueOf(OooO0o0).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final boolean OooO0o0(IOException iOException, z50 z50Var) {
        a60 OooO00o = z50Var.OooO00o();
        return (OooO00o != null && OooO00o.OooO0oo()) || (iOException instanceof FileNotFoundException);
    }
}
