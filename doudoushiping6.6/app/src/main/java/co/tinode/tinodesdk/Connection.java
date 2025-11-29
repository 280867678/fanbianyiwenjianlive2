package co.tinode.tinodesdk;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.java_websocket.drafts.C21152a;
import org.java_websocket.p582a.AbstractRunnableC21131b;
import org.java_websocket.p584c.AbstractC21147h;

/* loaded from: classes3.dex */
public class Connection {
    private static int CONNECTION_TIMEOUT = 3000;
    private static final String TAG = "co.tinode.tinodesdk.Connection";
    private boolean autoreconnect;
    private final ExpBackoff backoff = new ExpBackoff();
    private String mApiKey;
    private URI mEndpoint;
    private WsListener mListener;
    private AbstractRunnableC21131b mWsClient;
    private Boolean reconnecting;
    private boolean useTls;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class WsListener {
        protected void onConnect(boolean z) {
        }

        protected void onDisconnect(boolean z, int i, String str) {
        }

        protected void onError(Exception exc) {
        }

        protected void onMessage(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Connection(URI uri, String str, WsListener wsListener) {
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
        SSLSocket sSLSocket;
        try {
            SSLSocket sSLSocket2 = null;
            if (this.useTls) {
                if (Build.VERSION.SDK_INT < 23) {
                    SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                    sSLContext.init(null, null, null);
                    sSLSocket = (SSLSocket) new SNISocketFactory(sSLContext.getSocketFactory()).createSocket(this.mEndpoint.getHost(), this.mEndpoint.getPort());
                    sSLSocket.setSoTimeout(CONNECTION_TIMEOUT);
                } else {
                    sSLSocket = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(this.mEndpoint.getHost(), this.mEndpoint.getPort());
                    sSLSocket.setSoTimeout(CONNECTION_TIMEOUT);
                }
                sSLSocket2 = sSLSocket;
                bVar.setSocket(sSLSocket2);
            }
            bVar.connect();
            if (sSLSocket2 != null) {
                String str = "" + sSLSocket2.getSession().getPeerHost();
                if (!str.equals("" + this.mEndpoint.getHost())) {
                    String str2 = "Host '" + str + "' does not match '" + this.mEndpoint.getHost() + "'";
                    bVar.close(-1, "SSL: " + str2);
                    throw new SSLPeerUnverifiedException(str2);
                }
            }
            this.mWsClient = bVar;
        } catch (IOException | KeyManagementException | NoSuchAlgorithmException e) {
            Log.d(TAG, "socketConnectionRunnable exception!", e);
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
            new Thread(new Runnable() { // from class: co.tinode.tinodesdk.Connection.1
                @Override // java.lang.Runnable
                public void run() {
                    Connection.this.socketConnectionRunnable(tinodeWSClient);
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
            Connection.this.backoff.reset();
            boolean booleanValue = Connection.this.reconnecting.booleanValue();
            Connection.this.reconnecting = false;
            if (Connection.this.mListener != null) {
                Connection.this.mListener.onConnect(booleanValue);
            }
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onMessage(String str) {
            Connection.this.mListener.onMessage(str);
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onMessage(ByteBuffer byteBuffer) {
            Log.e(Connection.TAG, "binary message received (should not happen)");
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onClose(int i, String str, boolean z) {
            String str2 = Connection.TAG;
            Log.d(str2, "onDisconnected for '" + str + "' (" + i + "); reconnecting=" + Connection.this.reconnecting);
            if (!Connection.this.reconnecting.booleanValue()) {
                Connection connection = Connection.this;
                connection.reconnecting = Boolean.valueOf(connection.autoreconnect);
                if (Connection.this.mListener != null) {
                    Connection.this.mListener.onDisconnect(z, i, str);
                }
                Connection.this.mWsClient = null;
                if (Connection.this.autoreconnect) {
                    new Thread(new Runnable() { // from class: co.tinode.tinodesdk.Connection.TinodeWSClient.1
                        @Override // java.lang.Runnable
                        public void run() {
                            while (!Connection.this.isConnected()) {
                                Connection.this.backoff.doSleep();
                                if (!Connection.this.autoreconnect || Connection.this.isConnected()) {
                                    Connection.this.reconnecting = false;
                                    return;
                                }
                                Connection.this.connectSocket(true);
                            }
                        }
                    }).start();
                }
            }
        }

        @Override // org.java_websocket.p582a.AbstractRunnableC21131b
        public void onError(Exception exc) {
            Connection.this.mListener.onError(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SNISocketFactory extends SocketFactory {
        SocketFactory mWrapped;

        SNISocketFactory(SocketFactory socketFactory) {
            this.mWrapped = socketFactory;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket() throws IOException {
            return createSocket(Connection.this.mEndpoint.getHost(), Connection.this.mEndpoint.getPort());
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i) throws IOException {
            Socket createSocket = this.mWrapped.createSocket(str, i);
            fixHostname(createSocket);
            return createSocket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
            Socket createSocket = this.mWrapped.createSocket(str, i, inetAddress, i2);
            fixHostname(createSocket);
            return createSocket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
            Socket createSocket = this.mWrapped.createSocket(inetAddress, i);
            fixHostname(createSocket);
            return createSocket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
            Socket createSocket = this.mWrapped.createSocket(inetAddress, i, inetAddress2, i2);
            fixHostname(createSocket);
            return createSocket;
        }

        private void fixHostname(Socket socket) {
            try {
                socket.getClass().getMethod("setHostname", String.class).invoke(socket, Connection.this.mEndpoint.getHost());
            } catch (IllegalAccessException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                Log.w(Connection.TAG, "SNI configuration failed", e);
            }
        }
    }
}
