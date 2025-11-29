package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* loaded from: classes5.dex */
public final class t60 {
    public final List<i50> OooO00o;
    public int OooO0O0 = 0;
    public boolean OooO0OO;
    public boolean OooO0Oo;

    public t60(List<i50> list) {
        this.OooO00o = list;
    }

    public i50 OooO00o(SSLSocket sSLSocket) throws IOException {
        i50 i50Var;
        int i = this.OooO0O0;
        int size = this.OooO00o.size();
        while (true) {
            if (i >= size) {
                i50Var = null;
                break;
            }
            i50Var = this.OooO00o.get(i);
            if (i50Var.OooO0OO(sSLSocket)) {
                this.OooO0O0 = i + 1;
                break;
            }
            i++;
        }
        if (i50Var != null) {
            this.OooO0OO = OooO0OO(sSLSocket);
            h60.OooO00o.OooO0OO(i50Var, sSLSocket, this.OooO0Oo);
            return i50Var;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.OooO0Oo + ", modes=" + this.OooO00o + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean OooO0O0(IOException iOException) {
        this.OooO0Oo = true;
        if (!this.OooO0OO || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        if ((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return iOException instanceof SSLException;
        }
        return false;
    }

    public final boolean OooO0OO(SSLSocket sSLSocket) {
        for (int i = this.OooO0O0; i < this.OooO00o.size(); i++) {
            if (this.OooO00o.get(i).OooO0OO(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
