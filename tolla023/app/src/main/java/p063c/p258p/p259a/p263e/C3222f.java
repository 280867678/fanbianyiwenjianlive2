package p063c.p258p.p259a.p263e;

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
import p063c.p258p.p259a.p264f.C3234h;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.p.a.e.f */
/* loaded from: classes.dex */
class C3222f extends SSLSocketFactory {

    /* renamed from: b */
    private String f13279b;

    /* renamed from: a */
    private Method f13278a = null;

    /* renamed from: c */
    private HostnameVerifier f13280c = HttpsURLConnection.getDefaultHostnameVerifier();

    public C3222f(String str) {
        this.f13279b = str;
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
        C3234h.m15806g("", "peerHost", this.f13279b, "host", str, IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, Integer.valueOf(i), "autoClose", Boolean.valueOf(z));
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 24) {
            sSLCertificateSocketFactory.setTrustManagers(C3223g.m15840a());
        } else {
            sSLCertificateSocketFactory.setTrustManagers(C3219c.m15854a());
        }
        C3234h.m15808e("", "createSocket");
        if (i2 < 23) {
            InetAddress inetAddress = socket.getInetAddress();
            if (z) {
                socket.close();
            }
            createSocket = sSLCertificateSocketFactory.createSocket(inetAddress, i);
        } else {
            createSocket = sSLCertificateSocketFactory.createSocket(socket, this.f13279b, i, true);
        }
        SSLSocket sSLSocket = (SSLSocket) createSocket;
        C3234h.m15808e("", "createSocket end");
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        if (i2 >= 17) {
            sSLCertificateSocketFactory.setHostname(sSLSocket, this.f13279b);
        } else {
            try {
                if (this.f13278a == null) {
                    Method method = sSLSocket.getClass().getMethod("setHostname", String.class);
                    this.f13278a = method;
                    method.setAccessible(true);
                }
                this.f13278a.invoke(sSLSocket, this.f13279b);
            } catch (Exception e) {
                C3234h.m15808e("", "SNI not useable", e);
            }
        }
        SSLSession session = sSLSocket.getSession();
        if (this.f13280c.verify(this.f13279b, session)) {
            C3234h.m15806g("", "SSLSession PeerHost", session.getPeerHost());
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + this.f13279b);
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f13279b) || !(obj instanceof C3222f)) {
            return false;
        }
        String str = ((C3222f) obj).f13279b;
        if (!TextUtils.isEmpty(str)) {
            return this.f13279b.equals(str);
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
