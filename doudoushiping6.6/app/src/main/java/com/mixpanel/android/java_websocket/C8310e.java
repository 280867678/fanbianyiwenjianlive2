package com.mixpanel.android.java_websocket;

import android.annotation.SuppressLint;
import com.alipay.sdk.util.C2794j;
import com.mixpanel.android.java_websocket.WebSocket;
import com.mixpanel.android.java_websocket.drafts.C8307a;
import com.mixpanel.android.java_websocket.drafts.C8308b;
import com.mixpanel.android.java_websocket.drafts.C8309c;
import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.drafts.Draft_10;
import com.mixpanel.android.java_websocket.exceptions.IncompleteHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.WebsocketNotConnectedException;
import com.mixpanel.android.java_websocket.framing.AbstractC8312a;
import com.mixpanel.android.java_websocket.framing.C8313b;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p275c.C8305b;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@SuppressLint({"Assert"})
/* renamed from: com.mixpanel.android.java_websocket.e */
/* loaded from: classes3.dex */
public class C8310e implements WebSocket {

    /* renamed from: f */
    public SelectionKey f26658f;

    /* renamed from: g */
    public ByteChannel f26659g;

    /* renamed from: h */
    public final BlockingQueue<ByteBuffer> f26660h;

    /* renamed from: i */
    public final BlockingQueue<ByteBuffer> f26661i;

    /* renamed from: k */
    private volatile boolean f26662k;

    /* renamed from: l */
    private WebSocket.READYSTATE f26663l;

    /* renamed from: m */
    private final AbstractC8311f f26664m;

    /* renamed from: n */
    private List<Draft> f26665n;

    /* renamed from: o */
    private Draft f26666o;

    /* renamed from: p */
    private WebSocket.Role f26667p;

    /* renamed from: q */
    private Framedata.Opcode f26668q;

    /* renamed from: r */
    private ByteBuffer f26669r;

    /* renamed from: s */
    private AbstractC8291a f26670s;

    /* renamed from: t */
    private String f26671t;

    /* renamed from: u */
    private Integer f26672u;

    /* renamed from: v */
    private Boolean f26673v;

    /* renamed from: w */
    private String f26674w;

    /* renamed from: j */
    static final /* synthetic */ boolean f26657j = !C8310e.class.desiredAssertionStatus();

    /* renamed from: c */
    public static int f26654c = 16384;

    /* renamed from: d */
    public static boolean f26655d = false;

    /* renamed from: e */
    public static final List<Draft> f26656e = new ArrayList(4);

    static {
        f26656e.add(new C8307a());
        f26656e.add(new Draft_10());
        f26656e.add(new C8309c());
        f26656e.add(new C8308b());
    }

    public C8310e(AbstractC8311f fVar, List<Draft> list) {
        this(fVar, (Draft) null);
        this.f26667p = WebSocket.Role.SERVER;
        if (list == null || list.isEmpty()) {
            this.f26665n = f26656e;
        } else {
            this.f26665n = list;
        }
    }

    public C8310e(AbstractC8311f fVar, Draft draft) {
        this.f26662k = false;
        this.f26663l = WebSocket.READYSTATE.NOT_YET_CONNECTED;
        this.f26666o = null;
        this.f26668q = null;
        this.f26669r = ByteBuffer.allocate(0);
        this.f26670s = null;
        this.f26671t = null;
        this.f26672u = null;
        this.f26673v = null;
        this.f26674w = null;
        if (fVar == null || (draft == null && this.f26667p == WebSocket.Role.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.f26660h = new LinkedBlockingQueue();
        this.f26661i = new LinkedBlockingQueue();
        this.f26664m = fVar;
        this.f26667p = WebSocket.Role.CLIENT;
        if (draft != null) {
            this.f26666o = draft.mo43153c();
        }
    }

    @Deprecated
    public C8310e(AbstractC8311f fVar, Draft draft, Socket socket) {
        this(fVar, draft);
    }

    @Deprecated
    public C8310e(AbstractC8311f fVar, List<Draft> list, Socket socket) {
        this(fVar, list);
    }

    /* renamed from: b */
    public void m43131b(ByteBuffer byteBuffer) {
        if (f26657j || byteBuffer.hasRemaining()) {
            if (f26655d) {
                PrintStream printStream = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append("process(");
                sb.append(byteBuffer.remaining());
                sb.append("): {");
                sb.append(byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
                sb.append(C2794j.f5766d);
                printStream.println(sb.toString());
            }
            if (this.f26663l != WebSocket.READYSTATE.NOT_YET_CONNECTED) {
                m43126d(byteBuffer);
            } else if (m43128c(byteBuffer)) {
                if (!f26657j && this.f26669r.hasRemaining() == byteBuffer.hasRemaining() && byteBuffer.hasRemaining()) {
                    throw new AssertionError();
                } else if (byteBuffer.hasRemaining()) {
                    m43126d(byteBuffer);
                } else if (this.f26669r.hasRemaining()) {
                    m43126d(this.f26669r);
                }
            }
            if (!f26657j && !mo43121g() && !mo43120h() && byteBuffer.hasRemaining()) {
                throw new AssertionError();
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c4  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m43128c(java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.java_websocket.C8310e.m43128c(java.nio.ByteBuffer):boolean");
    }

    /* renamed from: d */
    private void m43126d(ByteBuffer byteBuffer) {
        try {
        } catch (InvalidDataException e) {
            this.f26664m.mo43105a(this, e);
            m43142a(e);
            return;
        }
        for (Framedata framedata : this.f26666o.mo43152c(byteBuffer)) {
            if (f26655d) {
                PrintStream printStream = System.out;
                printStream.println("matched frame: " + framedata);
            }
            Framedata.Opcode f = framedata.mo43083f();
            boolean d = framedata.mo43085d();
            if (f == Framedata.Opcode.CLOSING) {
                int i = 1005;
                String str = "";
                if (framedata instanceof AbstractC8312a) {
                    AbstractC8312a aVar = (AbstractC8312a) framedata;
                    i = aVar.mo43096a();
                    str = aVar.mo43094b();
                }
                if (this.f26663l == WebSocket.READYSTATE.CLOSING) {
                    m43146a(i, str, true);
                } else if (this.f26666o.mo43154b() == Draft.CloseHandshakeType.TWOWAY) {
                    m43129c(i, str, true);
                } else {
                    m43132b(i, str, false);
                }
            } else if (f == Framedata.Opcode.PING) {
                this.f26664m.mo43100b(this, framedata);
            } else if (f == Framedata.Opcode.PONG) {
                this.f26664m.mo43098c(this, framedata);
            } else {
                if (d && f != Framedata.Opcode.CONTINUOUS) {
                    if (this.f26668q == null) {
                        if (f == Framedata.Opcode.TEXT) {
                            try {
                                this.f26664m.mo43104a(this, C8305b.m43191a(framedata.mo43086c()));
                            } catch (RuntimeException e2) {
                                this.f26664m.mo43105a(this, e2);
                            }
                        } else if (f == Framedata.Opcode.BINARY) {
                            try {
                                this.f26664m.mo43103a(this, framedata.mo43086c());
                            } catch (RuntimeException e3) {
                                this.f26664m.mo43105a(this, e3);
                            }
                        } else {
                            throw new InvalidDataException(1002, "non control or continious frame expected");
                        }
                        this.f26664m.mo43105a(this, e);
                        m43142a(e);
                        return;
                    }
                    throw new InvalidDataException(1002, "Continuous frame sequence not completed.");
                }
                if (f != Framedata.Opcode.CONTINUOUS) {
                    if (this.f26668q == null) {
                        this.f26668q = f;
                    } else {
                        throw new InvalidDataException(1002, "Previous continuous frame sequence not completed.");
                    }
                } else if (d) {
                    if (this.f26668q != null) {
                        this.f26668q = null;
                    } else {
                        throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
                    }
                } else if (this.f26668q == null) {
                    throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
                }
                try {
                    this.f26664m.mo43106a(this, framedata);
                } catch (RuntimeException e4) {
                    this.f26664m.mo43105a(this, e4);
                }
            }
        }
    }

    /* renamed from: c */
    private void m43129c(int i, String str, boolean z) {
        if (this.f26663l != WebSocket.READYSTATE.CLOSING && this.f26663l != WebSocket.READYSTATE.CLOSED) {
            if (this.f26663l == WebSocket.READYSTATE.OPEN) {
                if (i != 1006) {
                    if (this.f26666o.mo43154b() != Draft.CloseHandshakeType.NONE) {
                        try {
                            if (!z) {
                                try {
                                    this.f26664m.mo43112a(this, i, str);
                                } catch (RuntimeException e) {
                                    this.f26664m.mo43105a(this, e);
                                }
                            }
                            mo43140a(new C8313b(i, str));
                        } catch (InvalidDataException e2) {
                            this.f26664m.mo43105a(this, e2);
                            m43132b(1006, "generated frame is invalid", false);
                        }
                    }
                    m43132b(i, str, z);
                } else if (f26657j || !z) {
                    this.f26663l = WebSocket.READYSTATE.CLOSING;
                    m43132b(i, str, false);
                    return;
                } else {
                    throw new AssertionError();
                }
            } else if (i != -3) {
                m43132b(-1, str, false);
            } else if (f26657j || z) {
                m43132b(-3, str, true);
            } else {
                throw new AssertionError();
            }
            if (i == 1002) {
                m43132b(i, str, z);
            }
            this.f26663l = WebSocket.READYSTATE.CLOSING;
            this.f26669r = null;
        }
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43147a(int i, String str) {
        m43129c(i, str, false);
    }

    /* renamed from: a */
    protected synchronized void m43146a(int i, String str, boolean z) {
        if (this.f26663l != WebSocket.READYSTATE.CLOSED) {
            if (this.f26658f != null) {
                this.f26658f.cancel();
            }
            if (this.f26659g != null) {
                try {
                    this.f26659g.close();
                } catch (IOException e) {
                    this.f26664m.mo43105a(this, e);
                }
            }
            try {
                this.f26664m.mo43111a(this, i, str, z);
            } catch (RuntimeException e2) {
                this.f26664m.mo43105a(this, e2);
            }
            if (this.f26666o != null) {
                this.f26666o.mo43167a();
            }
            this.f26670s = null;
            this.f26663l = WebSocket.READYSTATE.CLOSED;
            this.f26660h.clear();
        }
    }

    /* renamed from: a */
    protected void m43145a(int i, boolean z) {
        m43146a(i, "", z);
    }

    /* renamed from: m */
    public void m43115m() {
        if (this.f26673v != null) {
            m43146a(this.f26672u.intValue(), this.f26671t, this.f26673v.booleanValue());
            return;
        }
        throw new IllegalStateException("this method must be used in conjuction with flushAndClose");
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: b */
    public void mo43133b(int i, String str) {
        m43146a(i, str, false);
    }

    /* renamed from: b */
    protected synchronized void m43132b(int i, String str, boolean z) {
        if (!this.f26662k) {
            this.f26672u = Integer.valueOf(i);
            this.f26671t = str;
            this.f26673v = Boolean.valueOf(z);
            this.f26662k = true;
            this.f26664m.mo43102b(this);
            try {
                this.f26664m.mo43101b(this, i, str, z);
            } catch (RuntimeException e) {
                this.f26664m.mo43105a(this, e);
            }
            if (this.f26666o != null) {
                this.f26666o.mo43167a();
            }
            this.f26670s = null;
        }
    }

    /* renamed from: n */
    public void m43114n() {
        if (mo43117k() == WebSocket.READYSTATE.NOT_YET_CONNECTED) {
            m43145a(-1, true);
        } else if (this.f26662k) {
            m43146a(this.f26672u.intValue(), this.f26671t, this.f26673v.booleanValue());
        } else if (this.f26666o.mo43154b() == Draft.CloseHandshakeType.NONE) {
            m43145a(1000, true);
        } else if (this.f26666o.mo43154b() != Draft.CloseHandshakeType.ONEWAY) {
            m43145a(1006, true);
        } else if (this.f26667p == WebSocket.Role.SERVER) {
            m43145a(1006, true);
        } else {
            m43145a(1000, true);
        }
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43148a(int i) {
        m43129c(i, "", false);
    }

    /* renamed from: a */
    public void m43142a(InvalidDataException invalidDataException) {
        m43129c(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43139a(String str) throws WebsocketNotConnectedException {
        if (str != null) {
            m43137a(this.f26666o.mo43166a(str, this.f26667p == WebSocket.Role.CLIENT));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43138a(ByteBuffer byteBuffer) throws IllegalArgumentException, WebsocketNotConnectedException {
        if (byteBuffer != null) {
            m43137a(this.f26666o.mo43165a(byteBuffer, this.f26667p == WebSocket.Role.CLIENT));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43135a(byte[] bArr) throws IllegalArgumentException, WebsocketNotConnectedException {
        mo43138a(ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    private void m43137a(Collection<Framedata> collection) {
        if (mo43123f()) {
            for (Framedata framedata : collection) {
                mo43140a(framedata);
            }
            return;
        }
        throw new WebsocketNotConnectedException();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43141a(Framedata.Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        m43137a(this.f26666o.m43178a(opcode, byteBuffer, z));
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43140a(Framedata framedata) {
        if (f26655d) {
            PrintStream printStream = System.out;
            printStream.println("send frame: " + framedata);
        }
        m43122f(this.f26666o.mo43157a(framedata));
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: b */
    public boolean mo43134b() {
        return !this.f26660h.isEmpty();
    }

    /* renamed from: e */
    private Draft.HandshakeState m43124e(ByteBuffer byteBuffer) throws IncompleteHandshakeException {
        byteBuffer.mark();
        if (byteBuffer.limit() > Draft.f26634c.length) {
            return Draft.HandshakeState.NOT_MATCHED;
        }
        if (byteBuffer.limit() >= Draft.f26634c.length) {
            int i = 0;
            while (byteBuffer.hasRemaining()) {
                if (Draft.f26634c[i] != byteBuffer.get()) {
                    byteBuffer.reset();
                    return Draft.HandshakeState.NOT_MATCHED;
                }
                i++;
            }
            return Draft.HandshakeState.MATCHED;
        }
        throw new IncompleteHandshakeException(Draft.f26634c.length);
    }

    /* renamed from: a */
    public void m43144a(AbstractC8292b bVar) throws InvalidHandshakeException {
        if (f26657j || this.f26663l != WebSocket.READYSTATE.CONNECTING) {
            this.f26670s = this.f26666o.mo43158a(bVar);
            this.f26674w = bVar.mo43238a();
            if (f26657j || this.f26674w != null) {
                try {
                    this.f26664m.mo43110a((WebSocket) this, this.f26670s);
                    m43136a(this.f26666o.m43180a(this.f26670s, this.f26667p));
                } catch (InvalidDataException unused) {
                    throw new InvalidHandshakeException("Handshake data rejected by client.");
                } catch (RuntimeException e) {
                    this.f26664m.mo43105a(this, e);
                    throw new InvalidHandshakeException("rejected because of" + e);
                }
            } else {
                throw new AssertionError();
            }
        } else {
            throw new AssertionError("shall only be called once");
        }
    }

    /* renamed from: f */
    private void m43122f(ByteBuffer byteBuffer) {
        if (f26655d) {
            PrintStream printStream = System.out;
            StringBuilder sb = new StringBuilder();
            sb.append("write(");
            sb.append(byteBuffer.remaining());
            sb.append("): {");
            sb.append(byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
            sb.append(C2794j.f5766d);
            printStream.println(sb.toString());
        }
        this.f26660h.add(byteBuffer);
        this.f26664m.mo43102b(this);
    }

    /* renamed from: a */
    private void m43136a(List<ByteBuffer> list) {
        for (ByteBuffer byteBuffer : list) {
            m43122f(byteBuffer);
        }
    }

    /* renamed from: a */
    private void m43143a(AbstractC8296f fVar) {
        if (f26655d) {
            PrintStream printStream = System.out;
            printStream.println("open using draft: " + this.f26666o.getClass().getSimpleName());
        }
        this.f26663l = WebSocket.READYSTATE.OPEN;
        try {
            this.f26664m.mo43108a(this, fVar);
        } catch (RuntimeException e) {
            this.f26664m.mo43105a(this, e);
        }
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: e */
    public boolean mo43125e() {
        if (f26657j || !this.f26662k || this.f26663l == WebSocket.READYSTATE.CONNECTING) {
            return this.f26663l == WebSocket.READYSTATE.CONNECTING;
        }
        throw new AssertionError();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: f */
    public boolean mo43123f() {
        if (f26657j || this.f26663l != WebSocket.READYSTATE.OPEN || !this.f26662k) {
            return this.f26663l == WebSocket.READYSTATE.OPEN;
        }
        throw new AssertionError();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: g */
    public boolean mo43121g() {
        return this.f26663l == WebSocket.READYSTATE.CLOSING;
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: h */
    public boolean mo43120h() {
        return this.f26662k;
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: i */
    public boolean mo43119i() {
        return this.f26663l == WebSocket.READYSTATE.CLOSED;
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: k */
    public WebSocket.READYSTATE mo43117k() {
        return this.f26663l;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return super.toString();
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: c */
    public InetSocketAddress mo43130c() {
        return this.f26664m.mo43097d(this);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: d */
    public InetSocketAddress mo43127d() {
        return this.f26664m.mo43099c(this);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: j */
    public Draft mo43118j() {
        return this.f26666o;
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: a */
    public void mo43149a() {
        mo43148a(1000);
    }

    @Override // com.mixpanel.android.java_websocket.WebSocket
    /* renamed from: l */
    public String mo43116l() {
        return this.f26674w;
    }
}
