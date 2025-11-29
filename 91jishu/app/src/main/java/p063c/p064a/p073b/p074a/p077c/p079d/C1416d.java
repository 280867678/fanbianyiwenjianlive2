package p063c.p064a.p073b.p074a.p077c.p079d;

import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p063c.p064a.p073b.p074a.p077c.p081f.C1425e;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.a.b.a.c.d.d */
/* loaded from: classes.dex */
public class C1416d extends SSLSocketFactory {

    /* renamed from: a */
    private Method f6558a = null;

    /* renamed from: b */
    private String f6559b;

    public C1416d(String str) {
        this.f6559b = str;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) {
        if (this.f6559b == null) {
            this.f6559b = str;
        }
        C1425e.m20729a("host" + this.f6559b + IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT + i + "autoClose" + z);
        InetAddress inetAddress = socket.getInetAddress();
        if (z) {
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(inetAddress, i);
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        if (Build.VERSION.SDK_INT >= 17) {
            sSLCertificateSocketFactory.setHostname(sSLSocket, this.f6559b);
        } else {
            try {
                if (this.f6558a == null) {
                    Method method = sSLSocket.getClass().getMethod("setHostname", String.class);
                    this.f6558a = method;
                    method.setAccessible(true);
                }
                this.f6558a.invoke(sSLSocket, this.f6559b);
            } catch (Exception e) {
                C1425e.m20725e("SNI not useable", e);
            }
        }
        sSLSocket.getSession();
        return sSLSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }
}
