package p063c.p064a.p073b.p074a.p077c.p079d;

import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.a.b.a.c.d.d */
/* loaded from: classes.dex */
public class C1424d extends SSLSocketFactory {

    /* renamed from: a */
    private Method f6545a = null;

    /* renamed from: b */
    private String f6546b;

    public C1424d(String str) {
        this.f6546b = str;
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
        if (this.f6546b == null) {
            this.f6546b = str;
        }
        C1433e.m21774a("host" + this.f6546b + IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT + i + "autoClose" + z);
        InetAddress inetAddress = socket.getInetAddress();
        if (z) {
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(inetAddress, i);
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        if (Build.VERSION.SDK_INT >= 17) {
            sSLCertificateSocketFactory.setHostname(sSLSocket, this.f6546b);
        } else {
            try {
                if (this.f6545a == null) {
                    Method method = sSLSocket.getClass().getMethod("setHostname", String.class);
                    this.f6545a = method;
                    method.setAccessible(true);
                }
                this.f6545a.invoke(sSLSocket, this.f6546b);
            } catch (Exception e) {
                C1433e.m21770e("SNI not useable", e);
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
