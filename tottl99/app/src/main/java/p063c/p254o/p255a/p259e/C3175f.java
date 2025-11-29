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
import p063c.p254o.p255a.p260f.C3187h;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.o.a.e.f */
/* loaded from: classes.dex */
class C3175f extends SSLSocketFactory {

    /* renamed from: b */
    private String f13218b;

    /* renamed from: a */
    private Method f13217a = null;

    /* renamed from: c */
    private HostnameVerifier f13219c = HttpsURLConnection.getDefaultHostnameVerifier();

    public C3175f(String str) {
        this.f13218b = str;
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
        C3187h.m14961g("", "peerHost", this.f13218b, "host", str, IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, Integer.valueOf(i), "autoClose", Boolean.valueOf(z));
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 24) {
            sSLCertificateSocketFactory.setTrustManagers(C3176g.m14927a());
        } else {
            sSLCertificateSocketFactory.setTrustManagers(C3172c.m14913a());
        }
        C3187h.m14959e("", "createSocket");
        if (i2 < 23) {
            InetAddress inetAddress = socket.getInetAddress();
            if (z) {
                socket.close();
            }
            createSocket = sSLCertificateSocketFactory.createSocket(inetAddress, i);
        } else {
            createSocket = sSLCertificateSocketFactory.createSocket(socket, this.f13218b, i, true);
        }
        SSLSocket sSLSocket = (SSLSocket) createSocket;
        C3187h.m14959e("", "createSocket end");
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        if (i2 >= 17) {
            sSLCertificateSocketFactory.setHostname(sSLSocket, this.f13218b);
        } else {
            try {
                if (this.f13217a == null) {
                    Method method = sSLSocket.getClass().getMethod("setHostname", String.class);
                    this.f13217a = method;
                    method.setAccessible(true);
                }
                this.f13217a.invoke(sSLSocket, this.f13218b);
            } catch (Exception e) {
                C3187h.m14959e("", "SNI not useable", e);
            }
        }
        SSLSession session = sSLSocket.getSession();
        if (this.f13219c.verify(this.f13218b, session)) {
            C3187h.m14961g("", "SSLSession PeerHost", session.getPeerHost());
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + this.f13218b);
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f13218b) || !(obj instanceof C3175f)) {
            return false;
        }
        String str = ((C3175f) obj).f13218b;
        if (!TextUtils.isEmpty(str)) {
            return this.f13218b.equals(str);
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
