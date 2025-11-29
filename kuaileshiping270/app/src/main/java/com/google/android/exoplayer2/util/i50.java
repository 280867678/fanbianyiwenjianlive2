package com.google.android.exoplayer2.util;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* loaded from: classes5.dex */
public final class i50 {
    public static final i50 OooO0oO;
    public final boolean OooO00o;
    public final boolean OooO0O0;
    @Nullable
    public final String[] OooO0OO;
    @Nullable
    public final String[] OooO0Oo;
    public static final f50[] OooO0o0 = {f50.OooOOo0, f50.OooOOo, f50.OooOOoo, f50.OooOO0O, f50.OooOOO0, f50.OooOO0o, f50.OooOOO, f50.OooOOOo, f50.OooOOOO};
    public static final f50[] OooO0o = {f50.OooOOo0, f50.OooOOo, f50.OooOOoo, f50.OooOO0O, f50.OooOOO0, f50.OooOO0o, f50.OooOOO, f50.OooOOOo, f50.OooOOOO, f50.OooO, f50.OooOO0, f50.OooO0oO, f50.OooO0oo, f50.OooO0o0, f50.OooO0o, f50.OooO0Oo};
    public static final i50 OooO0oo = new OooO00o(false).OooO00o();

    static {
        OooO00o oooO00o = new OooO00o(true);
        oooO00o.OooO0OO(OooO0o0);
        oooO00o.OooO0o(e60.TLS_1_3, e60.TLS_1_2);
        oooO00o.OooO0Oo(true);
        oooO00o.OooO00o();
        OooO00o oooO00o2 = new OooO00o(true);
        oooO00o2.OooO0OO(OooO0o);
        oooO00o2.OooO0o(e60.TLS_1_3, e60.TLS_1_2);
        oooO00o2.OooO0Oo(true);
        OooO0oO = oooO00o2.OooO00o();
        OooO00o oooO00o3 = new OooO00o(true);
        oooO00o3.OooO0OO(OooO0o);
        oooO00o3.OooO0o(e60.TLS_1_3, e60.TLS_1_2, e60.TLS_1_1, e60.TLS_1_0);
        oooO00o3.OooO0Oo(true);
        oooO00o3.OooO00o();
    }

    public i50(OooO00o oooO00o) {
        this.OooO00o = oooO00o.OooO00o;
        this.OooO0OO = oooO00o.OooO0O0;
        this.OooO0Oo = oooO00o.OooO0OO;
        this.OooO0O0 = oooO00o.OooO0Oo;
    }

    public void OooO00o(SSLSocket sSLSocket, boolean z) {
        i50 OooO0o02 = OooO0o0(sSLSocket, z);
        String[] strArr = OooO0o02.OooO0Oo;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = OooO0o02.OooO0OO;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    @Nullable
    public List<f50> OooO0O0() {
        String[] strArr = this.OooO0OO;
        if (strArr != null) {
            return f50.OooO0O0(strArr);
        }
        return null;
    }

    public boolean OooO0OO(SSLSocket sSLSocket) {
        if (!this.OooO00o) {
            return false;
        }
        String[] strArr = this.OooO0Oo;
        if (strArr != null && !j60.OooOoo0(j60.OooO, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.OooO0OO;
        return strArr2 == null || j60.OooOoo0(f50.OooO0O0, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean OooO0Oo() {
        return this.OooO00o;
    }

    public boolean OooO0o() {
        return this.OooO0O0;
    }

    public final i50 OooO0o0(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.OooO0OO != null) {
            strArr = j60.OooOoO0(f50.OooO0O0, sSLSocket.getEnabledCipherSuites(), this.OooO0OO);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.OooO0Oo != null) {
            strArr2 = j60.OooOoO0(j60.OooO, sSLSocket.getEnabledProtocols(), this.OooO0Oo);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int OooOo0O = j60.OooOo0O(f50.OooO0O0, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && OooOo0O != -1) {
            strArr = j60.OooO0oo(strArr, supportedCipherSuites[OooOo0O]);
        }
        OooO00o oooO00o = new OooO00o(this);
        oooO00o.OooO0O0(strArr);
        oooO00o.OooO0o0(strArr2);
        return oooO00o.OooO00o();
    }

    @Nullable
    public List<e60> OooO0oO() {
        String[] strArr = this.OooO0Oo;
        if (strArr != null) {
            return e60.OooO0O0(strArr);
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof i50)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        i50 i50Var = (i50) obj;
        boolean z = this.OooO00o;
        if (z != i50Var.OooO00o) {
            return false;
        }
        return !z || (Arrays.equals(this.OooO0OO, i50Var.OooO0OO) && Arrays.equals(this.OooO0Oo, i50Var.OooO0Oo) && this.OooO0O0 == i50Var.OooO0O0);
    }

    public int hashCode() {
        if (this.OooO00o) {
            return ((((527 + Arrays.hashCode(this.OooO0OO)) * 31) + Arrays.hashCode(this.OooO0Oo)) * 31) + (!this.OooO0O0 ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.OooO00o) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(OooO0O0(), "[all enabled]") + ", tlsVersions=" + Objects.toString(OooO0oO(), "[all enabled]") + ", supportsTlsExtensions=" + this.OooO0O0 + ")";
    }

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public boolean OooO00o;
        @Nullable
        public String[] OooO0O0;
        @Nullable
        public String[] OooO0OO;
        public boolean OooO0Oo;

        public OooO00o(boolean z) {
            this.OooO00o = z;
        }

        public i50 OooO00o() {
            return new i50(this);
        }

        public OooO00o OooO0O0(String... strArr) {
            if (!this.OooO00o) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.OooO0O0 = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        public OooO00o OooO0OO(f50... f50VarArr) {
            if (this.OooO00o) {
                String[] strArr = new String[f50VarArr.length];
                for (int i = 0; i < f50VarArr.length; i++) {
                    strArr[i] = f50VarArr[i].OooO00o;
                }
                OooO0O0(strArr);
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public OooO00o OooO0Oo(boolean z) {
            if (this.OooO00o) {
                this.OooO0Oo = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public OooO00o OooO0o(e60... e60VarArr) {
            if (this.OooO00o) {
                String[] strArr = new String[e60VarArr.length];
                for (int i = 0; i < e60VarArr.length; i++) {
                    strArr[i] = e60VarArr[i].OooO0Oo;
                }
                OooO0o0(strArr);
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public OooO00o OooO0o0(String... strArr) {
            if (!this.OooO00o) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.OooO0OO = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public OooO00o(i50 i50Var) {
            this.OooO00o = i50Var.OooO00o;
            this.OooO0O0 = i50Var.OooO0OO;
            this.OooO0OO = i50Var.OooO0Oo;
            this.OooO0Oo = i50Var.OooO0O0;
        }
    }
}
