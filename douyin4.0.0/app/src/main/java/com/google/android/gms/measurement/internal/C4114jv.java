package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jv */
/* loaded from: classes.dex */
final class C4114jv extends SSLSocketFactory {

    /* renamed from: a */
    private final SSLSocketFactory f23370a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4114jv() {
        this(HttpsURLConnection.getDefaultSSLSocketFactory());
    }

    private C4114jv(SSLSocketFactory sSLSocketFactory) {
        this.f23370a = sSLSocketFactory;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        return m18447a((SSLSocket) this.f23370a.createSocket(socket, str, i, z));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f23370a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f23370a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) throws IOException {
        return m18447a((SSLSocket) this.f23370a.createSocket(str, i));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        return m18447a((SSLSocket) this.f23370a.createSocket(inetAddress, i));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        return m18447a((SSLSocket) this.f23370a.createSocket(str, i, inetAddress, i2));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        return m18447a((SSLSocket) this.f23370a.createSocket(inetAddress, i, inetAddress2, i2));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() throws IOException {
        return m18447a((SSLSocket) this.f23370a.createSocket());
    }

    /* renamed from: a */
    private final SSLSocket m18447a(SSLSocket sSLSocket) {
        return new C4113ju(this, sSLSocket);
    }
}
