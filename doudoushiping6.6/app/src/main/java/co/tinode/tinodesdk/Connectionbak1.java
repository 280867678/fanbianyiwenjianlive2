package co.tinode.tinodesdk;

import android.util.Log;
import java.io.IOException;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.java_websocket.drafts.C21152a;
import org.java_websocket.p582a.AbstractRunnableC21131b;
import org.java_websocket.p584c.AbstractC21147h;

/* loaded from: classes2.dex */
public class Connectionbak1 {
    private static int CONNECTION_TIMEOUT = 3000;
    private static final String TAG = "Connection";
    private boolean autoreconnect;
    private final ExpBackoff backoff = new ExpBackoff();
    private String mApiKey;
    private URI mEndpoint;
    private WsListener mListener;
    private AbstractRunnableC21131b mWsClient;
    private Boolean reconnecting;
    private boolean useTls;

    protected Connectionbak1(URI uri, String str, WsListener wsListener) {
        this.mEndpoint = uri;
        this.mApiKey = str;
        String path = uri.getPath();
        boolean z = true;
        if (path.equals("")) {
            path = "/";
        } else if (path.lastIndexOf("/") != path.length() - 1) {
            path = path + "/";
        }
        String str2 = path + "channels";
        String scheme = uri.getScheme();
        if (!scheme.equals("wss") && !scheme.equals("https")) {
            z = false;
        }
        this.useTls = z;
        int port = uri.getPort();
        try {
            this.mEndpoint = new URI(scheme, uri.getUserInfo(), uri.getHost(), port < 0 ? this.useTls ? 443 : 80 : port, str2, uri.getQuery(), uri.getFragment());
            this.mListener = wsListener;
            this.reconnecting = false;
            this.autoreconnect = false;
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    public Boolean getReconnecting() {
        return this.reconnecting;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void socketConnectionRunnable(AbstractRunnableC21131b bVar) {
        try {
            if (this.useTls) {
                bVar.connectBlocking();
                HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
                SSLSession session = ((SSLSocket) bVar.getSocket()).getSession();
                if (defaultHostnameVerifier.verify("ws.hcndjj.life", session)) {
                    Log.e("Client", "Success成功");
                } else {
                    Log.e("Client", "Expected echo.websocket.org, found " + session.getPeerPrincipal());
                    throw new SSLHandshakeException("Expected websocket.org, found " + session.getPeerPrincipal());
                }
            }
            bVar.connect();
            this.mWsClient = bVar;
        } catch (IOException | InterruptedException e) {
            Log.d("Connection", "socketConnectionRunnable exception!", e);
            WsListener wsListener = this.mListener;
            if (wsListener != null) {
                wsListener.onError(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectSocket(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("X-Tinode-APIKey", this.mApiKey);
        final TinodeWSClient tinodeWSClient = new TinodeWSClient(this.mEndpoint, hashMap, CONNECTION_TIMEOUT);
        if (z) {
            socketConnectionRunnable(tinodeWSClient);
        } else {
            new Thread(new Runnable() { // from class: co.tinode.tinodesdk.Connectionbak1.1
                @Override // java.lang.Runnable
                public void run() {
                    Connectionbak1.this.socketConnectionRunnable(tinodeWSClient);
                }
            }).start();
        }
    }

    public boolean connect(boolean z) throws IOException {
        this.autoreconnect = z;
        if (!z || !this.reconnecting.booleanValue()) {
            connectSocket(false);
            return true;
        }
        this.backoff.wakeUp();
        return true;
    }

    public void disconnect() {
        AbstractRunnableC21131b bVar = this.mWsClient;
        if (bVar != null) {
            bVar.close();
        }
        if (this.autoreconnect) {
            this.autoreconnect = false;
            this.backoff.wakeUp();
        }
    }

    public boolean isConnected() {
        AbstractRunnableC21131b bVar = this.mWsClient;
        return bVar != null && bVar.isOpen();
    }

    public void send(String str) {
        this.mWsClient.send(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class TinodeWSClient extends AbstractRunnableC21131b {
        TinodeWSClient(URI uri, Map<String, String> map, int i) {
            super(uri, new C21152a(), map, i);
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onOpen(AbstractC21147h hVar) {
            try {
                getSocket().setSoTimeout(0);
            } catch (SocketException unused) {
            }
            Connectionbak1.this.backoff.reset();
            boolean booleanValue = Connectionbak1.this.reconnecting.booleanValue();
            Connectionbak1.this.reconnecting = false;
            if (Connectionbak1.this.mListener != null) {
                Connectionbak1.this.mListener.onConnect(booleanValue);
            }
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onMessage(String str) {
            Connectionbak1.this.mListener.onMessage(str);
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onMessage(ByteBuffer byteBuffer) {
            Log.e("Connection", "binary message received (should not happen)");
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onClose(int i, String str, boolean z) {
            Log.d("Connection", "onDisconnected for '" + str + "' (" + i + "); reconnecting=" + Connectionbak1.this.reconnecting);
            if (!Connectionbak1.this.reconnecting.booleanValue()) {
                Connectionbak1 connectionbak1 = Connectionbak1.this;
                connectionbak1.reconnecting = Boolean.valueOf(connectionbak1.autoreconnect);
                if (Connectionbak1.this.mListener != null) {
                    Connectionbak1.this.mListener.onDisconnect(z, i, str);
                }
                Connectionbak1.this.mWsClient = null;
                if (Connectionbak1.this.autoreconnect) {
                    new Thread(new Runnable() { // from class: co.tinode.tinodesdk.Connectionbak1.TinodeWSClient.1
                        @Override // java.lang.Runnable
                        public void run() {
                            while (!Connectionbak1.this.isConnected()) {
                                Connectionbak1.this.backoff.doSleep();
                                if (!Connectionbak1.this.autoreconnect || Connectionbak1.this.isConnected()) {
                                    Connectionbak1.this.reconnecting = false;
                                    return;
                                }
                                Connectionbak1.this.connectSocket(true);
                            }
                        }
                    }).start();
                }
            }
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onError(Exception exc) {
            Connectionbak1.this.mListener.onError(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class WsListener {
        protected void onConnect(boolean z) {
        }

        protected void onDisconnect(boolean z, int i, String str) {
        }

        protected void onError(Exception exc) {
        }

        protected void onMessage(String str) {
        }

        WsListener() {
        }
    }
}
