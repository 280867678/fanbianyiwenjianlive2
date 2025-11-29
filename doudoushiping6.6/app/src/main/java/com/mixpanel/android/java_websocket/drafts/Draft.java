package com.mixpanel.android.java_websocket.drafts;

import com.mixpanel.android.java_websocket.WebSocket;
import com.mixpanel.android.java_websocket.exceptions.IncompleteHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.LimitExedeedException;
import com.mixpanel.android.java_websocket.framing.C8315d;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8293c;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.AbstractC8299i;
import com.mixpanel.android.java_websocket.p274b.C8294d;
import com.mixpanel.android.java_websocket.p274b.C8295e;
import com.mixpanel.android.java_websocket.p275c.C8305b;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class Draft {

    /* renamed from: a */
    public static int f26632a = 1000;

    /* renamed from: b */
    public static int f26633b = 64;

    /* renamed from: c */
    public static final byte[] f26634c = C8305b.m43192a("<policy-file-request/>\u0000");

    /* renamed from: d */
    protected WebSocket.Role f26635d = null;

    /* renamed from: e */
    protected Framedata.Opcode f26636e = null;

    /* loaded from: classes3.dex */
    public enum CloseHandshakeType {
        NONE,
        ONEWAY,
        TWOWAY
    }

    /* loaded from: classes3.dex */
    public enum HandshakeState {
        MATCHED,
        NOT_MATCHED
    }

    /* renamed from: a */
    public abstract AbstractC8292b mo43158a(AbstractC8292b bVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract AbstractC8293c mo43159a(AbstractC8291a aVar, AbstractC8299i iVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract HandshakeState mo43161a(AbstractC8291a aVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract HandshakeState mo43160a(AbstractC8291a aVar, AbstractC8298h hVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract ByteBuffer mo43157a(Framedata framedata);

    /* renamed from: a */
    public abstract List<Framedata> mo43166a(String str, boolean z);

    /* renamed from: a */
    public abstract List<Framedata> mo43165a(ByteBuffer byteBuffer, boolean z);

    /* renamed from: a */
    public abstract void mo43167a();

    /* renamed from: b */
    public abstract CloseHandshakeType mo43154b();

    /* renamed from: c */
    public abstract Draft mo43153c();

    /* renamed from: c */
    public abstract List<Framedata> mo43152c(ByteBuffer byteBuffer) throws InvalidDataException;

    /* renamed from: a */
    public static ByteBuffer m43177a(ByteBuffer byteBuffer) {
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b = 48;
        while (byteBuffer.hasRemaining()) {
            byte b2 = byteBuffer.get();
            allocate.put(b2);
            if (b == 13 && b2 == 10) {
                allocate.limit(allocate.position() - 2);
                allocate.position(0);
                return allocate;
            }
            b = b2;
        }
        byteBuffer.position(byteBuffer.position() - allocate.position());
        return null;
    }

    /* renamed from: b */
    public static String m43175b(ByteBuffer byteBuffer) {
        ByteBuffer a = m43177a(byteBuffer);
        if (a == null) {
            return null;
        }
        return C8305b.m43189a(a.array(), 0, a.limit());
    }

    /* renamed from: a */
    public static AbstractC8293c m43176a(ByteBuffer byteBuffer, WebSocket.Role role) throws InvalidHandshakeException, IncompleteHandshakeException {
        C8295e eVar;
        String b = m43175b(byteBuffer);
        if (b != null) {
            String[] split = b.split(ConstantUtils.PLACEHOLDER_STR_ONE, 3);
            if (split.length == 3) {
                if (role == WebSocket.Role.CLIENT) {
                    C8295e eVar2 = new C8295e();
                    C8295e eVar3 = eVar2;
                    eVar3.mo43227a(Short.parseShort(split[1]));
                    eVar3.mo43228a(split[2]);
                    eVar = eVar2;
                } else {
                    C8294d dVar = new C8294d();
                    dVar.mo43237a(split[1]);
                    eVar = dVar;
                }
                String b2 = m43175b(byteBuffer);
                while (b2 != null && b2.length() > 0) {
                    String[] split2 = b2.split(C16737c.f52579I, 2);
                    if (split2.length == 2) {
                        eVar.mo43236a(split2[0], split2[1].replaceFirst("^ +", ""));
                        b2 = m43175b(byteBuffer);
                    } else {
                        throw new InvalidHandshakeException("not an http header");
                    }
                }
                if (b2 != null) {
                    return eVar;
                }
                throw new IncompleteHandshakeException();
            }
            throw new InvalidHandshakeException();
        }
        throw new IncompleteHandshakeException(byteBuffer.capacity() + 128);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m43181a(AbstractC8296f fVar) {
        return fVar.mo43234b("Upgrade").equalsIgnoreCase("websocket") && fVar.mo43234b("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    /* renamed from: a */
    public List<Framedata> m43178a(Framedata.Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        if (opcode == Framedata.Opcode.BINARY || opcode == Framedata.Opcode.TEXT || opcode == Framedata.Opcode.TEXT) {
            if (this.f26636e != null) {
                this.f26636e = Framedata.Opcode.CONTINUOUS;
            } else {
                this.f26636e = opcode;
            }
            C8315d dVar = new C8315d(this.f26636e);
            try {
                dVar.mo43089a(byteBuffer);
                dVar.mo43088a(z);
                if (z) {
                    this.f26636e = null;
                } else {
                    this.f26636e = opcode;
                }
                return Collections.singletonList(dVar);
            } catch (InvalidDataException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
    }

    /* renamed from: a */
    public List<ByteBuffer> m43180a(AbstractC8296f fVar, WebSocket.Role role) {
        return m43179a(fVar, role, true);
    }

    /* renamed from: a */
    public List<ByteBuffer> m43179a(AbstractC8296f fVar, WebSocket.Role role, boolean z) {
        StringBuilder sb = new StringBuilder(100);
        if (fVar instanceof AbstractC8291a) {
            sb.append("GET ");
            sb.append(((AbstractC8291a) fVar).mo43238a());
            sb.append(" HTTP/1.1");
        } else if (fVar instanceof AbstractC8298h) {
            sb.append("HTTP/1.1 101 " + ((AbstractC8298h) fVar).mo43230a());
        } else {
            throw new RuntimeException("unknow role");
        }
        sb.append("\r\n");
        Iterator<String> c = fVar.mo43233c();
        while (c.hasNext()) {
            String next = c.next();
            String b = fVar.mo43234b(next);
            sb.append(next);
            sb.append(": ");
            sb.append(b);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] b2 = C8305b.m43187b(sb.toString());
        byte[] d = z ? fVar.mo43231d() : null;
        ByteBuffer allocate = ByteBuffer.allocate((d == null ? 0 : d.length) + b2.length);
        allocate.put(b2);
        if (d != null) {
            allocate.put(d);
        }
        allocate.flip();
        return Collections.singletonList(allocate);
    }

    /* renamed from: d */
    public AbstractC8296f mo43151d(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        return m43176a(byteBuffer, this.f26635d);
    }

    /* renamed from: a */
    public int m43183a(int i) throws LimitExedeedException, InvalidDataException {
        if (i >= 0) {
            return i;
        }
        throw new InvalidDataException(1002, "Negative count");
    }

    /* renamed from: a */
    public void m43182a(WebSocket.Role role) {
        this.f26635d = role;
    }

    /* renamed from: d */
    public WebSocket.Role m43174d() {
        return this.f26635d;
    }
}
