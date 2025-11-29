package com.mixpanel.android.java_websocket.p273a;

import android.annotation.SuppressLint;
import com.mixpanel.android.java_websocket.AbstractC8300c;
import com.mixpanel.android.java_websocket.C8310e;
import com.mixpanel.android.java_websocket.WebSocket;
import com.mixpanel.android.java_websocket.drafts.C8307a;
import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.C8294d;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.channels.NotYetConnectedException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

@SuppressLint({"Assert"})
/* renamed from: com.mixpanel.android.java_websocket.a.b */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC8287b extends AbstractC8300c implements WebSocket, Runnable {

    /* renamed from: d */
    static final /* synthetic */ boolean f26571d = !AbstractRunnableC8287b.class.desiredAssertionStatus();

    /* renamed from: c */
    protected URI f26572c;

    /* renamed from: e */
    private C8310e f26573e;

    /* renamed from: f */
    private Socket f26574f;

    /* renamed from: g */
    private InputStream f26575g;

    /* renamed from: h */
    private OutputStream f26576h;

    /* renamed from: i */
    private Proxy f26577i;

    /* renamed from: j */
    private Thread f26578j;

    /* renamed from: k */
    private Draft f26579k;

    /* renamed from: l */
    private Map<String, String> f26580l;

    /* renamed from: m */
    private CountDownLatch f26581m;

    /* renamed from: n */
    private CountDownLatch f26582n;

    /* renamed from: o */
    private int f26583o;

    /* renamed from: a */
    public void m43256a(int i, String str, boolean z) {
    }

    /* renamed from: a */
    public abstract void mo42360a(AbstractC8298h hVar);

    /* renamed from: a */
    public abstract void mo42359a(Exception exc);

    /* renamed from: b */
    public abstract void mo42358b(int i, String str, boolean z);

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: b */
    public final void mo43102b(WebSocket webSocket) {
    }

    /* renamed from: b */
    public void m43251b(Framedata framedata) {
    }

    /* renamed from: b */
    public abstract void mo42357b(String str);

    /* renamed from: b */
    public void m43250b(ByteBuffer byteBuffer) {
    }

    /* renamed from: c */
    public void m43249c(int i, String str) {
    }

    public AbstractRunnableC8287b(URI uri) {
        this(uri, new C8307a());
    }

    public AbstractRunnableC8287b(URI uri, Draft draft) {
        this(uri, draft, null, 0);
    }

    public AbstractRunnableC8287b(URI uri, Draft draft, Map<String, String> map, int i) {
        this.f26572c = null;
        this.f26573e = null;
        this.f26574f = null;
        this.f26577i = Proxy.NO_PROXY;
        this.f26581m = new CountDownLatch(1);
        this.f26582n = new CountDownLatch(1);
        this.f26583o = 0;
        if (uri == null) {
            throw new IllegalArgumentException();
        } else if (draft != null) {
            this.f26572c = uri;
            this.f26579k = draft;
            this.f26580l = map;
            this.f26583o = i;
            this.f26573e = new C8310e(this, draft);
        } else {
            throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
        }
    }

    /* renamed from: m */
    public URI m43248m() {
        return this.f26572c;
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: j */
    public Draft mo43118j() {
        return this.f26579k;
    }

    /* renamed from: n */
    public void m43247n() {
        if (this.f26578j == null) {
            this.f26578j = new Thread(this);
            this.f26578j.start();
            return;
        }
        throw new IllegalStateException("WebSocketClient objects are not reuseable");
    }

    /* renamed from: o */
    public boolean m43246o() throws InterruptedException {
        m43247n();
        this.f26581m.await();
        return this.f26573e.mo43123f();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43149a() {
        if (this.f26578j != null) {
            this.f26573e.mo43148a(1000);
        }
    }

    /* renamed from: p */
    public void m43245p() throws InterruptedException {
        mo43149a();
        this.f26582n.await();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43139a(String str) throws NotYetConnectedException {
        this.f26573e.mo43139a(str);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43135a(byte[] bArr) throws NotYetConnectedException {
        this.f26573e.mo43135a(bArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        int read;
        try {
            if (this.f26574f == null) {
                this.f26574f = new Socket(this.f26577i);
            } else if (this.f26574f.isClosed()) {
                throw new IOException();
            }
            if (!this.f26574f.isBound()) {
                this.f26574f.connect(new InetSocketAddress(this.f26572c.getHost(), m43243r()), this.f26583o);
            }
            this.f26575g = this.f26574f.getInputStream();
            this.f26576h = this.f26574f.getOutputStream();
            m43242s();
            this.f26578j = new Thread(new RunnableC8289a());
            this.f26578j.start();
            byte[] bArr = new byte[C8310e.f26654c];
            while (!mo43119i() && (read = this.f26575g.read(bArr)) != -1) {
                try {
                    this.f26573e.m43131b(ByteBuffer.wrap(bArr, 0, read));
                } catch (IOException unused) {
                    this.f26573e.m43114n();
                } catch (RuntimeException e) {
                    mo42359a(e);
                    this.f26573e.mo43133b(1006, e.getMessage());
                }
            }
            this.f26573e.m43114n();
            if (!f26571d && !this.f26574f.isClosed()) {
                throw new AssertionError();
            }
        } catch (Exception e2) {
            mo43105a(this.f26573e, e2);
            this.f26573e.mo43133b(-1, e2.getMessage());
        }
    }

    /* renamed from: r */
    private int m43243r() {
        int port = this.f26572c.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.f26572c.getScheme();
        if (scheme.equals("wss")) {
            return 443;
        }
        if (scheme.equals("ws")) {
            return 80;
        }
        throw new RuntimeException("unkonow scheme" + scheme);
    }

    /* renamed from: s */
    private void m43242s() throws InvalidHandshakeException {
        String path = this.f26572c.getPath();
        String query = this.f26572c.getQuery();
        if (path == null || path.length() == 0) {
            path = "/";
        }
        if (query != null) {
            path = path + "?" + query;
        }
        int r = m43243r();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26572c.getHost());
        sb.append(r != 80 ? C16737c.f52579I + r : "");
        String sb2 = sb.toString();
        C8294d dVar = new C8294d();
        dVar.mo43237a(path);
        dVar.mo43236a("Host", sb2);
        Map<String, String> map = this.f26580l;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dVar.mo43236a(entry.getKey(), entry.getValue());
            }
        }
        this.f26573e.m43144a((AbstractC8292b) dVar);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: k */
    public WebSocket.READYSTATE mo43117k() {
        return this.f26573e.mo43117k();
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public final void mo43104a(WebSocket webSocket, String str) {
        mo42357b(str);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public final void mo43103a(WebSocket webSocket, ByteBuffer byteBuffer) {
        m43250b(byteBuffer);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8300c, com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public void mo43106a(WebSocket webSocket, Framedata framedata) {
        m43251b(framedata);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public final void mo43108a(WebSocket webSocket, AbstractC8296f fVar) {
        this.f26581m.countDown();
        mo42360a((AbstractC8298h) fVar);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public final void mo43111a(WebSocket webSocket, int i, String str, boolean z) {
        this.f26581m.countDown();
        this.f26582n.countDown();
        Thread thread = this.f26578j;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            if (this.f26574f != null) {
                this.f26574f.close();
            }
        } catch (IOException e) {
            mo43105a(this, e);
        }
        mo42358b(i, str, z);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public final void mo43105a(WebSocket webSocket, Exception exc) {
        mo42359a(exc);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public void mo43112a(WebSocket webSocket, int i, String str) {
        m43249c(i, str);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: b */
    public void mo43101b(WebSocket webSocket, int i, String str, boolean z) {
        m43256a(i, str, z);
    }

    /* renamed from: q */
    public WebSocket m43244q() {
        return this.f26573e;
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: c */
    public InetSocketAddress mo43099c(WebSocket webSocket) {
        Socket socket = this.f26574f;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: d */
    public InetSocketAddress mo43097d(WebSocket webSocket) {
        Socket socket = this.f26574f;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }

    /* renamed from: com.mixpanel.android.java_websocket.a.b$a */
    /* loaded from: classes3.dex */
    private class RunnableC8289a implements Runnable {
        private RunnableC8289a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("WebsocketWriteThread");
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer take = AbstractRunnableC8287b.this.f26573e.f26660h.take();
                    AbstractRunnableC8287b.this.f26576h.write(take.array(), 0, take.limit());
                    AbstractRunnableC8287b.this.f26576h.flush();
                } catch (IOException unused) {
                    AbstractRunnableC8287b.this.f26573e.m43114n();
                    return;
                } catch (InterruptedException unused2) {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m43254a(Proxy proxy) {
        if (proxy != null) {
            this.f26577i = proxy;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m43253a(Socket socket) {
        if (this.f26574f == null) {
            this.f26574f = socket;
            return;
        }
        throw new IllegalStateException("socket has already been set");
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43141a(Framedata.Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        this.f26573e.mo43141a(opcode, byteBuffer, z);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: f */
    public boolean mo43123f() {
        return this.f26573e.mo43123f();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: h */
    public boolean mo43120h() {
        return this.f26573e.mo43120h();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: i */
    public boolean mo43119i() {
        return this.f26573e.mo43119i();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: g */
    public boolean mo43121g() {
        return this.f26573e.mo43121g();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: e */
    public boolean mo43125e() {
        return this.f26573e.mo43125e();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: b */
    public boolean mo43134b() {
        return this.f26573e.mo43134b();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43148a(int i) {
        this.f26573e.mo43149a();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43147a(int i, String str) {
        this.f26573e.mo43147a(i, str);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: b */
    public void mo43133b(int i, String str) {
        this.f26573e.mo43133b(i, str);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43138a(ByteBuffer byteBuffer) throws IllegalArgumentException, NotYetConnectedException {
        this.f26573e.mo43138a(byteBuffer);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43140a(Framedata framedata) {
        this.f26573e.mo43140a(framedata);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: d */
    public InetSocketAddress mo43127d() {
        return this.f26573e.mo43127d();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: c */
    public InetSocketAddress mo43130c() {
        return this.f26573e.mo43130c();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: l */
    public String mo43116l() {
        return this.f26572c.getPath();
    }
}
