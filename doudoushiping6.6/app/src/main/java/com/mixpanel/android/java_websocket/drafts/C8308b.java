package com.mixpanel.android.java_websocket.drafts;

import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidFrameException;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.LimitExedeedException;
import com.mixpanel.android.java_websocket.exceptions.NotSendableException;
import com.mixpanel.android.java_websocket.framing.C8315d;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8293c;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.AbstractC8299i;
import com.mixpanel.android.java_websocket.p275c.C8305b;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.mixpanel.android.java_websocket.drafts.b */
/* loaded from: classes3.dex */
public class C8308b extends Draft {

    /* renamed from: f */
    public static final byte f26643f = 13;

    /* renamed from: g */
    public static final byte f26644g = 10;

    /* renamed from: h */
    public static final byte f26645h = 0;

    /* renamed from: i */
    public static final byte f26646i = -1;

    /* renamed from: l */
    protected ByteBuffer f26649l;

    /* renamed from: j */
    protected boolean f26647j = false;

    /* renamed from: k */
    protected List<Framedata> f26648k = new LinkedList();

    /* renamed from: m */
    private final SecureRandom f26650m = new SecureRandom();

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43160a(AbstractC8291a aVar, AbstractC8298h hVar) {
        return (!aVar.mo43234b("WebSocket-Origin").equals(hVar.mo43234b("Origin")) || !m43181a(hVar)) ? Draft.HandshakeState.NOT_MATCHED : Draft.HandshakeState.MATCHED;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43161a(AbstractC8291a aVar) {
        if (!aVar.mo43232c("Origin") || !m43181a((AbstractC8296f) aVar)) {
            return Draft.HandshakeState.NOT_MATCHED;
        }
        return Draft.HandshakeState.MATCHED;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public ByteBuffer mo43157a(Framedata framedata) {
        if (framedata.mo43083f() == Framedata.Opcode.TEXT) {
            ByteBuffer c = framedata.mo43086c();
            ByteBuffer allocate = ByteBuffer.allocate(c.remaining() + 2);
            allocate.put((byte) 0);
            c.mark();
            allocate.put(c);
            c.reset();
            allocate.put((byte) -1);
            allocate.flip();
            return allocate;
        }
        throw new RuntimeException("only text frames supported");
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public List<Framedata> mo43165a(ByteBuffer byteBuffer, boolean z) {
        throw new RuntimeException("not yet implemented");
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public List<Framedata> mo43166a(String str, boolean z) {
        C8315d dVar = new C8315d();
        try {
            dVar.mo43089a(ByteBuffer.wrap(C8305b.m43192a(str)));
            dVar.mo43088a(true);
            dVar.mo43091a(Framedata.Opcode.TEXT);
            dVar.mo43087b(z);
            return Collections.singletonList(dVar);
        } catch (InvalidDataException e) {
            throw new NotSendableException(e);
        }
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8292b mo43158a(AbstractC8292b bVar) throws InvalidHandshakeException {
        bVar.mo43236a("Upgrade", "WebSocket");
        bVar.mo43236a("Connection", "Upgrade");
        if (!bVar.mo43232c("Origin")) {
            bVar.mo43236a("Origin", "random" + this.f26650m.nextInt());
        }
        return bVar;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8293c mo43159a(AbstractC8291a aVar, AbstractC8299i iVar) throws InvalidHandshakeException {
        iVar.mo43228a("Web Socket Protocol Handshake");
        iVar.mo43236a("Upgrade", "WebSocket");
        iVar.mo43236a("Connection", aVar.mo43234b("Connection"));
        iVar.mo43236a("WebSocket-Origin", aVar.mo43234b("Origin"));
        iVar.mo43236a("WebSocket-Location", "ws://" + aVar.mo43234b("Host") + aVar.mo43238a());
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public List<Framedata> m43163e(ByteBuffer byteBuffer) throws InvalidDataException {
        while (byteBuffer.hasRemaining()) {
            byte b = byteBuffer.get();
            if (b == 0) {
                if (!this.f26647j) {
                    this.f26647j = true;
                } else {
                    throw new InvalidFrameException("unexpected START_OF_FRAME");
                }
            } else if (b == -1) {
                if (this.f26647j) {
                    ByteBuffer byteBuffer2 = this.f26649l;
                    if (byteBuffer2 != null) {
                        byteBuffer2.flip();
                        C8315d dVar = new C8315d();
                        dVar.mo43089a(this.f26649l);
                        dVar.mo43088a(true);
                        dVar.mo43091a(Framedata.Opcode.TEXT);
                        this.f26648k.add(dVar);
                        this.f26649l = null;
                        byteBuffer.mark();
                    }
                    this.f26647j = false;
                } else {
                    throw new InvalidFrameException("unexpected END_OF_FRAME");
                }
            } else if (!this.f26647j) {
                return null;
            } else {
                ByteBuffer byteBuffer3 = this.f26649l;
                if (byteBuffer3 == null) {
                    this.f26649l = m43164e();
                } else if (!byteBuffer3.hasRemaining()) {
                    this.f26649l = m43162f(this.f26649l);
                }
                this.f26649l.put(b);
            }
        }
        List<Framedata> list = this.f26648k;
        this.f26648k = new LinkedList();
        return list;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public List<Framedata> mo43152c(ByteBuffer byteBuffer) throws InvalidDataException {
        List<Framedata> e = m43163e(byteBuffer);
        if (e != null) {
            return e;
        }
        throw new InvalidDataException(1002);
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public void mo43167a() {
        this.f26647j = false;
        this.f26649l = null;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: b */
    public Draft.CloseHandshakeType mo43154b() {
        return Draft.CloseHandshakeType.NONE;
    }

    /* renamed from: e */
    public ByteBuffer m43164e() {
        return ByteBuffer.allocate(f26633b);
    }

    /* renamed from: f */
    public ByteBuffer m43162f(ByteBuffer byteBuffer) throws LimitExedeedException, InvalidDataException {
        byteBuffer.flip();
        ByteBuffer allocate = ByteBuffer.allocate(m43183a(byteBuffer.capacity() * 2));
        allocate.put(byteBuffer);
        return allocate;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public Draft mo43153c() {
        return new C8308b();
    }
}
