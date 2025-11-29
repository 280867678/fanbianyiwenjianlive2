package com.google.android.exoplayer2.util;

import com.bumptech.glide.load.model.LazyHeaders;
import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.t50;
import com.google.android.exoplayer2.util.t70;
import com.google.android.exoplayer2.util.z50;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* loaded from: classes5.dex */
public final class w60 extends t70.OooOOOO implements g50 {
    public BufferedSource OooO;
    public final x60 OooO0O0;
    public final d60 OooO0OO;
    public Socket OooO0Oo;
    public q50 OooO0o;
    public Socket OooO0o0;
    public x50 OooO0oO;
    public t70 OooO0oo;
    public BufferedSink OooOO0;
    public boolean OooOO0O;
    public int OooOO0o;
    public int OooOOO;
    public int OooOOO0;
    public int OooOOOO = 1;
    public final List<Reference<b70>> OooOOOo = new ArrayList();
    public long OooOOo0 = Long.MAX_VALUE;

    public w60(x60 x60Var, d60 d60Var) {
        this.OooO0O0 = x60Var;
        this.OooO0OO = d60Var;
    }

    public final z50 OooO(int i, int i2, z50 z50Var, s50 s50Var) throws IOException {
        String str = "CONNECT " + j60.OooOOo(s50Var, true) + " HTTP/1.1";
        while (true) {
            n70 n70Var = new n70(null, null, this.OooO, this.OooOO0);
            this.OooO.timeout().timeout(i, TimeUnit.MILLISECONDS);
            this.OooOO0.timeout().timeout(i2, TimeUnit.MILLISECONDS);
            n70Var.OooOoo0(z50Var.OooO0o0(), str);
            n70Var.OooO00o();
            b60.OooO00o OooO0o0 = n70Var.OooO0o0(false);
            OooO0o0.OooOOo0(z50Var);
            b60 OooO0OO = OooO0o0.OooO0OO();
            n70Var.OooOoOO(OooO0OO);
            int OooO0OO2 = OooO0OO.OooO0OO();
            if (OooO0OO2 != 200) {
                if (OooO0OO2 == 407) {
                    z50 OooO00o = this.OooO0OO.OooO00o().OooO0oo().OooO00o(this.OooO0OO, OooO0OO);
                    if (OooO00o == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(OooO0OO.OooO0o0("Connection"))) {
                        return OooO00o;
                    } else {
                        z50Var = OooO00o;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + OooO0OO.OooO0OO());
                }
            } else if (this.OooO.getBuffer().exhausted() && this.OooOO0.buffer().exhausted()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.g50
    public x50 OooO00o() {
        return this.OooO0oO;
    }

    @Override // com.google.android.exoplayer2.util.t70.OooOOOO
    public void OooO0O0(t70 t70Var) {
        synchronized (this.OooO0O0) {
            this.OooOOOO = t70Var.OooOo00();
        }
    }

    @Override // com.google.android.exoplayer2.util.t70.OooOOOO
    public void OooO0OO(w70 w70Var) throws IOException {
        w70Var.OooO0Oo(p70.REFUSED_STREAM, null);
    }

    public void OooO0Oo() {
        j60.OooO0oO(this.OooO0Oo);
    }

    public final void OooO0o(int i, int i2, c50 c50Var, o50 o50Var) throws IOException {
        Socket socket;
        Proxy OooO0O0 = this.OooO0OO.OooO0O0();
        x40 OooO00o = this.OooO0OO.OooO00o();
        if (OooO0O0.type() == Proxy.Type.DIRECT || OooO0O0.type() == Proxy.Type.HTTP) {
            socket = OooO00o.OooOO0().createSocket();
        } else {
            socket = new Socket(OooO0O0);
        }
        this.OooO0Oo = socket;
        o50Var.OooO0o(c50Var, this.OooO0OO.OooO0Oo(), OooO0O0);
        this.OooO0Oo.setSoTimeout(i2);
        try {
            i80.OooOOO0().OooO(this.OooO0Oo, this.OooO0OO.OooO0Oo(), i);
            try {
                this.OooO = Okio.buffer(Okio.source(this.OooO0Oo));
                this.OooOO0 = Okio.buffer(Okio.sink(this.OooO0Oo));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.OooO0OO.OooO0Oo());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[Catch: IOException -> 0x00f9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f9, blocks: (B:17:0x0088, B:19:0x0090), top: B:60:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142 A[EDGE_INSN: B:70:0x0142->B:55:0x0142 ?: BREAK  ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void OooO0o0(int r17, int r18, int r19, int r20, boolean r21, com.google.android.exoplayer2.util.c50 r22, com.google.android.exoplayer2.util.o50 r23) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.w60.OooO0o0(int, int, int, int, boolean, com.google.android.exoplayer2.util.c50, com.google.android.exoplayer2.util.o50):void");
    }

    public final void OooO0oO(t60 t60Var) throws IOException {
        Throwable th;
        AssertionError e;
        SSLSocket sSLSocket;
        x50 x50Var;
        x40 OooO00o = this.OooO0OO.OooO00o();
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) OooO00o.OooOO0O().createSocket(this.OooO0Oo, OooO00o.OooOO0o().OooOOO0(), OooO00o.OooOO0o().OooOoO0(), true);
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            i50 OooO00o2 = t60Var.OooO00o(sSLSocket);
            if (OooO00o2.OooO0o()) {
                i80.OooOOO0().OooO0oo(sSLSocket, OooO00o.OooOO0o().OooOOO0(), OooO00o.OooO0o());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            q50 OooO0O0 = q50.OooO0O0(session);
            if (!OooO00o.OooO0o0().verify(OooO00o.OooOO0o().OooOOO0(), session)) {
                List<Certificate> OooO0o = OooO0O0.OooO0o();
                if (!OooO0o.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) OooO0o.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + OooO00o.OooOO0o().OooOOO0() + " not verified:\n    certificate: " + e50.OooO0OO(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + n80.OooO00o(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + OooO00o.OooOO0o().OooOOO0() + " not verified (no certificates)");
            }
            OooO00o.OooO00o().OooO00o(OooO00o.OooOO0o().OooOOO0(), OooO0O0.OooO0o());
            if (OooO00o2.OooO0o()) {
                str = i80.OooOOO0().OooOOOo(sSLSocket);
            }
            this.OooO0o0 = sSLSocket;
            this.OooO = Okio.buffer(Okio.source(sSLSocket));
            this.OooOO0 = Okio.buffer(Okio.sink(this.OooO0o0));
            this.OooO0o = OooO0O0;
            if (str != null) {
                x50Var = x50.OooO00o(str);
            } else {
                x50Var = x50.HTTP_1_1;
            }
            this.OooO0oO = x50Var;
            if (sSLSocket != null) {
                i80.OooOOO0().OooO00o(sSLSocket);
            }
        } catch (AssertionError e3) {
            e = e3;
            if (j60.OooOoO(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                i80.OooOOO0().OooO00o(sSLSocket2);
            }
            j60.OooO0oO(sSLSocket2);
            throw th;
        }
    }

    public final void OooO0oo(int i, int i2, int i3, c50 c50Var, o50 o50Var) throws IOException {
        z50 OooOO0 = OooOO0();
        s50 OooOO02 = OooOO0.OooOO0();
        for (int i4 = 0; i4 < 21; i4++) {
            OooO0o(i, i2, c50Var, o50Var);
            OooOO0 = OooO(i2, i3, OooOO0, OooOO02);
            if (OooOO0 != null) {
                j60.OooO0oO(this.OooO0Oo);
                this.OooO0Oo = null;
                this.OooOO0 = null;
                this.OooO = null;
                o50Var.OooO0Oo(c50Var, this.OooO0OO.OooO0Oo(), this.OooO0OO.OooO0O0(), null);
            } else {
                return;
            }
        }
    }

    public final z50 OooOO0() throws IOException {
        z50.OooO00o oooO00o = new z50.OooO00o();
        oooO00o.OooOO0(this.OooO0OO.OooO00o().OooOO0o());
        oooO00o.OooO0o0("CONNECT", null);
        oooO00o.OooO0OO("Host", j60.OooOOo(this.OooO0OO.OooO00o().OooOO0o(), true));
        oooO00o.OooO0OO("Proxy-Connection", "Keep-Alive");
        oooO00o.OooO0OO(LazyHeaders.Builder.USER_AGENT_HEADER, k60.OooO00o());
        z50 OooO0O0 = oooO00o.OooO0O0();
        b60.OooO00o oooO00o2 = new b60.OooO00o();
        oooO00o2.OooOOo0(OooO0O0);
        oooO00o2.OooOOOO(x50.HTTP_1_1);
        oooO00o2.OooO0oO(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5);
        oooO00o2.OooOO0o("Preemptive Authenticate");
        oooO00o2.OooO0O0(j60.OooO0Oo);
        oooO00o2.OooOOo(-1L);
        oooO00o2.OooOOOo(-1L);
        oooO00o2.OooO("Proxy-Authenticate", "OkHttp-Preemptive");
        z50 OooO00o = this.OooO0OO.OooO00o().OooO0oo().OooO00o(this.OooO0OO, oooO00o2.OooO0OO());
        return OooO00o != null ? OooO00o : OooO0O0;
    }

    public final void OooOO0O(t60 t60Var, int i, c50 c50Var, o50 o50Var) throws IOException {
        if (this.OooO0OO.OooO00o().OooOO0O() != null) {
            o50Var.OooOo(c50Var);
            OooO0oO(t60Var);
            o50Var.OooOo0o(c50Var, this.OooO0o);
            if (this.OooO0oO == x50.HTTP_2) {
                OooOo0(i);
            }
        } else if (this.OooO0OO.OooO00o().OooO0o().contains(x50.H2_PRIOR_KNOWLEDGE)) {
            this.OooO0o0 = this.OooO0Oo;
            this.OooO0oO = x50.H2_PRIOR_KNOWLEDGE;
            OooOo0(i);
        } else {
            this.OooO0o0 = this.OooO0Oo;
            this.OooO0oO = x50.HTTP_1_1;
        }
    }

    public q50 OooOO0o() {
        return this.OooO0o;
    }

    public boolean OooOOO(boolean z) {
        if (this.OooO0o0.isClosed() || this.OooO0o0.isInputShutdown() || this.OooO0o0.isOutputShutdown()) {
            return false;
        }
        t70 t70Var = this.OooO0oo;
        if (t70Var != null) {
            return t70Var.OooOOoo(System.nanoTime());
        }
        if (z) {
            try {
                int soTimeout = this.OooO0o0.getSoTimeout();
                try {
                    this.OooO0o0.setSoTimeout(1);
                    return !this.OooO.exhausted();
                } finally {
                    this.OooO0o0.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean OooOOO0(x40 x40Var, @Nullable List<d60> list) {
        if (this.OooOOOo.size() >= this.OooOOOO || this.OooOO0O || !h60.OooO00o.OooO0o0(this.OooO0OO.OooO00o(), x40Var)) {
            return false;
        }
        if (x40Var.OooOO0o().OooOOO0().equals(OooOOo().OooO00o().OooOO0o().OooOOO0())) {
            return true;
        }
        if (this.OooO0oo == null || list == null || !OooOOoo(list) || x40Var.OooO0o0() != n80.OooO00o || !OooOo0O(x40Var.OooOO0o())) {
            return false;
        }
        try {
            x40Var.OooO00o().OooO00o(x40Var.OooOO0o().OooOOO0(), OooOO0o().OooO0o());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean OooOOOO() {
        return this.OooO0oo != null;
    }

    public e70 OooOOOo(w50 w50Var, t50.OooO00o oooO00o) throws SocketException {
        if (this.OooO0oo != null) {
            return new u70(w50Var, this, oooO00o, this.OooO0oo);
        }
        this.OooO0o0.setSoTimeout(oooO00o.OooO0OO());
        this.OooO.timeout().timeout(oooO00o.OooO0OO(), TimeUnit.MILLISECONDS);
        this.OooOO0.timeout().timeout(oooO00o.OooO0Oo(), TimeUnit.MILLISECONDS);
        return new n70(w50Var, this, this.OooO, this.OooOO0);
    }

    public d60 OooOOo() {
        return this.OooO0OO;
    }

    public void OooOOo0() {
        synchronized (this.OooO0O0) {
            this.OooOO0O = true;
        }
    }

    public final boolean OooOOoo(List<d60> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            d60 d60Var = list.get(i);
            if (d60Var.OooO0O0().type() == Proxy.Type.DIRECT && this.OooO0OO.OooO0O0().type() == Proxy.Type.DIRECT && this.OooO0OO.OooO0Oo().equals(d60Var.OooO0Oo())) {
                return true;
            }
        }
        return false;
    }

    public final void OooOo0(int i) throws IOException {
        this.OooO0o0.setSoTimeout(0);
        t70.OooOOO0 oooOOO0 = new t70.OooOOO0(true);
        oooOOO0.OooO0Oo(this.OooO0o0, this.OooO0OO.OooO00o().OooOO0o().OooOOO0(), this.OooO, this.OooOO0);
        oooOOO0.OooO0O0(this);
        oooOOO0.OooO0OO(i);
        t70 OooO00o = oooOOO0.OooO00o();
        this.OooO0oo = OooO00o;
        OooO00o.Oooo000();
    }

    public Socket OooOo00() {
        return this.OooO0o0;
    }

    public boolean OooOo0O(s50 s50Var) {
        if (s50Var.OooOoO0() != this.OooO0OO.OooO00o().OooOO0o().OooOoO0()) {
            return false;
        }
        if (!s50Var.OooOOO0().equals(this.OooO0OO.OooO00o().OooOO0o().OooOOO0())) {
            return this.OooO0o != null && n80.OooO00o.OooO0OO(s50Var.OooOOO0(), (X509Certificate) this.OooO0o.OooO0o().get(0));
        }
        return true;
    }

    public void OooOo0o(@Nullable IOException iOException) {
        synchronized (this.OooO0O0) {
            if (iOException instanceof b80) {
                p70 p70Var = ((b80) iOException).OooO0Oo;
                if (p70Var == p70.REFUSED_STREAM) {
                    int i = this.OooOOO + 1;
                    this.OooOOO = i;
                    if (i > 1) {
                        this.OooOO0O = true;
                        this.OooOO0o++;
                    }
                } else if (p70Var != p70.CANCEL) {
                    this.OooOO0O = true;
                    this.OooOO0o++;
                }
            } else if (!OooOOOO() || (iOException instanceof o70)) {
                this.OooOO0O = true;
                if (this.OooOOO0 == 0) {
                    if (iOException != null) {
                        this.OooO0O0.OooO0O0(this.OooO0OO, iOException);
                    }
                    this.OooOO0o++;
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.OooO0OO.OooO00o().OooOO0o().OooOOO0());
        sb.append(":");
        sb.append(this.OooO0OO.OooO00o().OooOO0o().OooOoO0());
        sb.append(", proxy=");
        sb.append(this.OooO0OO.OooO0O0());
        sb.append(" hostAddress=");
        sb.append(this.OooO0OO.OooO0Oo());
        sb.append(" cipherSuite=");
        q50 q50Var = this.OooO0o;
        sb.append(q50Var != null ? q50Var.OooO00o() : "none");
        sb.append(" protocol=");
        sb.append(this.OooO0oO);
        sb.append('}');
        return sb.toString();
    }
}
