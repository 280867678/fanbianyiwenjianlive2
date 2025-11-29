package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

@SuppressLint({"NewApi"})
/* loaded from: classes6.dex */
public class d80 extends e80 {
    public d80(Class<?> cls) {
        super(cls, null, null, null, null, null);
    }

    @Nullable
    public static i80 OooOoOO() {
        if (!i80.OooOOo()) {
            return null;
        }
        try {
            if (e80.OooOoo0() >= 29) {
                return new d80(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (ReflectiveOperationException unused) {
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.e80, com.google.android.exoplayer2.util.i80
    @SuppressLint({"NewApi"})
    @IgnoreJRERequirement
    public void OooO0oo(SSLSocket sSLSocket, String str, List<x50> list) throws IOException {
        try {
            OooOoo(sSLSocket);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) i80.OooO0O0(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // com.google.android.exoplayer2.util.e80, com.google.android.exoplayer2.util.i80
    @Nullable
    @IgnoreJRERequirement
    public String OooOOOo(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.isEmpty()) {
            return null;
        }
        return applicationProtocol;
    }

    public final void OooOoo(SSLSocket sSLSocket) {
        if (SSLSockets.isSupportedSocket(sSLSocket)) {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
        }
    }
}
