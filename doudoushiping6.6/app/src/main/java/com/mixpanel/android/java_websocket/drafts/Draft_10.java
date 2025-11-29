package com.mixpanel.android.java_websocket.drafts;

import android.annotation.SuppressLint;
import com.mixpanel.android.java_websocket.WebSocket;
import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidFrameException;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.LimitExedeedException;
import com.mixpanel.android.java_websocket.exceptions.NotSendableException;
import com.mixpanel.android.java_websocket.framing.AbstractC8314c;
import com.mixpanel.android.java_websocket.framing.C8313b;
import com.mixpanel.android.java_websocket.framing.C8315d;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8293c;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.AbstractC8299i;
import com.mixpanel.android.java_websocket.p275c.C8301a;
import com.mixpanel.android.java_websocket.p275c.C8305b;
import com.one.cucumber.constants.AbstractC8888a;
import com.umeng.commonsdk.proguard.C16075n;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.C19592n;

@SuppressLint({"Assert", "UseValueOf"})
/* loaded from: classes3.dex */
public class Draft_10 extends Draft {

    /* renamed from: f */
    static final /* synthetic */ boolean f26639f = !Draft_10.class.desiredAssertionStatus();

    /* renamed from: g */
    private ByteBuffer f26640g;

    /* renamed from: h */
    private Framedata f26641h = null;

    /* renamed from: i */
    private final SecureRandom f26642i = new SecureRandom();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class IncompleteException extends Throwable {
        private static final long serialVersionUID = 7330519489840500997L;
        private int preferedsize;

        public IncompleteException(int i) {
            this.preferedsize = i;
        }

        public int getPreferedSize() {
            return this.preferedsize;
        }
    }

    /* renamed from: b */
    public static int m43169b(AbstractC8296f fVar) {
        String b = fVar.mo43234b("Sec-WebSocket-Version");
        if (b.length() > 0) {
            try {
                return new Integer(b.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43160a(AbstractC8291a aVar, AbstractC8298h hVar) throws InvalidHandshakeException {
        if (!aVar.mo43232c("Sec-WebSocket-Key") || !hVar.mo43232c("Sec-WebSocket-Accept")) {
            return Draft.HandshakeState.NOT_MATCHED;
        }
        if (m43170a(aVar.mo43234b("Sec-WebSocket-Key")).equals(hVar.mo43234b("Sec-WebSocket-Accept"))) {
            return Draft.HandshakeState.MATCHED;
        }
        return Draft.HandshakeState.NOT_MATCHED;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43161a(AbstractC8291a aVar) throws InvalidHandshakeException {
        int b = m43169b(aVar);
        if (b == 7 || b == 8) {
            return m43181a((AbstractC8296f) aVar) ? Draft.HandshakeState.MATCHED : Draft.HandshakeState.NOT_MATCHED;
        }
        return Draft.HandshakeState.NOT_MATCHED;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public ByteBuffer mo43157a(Framedata framedata) {
        ByteBuffer c = framedata.mo43086c();
        int i = 0;
        boolean z = this.f26635d == WebSocket.Role.CLIENT;
        int i2 = c.remaining() <= 125 ? 1 : c.remaining() <= 65535 ? 2 : 8;
        ByteBuffer allocate = ByteBuffer.allocate((i2 > 1 ? i2 + 1 : i2) + 1 + (z ? 4 : 0) + c.remaining());
        byte a = m43171a(framedata.mo43083f());
        boolean d = framedata.mo43085d();
        byte b = C19592n.f60139a;
        allocate.put((byte) (((byte) (d ? -128 : 0)) | a));
        byte[] a2 = m43172a(c.remaining(), i2);
        if (f26639f || a2.length == i2) {
            if (i2 == 1) {
                byte b2 = a2[0];
                if (!z) {
                    b = 0;
                }
                allocate.put((byte) (b2 | b));
            } else if (i2 == 2) {
                if (!z) {
                    b = 0;
                }
                allocate.put((byte) (b | 126));
                allocate.put(a2);
            } else if (i2 == 8) {
                if (!z) {
                    b = 0;
                }
                allocate.put((byte) (b | C19592n.f60140b));
                allocate.put(a2);
            } else {
                throw new RuntimeException("Size representation not supported/specified");
            }
            if (z) {
                ByteBuffer allocate2 = ByteBuffer.allocate(4);
                allocate2.putInt(this.f26642i.nextInt());
                allocate.put(allocate2.array());
                while (c.hasRemaining()) {
                    allocate.put((byte) (c.get() ^ allocate2.get(i % 4)));
                    i++;
                }
            } else {
                allocate.put(c);
            }
            if (f26639f || allocate.remaining() == 0) {
                allocate.flip();
                return allocate;
            }
            throw new AssertionError(allocate.remaining());
        }
        throw new AssertionError();
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public List<Framedata> mo43165a(ByteBuffer byteBuffer, boolean z) {
        C8315d dVar = new C8315d();
        try {
            dVar.mo43089a(byteBuffer);
            dVar.mo43088a(true);
            dVar.mo43091a(Framedata.Opcode.BINARY);
            dVar.mo43087b(z);
            return Collections.singletonList(dVar);
        } catch (InvalidDataException e) {
            throw new NotSendableException(e);
        }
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

    /* renamed from: a */
    private byte m43171a(Framedata.Opcode opcode) {
        if (opcode == Framedata.Opcode.CONTINUOUS) {
            return (byte) 0;
        }
        if (opcode == Framedata.Opcode.TEXT) {
            return (byte) 1;
        }
        if (opcode == Framedata.Opcode.BINARY) {
            return (byte) 2;
        }
        if (opcode == Framedata.Opcode.CLOSING) {
            return (byte) 8;
        }
        if (opcode == Framedata.Opcode.PING) {
            return (byte) 9;
        }
        if (opcode == Framedata.Opcode.PONG) {
            return (byte) 10;
        }
        throw new RuntimeException("Don't know how to handle " + opcode.toString());
    }

    /* renamed from: a */
    private String m43170a(String str) {
        try {
            return C8301a.m43217a(MessageDigest.getInstance("SHA1").digest((str.trim() + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8292b mo43158a(AbstractC8292b bVar) {
        bVar.mo43236a("Upgrade", "websocket");
        bVar.mo43236a("Connection", "Upgrade");
        bVar.mo43236a("Sec-WebSocket-Version", AbstractC8888a.f28878h);
        byte[] bArr = new byte[16];
        this.f26642i.nextBytes(bArr);
        bVar.mo43236a("Sec-WebSocket-Key", C8301a.m43217a(bArr));
        return bVar;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8293c mo43159a(AbstractC8291a aVar, AbstractC8299i iVar) throws InvalidHandshakeException {
        iVar.mo43236a("Upgrade", "websocket");
        iVar.mo43236a("Connection", aVar.mo43234b("Connection"));
        iVar.mo43228a("Switching Protocols");
        String b = aVar.mo43234b("Sec-WebSocket-Key");
        if (b != null) {
            iVar.mo43236a("Sec-WebSocket-Accept", m43170a(b));
            return iVar;
        }
        throw new InvalidHandshakeException("missing Sec-WebSocket-Key");
    }

    /* renamed from: a */
    private byte[] m43172a(long j, int i) {
        byte[] bArr = new byte[i];
        int i2 = (i * 8) - 8;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (j >>> (i2 - (i3 * 8)));
        }
        return bArr;
    }

    /* renamed from: a */
    private Framedata.Opcode m43173a(byte b) throws InvalidFrameException {
        if (b == 0) {
            return Framedata.Opcode.CONTINUOUS;
        }
        if (b == 1) {
            return Framedata.Opcode.TEXT;
        }
        if (b == 2) {
            return Framedata.Opcode.BINARY;
        }
        switch (b) {
            case 8:
                return Framedata.Opcode.CLOSING;
            case 9:
                return Framedata.Opcode.PING;
            case 10:
                return Framedata.Opcode.PONG;
            default:
                throw new InvalidFrameException("unknow optcode " + ((int) b));
        }
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public List<Framedata> mo43152c(ByteBuffer byteBuffer) throws LimitExedeedException, InvalidDataException {
        LinkedList linkedList = new LinkedList();
        if (this.f26640g != null) {
            try {
                byteBuffer.mark();
                int remaining = byteBuffer.remaining();
                int remaining2 = this.f26640g.remaining();
                if (remaining2 > remaining) {
                    this.f26640g.put(byteBuffer.array(), byteBuffer.position(), remaining);
                    byteBuffer.position(byteBuffer.position() + remaining);
                    return Collections.emptyList();
                }
                this.f26640g.put(byteBuffer.array(), byteBuffer.position(), remaining2);
                byteBuffer.position(byteBuffer.position() + remaining2);
                linkedList.add(m43168e((ByteBuffer) this.f26640g.duplicate().position(0)));
                this.f26640g = null;
            } catch (IncompleteException e) {
                this.f26640g.limit();
                ByteBuffer allocate = ByteBuffer.allocate(m43183a(e.getPreferedSize()));
                if (f26639f || allocate.limit() > this.f26640g.limit()) {
                    this.f26640g.rewind();
                    allocate.put(this.f26640g);
                    this.f26640g = allocate;
                    return mo43152c(byteBuffer);
                }
                throw new AssertionError();
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(m43168e(byteBuffer));
            } catch (IncompleteException e2) {
                byteBuffer.reset();
                this.f26640g = ByteBuffer.allocate(m43183a(e2.getPreferedSize()));
                this.f26640g.put(byteBuffer);
            }
        }
        return linkedList;
    }

    /* renamed from: e */
    public Framedata m43168e(ByteBuffer byteBuffer) throws IncompleteException, InvalidDataException {
        AbstractC8314c cVar;
        int remaining = byteBuffer.remaining();
        int i = 2;
        if (remaining >= 2) {
            byte b = byteBuffer.get();
            boolean z = (b >> 8) != 0;
            byte b2 = (byte) ((b & C19592n.f60140b) >> 4);
            if (b2 == 0) {
                byte b3 = byteBuffer.get();
                boolean z2 = (b3 & C19592n.f60139a) != 0;
                int i2 = (byte) (b3 & C19592n.f60140b);
                Framedata.Opcode a = m43173a((byte) (b & C16075n.f50006m));
                if (z || !(a == Framedata.Opcode.PING || a == Framedata.Opcode.PONG || a == Framedata.Opcode.CLOSING)) {
                    if (i2 < 0 || i2 > 125) {
                        if (a == Framedata.Opcode.PING || a == Framedata.Opcode.PONG || a == Framedata.Opcode.CLOSING) {
                            throw new InvalidFrameException("more than 125 octets");
                        } else if (i2 != 126) {
                            i = 10;
                            if (remaining >= 10) {
                                byte[] bArr = new byte[8];
                                for (int i3 = 0; i3 < 8; i3++) {
                                    bArr[i3] = byteBuffer.get();
                                }
                                long longValue = new BigInteger(bArr).longValue();
                                if (longValue <= 2147483647L) {
                                    i2 = (int) longValue;
                                } else {
                                    throw new LimitExedeedException("Payloadsize is to big...");
                                }
                            } else {
                                throw new IncompleteException(10);
                            }
                        } else if (remaining >= 4) {
                            i2 = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
                            i = 4;
                        } else {
                            throw new IncompleteException(4);
                        }
                    }
                    int i4 = i + (z2 ? 4 : 0) + i2;
                    if (remaining >= i4) {
                        ByteBuffer allocate = ByteBuffer.allocate(m43183a(i2));
                        if (z2) {
                            byte[] bArr2 = new byte[4];
                            byteBuffer.get(bArr2);
                            for (int i5 = 0; i5 < i2; i5++) {
                                allocate.put((byte) (byteBuffer.get() ^ bArr2[i5 % 4]));
                            }
                        } else {
                            allocate.put(byteBuffer.array(), byteBuffer.position(), allocate.limit());
                            byteBuffer.position(byteBuffer.position() + allocate.limit());
                        }
                        if (a == Framedata.Opcode.CLOSING) {
                            cVar = new C8313b();
                        } else {
                            cVar = new C8315d();
                            cVar.mo43088a(z);
                            cVar.mo43091a(a);
                        }
                        allocate.flip();
                        cVar.mo43089a(allocate);
                        return cVar;
                    }
                    throw new IncompleteException(i4);
                }
                throw new InvalidFrameException("control frames may no be fragmented");
            }
            throw new InvalidFrameException("bad rsv " + ((int) b2));
        }
        throw new IncompleteException(2);
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public void mo43167a() {
        this.f26640g = null;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public Draft mo43153c() {
        return new Draft_10();
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: b */
    public Draft.CloseHandshakeType mo43154b() {
        return Draft.CloseHandshakeType.TWOWAY;
    }
}
