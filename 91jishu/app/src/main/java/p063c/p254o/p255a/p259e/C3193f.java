package p063c.p254o.p255a.p259e;

import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p063c.p254o.p255a.p260f.C3205h;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.o.a.e.f */
/* loaded from: classes.dex */
class C3193f extends SSLSocketFactory {

    /* renamed from: b */
    private String f13224b;

    /* renamed from: a */
    private Method f13223a = null;

    /* renamed from: c */
    private HostnameVerifier f13225c = HttpsURLConnection.getDefaultHostnameVerifier();

    public C3193f(String str) {
        this.f13224b = str;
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
        Socket createSocket;
        C3205h.m14819g("", "peerHost", this.f13224b, "host", str, IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, Integer.valueOf(i), "autoClose", Boolean.valueOf(z));
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 24) {
            sSLCertificateSocketFactory.setTrustManagers(C3194g.m14853a());
        } else {
            sSLCertificateSocketFactory.setTrustManagers(C3190c.m14867a());
        }
        C3205h.m14821e("", "createSocket");
        if (i2 < 23) {
            InetAddress inetAddress = socket.getInetAddress();
            if (z) {
                socket.close();
            }
            createSocket = sSLCertificateSocketFactory.createSocket(inetAddress, i);
        } else {
            createSocket = sSLCertificateSocketFactory.createSocket(socket, this.f13224b, i, true);
        }
        SSLSocket sSLSocket = (SSLSocket) createSocket;
        C3205h.m14821e("", "createSocket end");
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        if (i2 >= 17) {
            sSLCertificateSocketFactory.setHostname(sSLSocket, this.f13224b);
        } else {
            try {
                if (this.f13223a == null) {
                    Method method = sSLSocket.getClass().getMethod("setHostname", String.class);
                    this.f13223a = method;
                    method.setAccessible(true);
                }
                this.f13223a.invoke(sSLSocket, this.f13224b);
            } catch (Exception e) {
                C3205h.m14821e("", "SNI not useable", e);
            }
        }
        SSLSession session = sSLSocket.getSession();
        if (this.f13225c.verify(this.f13224b, session)) {
            C3205h.m14819g("", "SSLSession PeerHost", session.getPeerHost());
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + this.f13224b);
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f13224b) || !(obj instanceof C3193f)) {
            return false;
        }
        String str = ((C3193f) obj).f13224b;
        if (!TextUtils.isEmpty(str)) {
            return this.f13224b.equals(str);
        }
        return false;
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
