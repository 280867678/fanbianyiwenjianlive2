package org.java_websocket.drafts;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.eclipse.jetty.http.C20559q;
import org.java_websocket.C21177h;
import org.java_websocket.WebSocket;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExedeedException;
import org.java_websocket.framing.AbstractC21171f;
import org.java_websocket.framing.C21166a;
import org.java_websocket.framing.C21168c;
import org.java_websocket.framing.C21175i;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p584c.AbstractC21140a;
import org.java_websocket.p584c.AbstractC21141b;
import org.java_websocket.p584c.AbstractC21142c;
import org.java_websocket.p584c.AbstractC21145f;
import org.java_websocket.p584c.AbstractC21147h;
import org.java_websocket.p584c.AbstractC21148i;
import org.java_websocket.p584c.C21143d;
import org.java_websocket.p584c.C21144e;
import org.java_websocket.p587f.C21165c;

/* loaded from: classes.dex */
public abstract class Draft {

    /* renamed from: a */
    public static int f65654a = 1000;

    /* renamed from: b */
    public static int f65655b = 64;

    /* renamed from: c */
    protected WebSocket.Role f65656c = null;

    /* renamed from: d */
    protected Framedata.Opcode f65657d = null;

    /* loaded from: classes.dex */
    public enum CloseHandshakeType {
        NONE,
        ONEWAY,
        TWOWAY
    }

    /* loaded from: classes.dex */
    public enum HandshakeState {
        MATCHED,
        NOT_MATCHED
    }

    /* renamed from: a */
    public abstract ByteBuffer mo2714a(Framedata framedata);

    /* renamed from: a */
    public abstract List<Framedata> mo2721a(String str, boolean z);

    /* renamed from: a */
    public abstract List<Framedata> mo2720a(ByteBuffer byteBuffer, boolean z);

    /* renamed from: a */
    public abstract AbstractC21141b mo2716a(AbstractC21141b bVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract AbstractC21142c mo2717a(AbstractC21140a aVar, AbstractC21148i iVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract HandshakeState mo2719a(AbstractC21140a aVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract HandshakeState mo2718a(AbstractC21140a aVar, AbstractC21147h hVar) throws InvalidHandshakeException;

    /* renamed from: a */
    public abstract void mo2726a();

    /* renamed from: a */
    public abstract void mo2713a(C21177h hVar, Framedata framedata) throws InvalidDataException;

    /* renamed from: b */
    public abstract CloseHandshakeType mo2712b();

    /* renamed from: c */
    public abstract List<Framedata> mo2709c(ByteBuffer byteBuffer) throws InvalidDataException;

    /* renamed from: c */
    public abstract Draft mo2710c();

    /* renamed from: a */
    public static ByteBuffer m2737a(ByteBuffer byteBuffer) {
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
    public static String m2730b(ByteBuffer byteBuffer) {
        ByteBuffer a = m2737a(byteBuffer);
        if (a == null) {
            return null;
        }
        return C21165c.m2631a(a.array(), 0, a.limit());
    }

    /* renamed from: a */
    public static AbstractC21142c m2736a(ByteBuffer byteBuffer, WebSocket.Role role) throws InvalidHandshakeException, IncompleteHandshakeException {
        C21144e eVar;
        String b = m2730b(byteBuffer);
        if (b != null) {
            String[] split = b.split(ConstantUtils.PLACEHOLDER_STR_ONE, 3);
            if (split.length == 3) {
                if (role == WebSocket.Role.CLIENT) {
                    if (!ConstantUtils.QM_TASK_STATUS_101.equals(split[1])) {
                        throw new InvalidHandshakeException("Invalid status code received: " + split[1] + " Status line: " + b);
                    } else if (C20559q.f63754c.equalsIgnoreCase(split[0])) {
                        C21144e eVar2 = new C21144e();
                        C21144e eVar3 = eVar2;
                        eVar3.mo2757a(Short.parseShort(split[1]));
                        eVar3.mo2758a(split[2]);
                        eVar = eVar2;
                    } else {
                        throw new InvalidHandshakeException("Invalid status line received: " + split[0] + " Status line: " + b);
                    }
                } else if (!"GET".equalsIgnoreCase(split[0])) {
                    throw new InvalidHandshakeException("Invalid request method received: " + split[0] + " Status line: " + b);
                } else if (C20559q.f63754c.equalsIgnoreCase(split[2])) {
                    C21143d dVar = new C21143d();
                    dVar.mo2767a(split[1]);
                    eVar = dVar;
                } else {
                    throw new InvalidHandshakeException("Invalid status line received: " + split[2] + " Status line: " + b);
                }
                String b2 = m2730b(byteBuffer);
                while (b2 != null && b2.length() > 0) {
                    String[] split2 = b2.split(C16737c.f52579I, 2);
                    if (split2.length == 2) {
                        if (eVar.mo2762c(split2[0])) {
                            String str = split2[0];
                            eVar.mo2766a(str, eVar.mo2764b(split2[0]) + "; " + split2[1].replaceFirst("^ +", ""));
                        } else {
                            eVar.mo2766a(split2[0], split2[1].replaceFirst("^ +", ""));
                        }
                        b2 = m2730b(byteBuffer);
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
    public boolean m2734a(AbstractC21145f fVar) {
        return fVar.mo2764b("Upgrade").equalsIgnoreCase("websocket") && fVar.mo2764b("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    /* renamed from: a */
    public List<Framedata> m2731a(Framedata.Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        AbstractC21171f fVar;
        if (opcode == Framedata.Opcode.BINARY || opcode == Framedata.Opcode.TEXT) {
            if (this.f65657d != null) {
                fVar = new C21168c();
            } else {
                this.f65657d = opcode;
                if (opcode == Framedata.Opcode.BINARY) {
                    fVar = new C21166a();
                } else {
                    fVar = opcode == Framedata.Opcode.TEXT ? new C21175i() : null;
                }
            }
            fVar.mo2622a(byteBuffer);
            fVar.m2619a(z);
            try {
                fVar.mo2607c();
                if (z) {
                    this.f65657d = null;
                } else {
                    this.f65657d = opcode;
                }
                return Collections.singletonList(fVar);
            } catch (InvalidDataException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
    }

    /* renamed from: a */
    public List<ByteBuffer> m2733a(AbstractC21145f fVar, WebSocket.Role role) {
        return m2732a(fVar, role, true);
    }

    /* renamed from: a */
    public List<ByteBuffer> m2732a(AbstractC21145f fVar, WebSocket.Role role, boolean z) {
        StringBuilder sb = new StringBuilder(100);
        if (fVar instanceof AbstractC21140a) {
            sb.append("GET ");
            sb.append(((AbstractC21140a) fVar).mo2768a());
            sb.append(" HTTP/1.1");
        } else if (fVar instanceof AbstractC21147h) {
            sb.append("HTTP/1.1 101 ");
            sb.append(((AbstractC21147h) fVar).mo2760a());
        } else {
            throw new IllegalArgumentException("unknown role");
        }
        sb.append("\r\n");
        Iterator<String> c = fVar.mo2763c();
        while (c.hasNext()) {
            String next = c.next();
            String b = fVar.mo2764b(next);
            sb.append(next);
            sb.append(": ");
            sb.append(b);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] b2 = C21165c.m2630b(sb.toString());
        byte[] d = z ? fVar.mo2761d() : null;
        ByteBuffer allocate = ByteBuffer.allocate((d == null ? 0 : d.length) + b2.length);
        allocate.put(b2);
        if (d != null) {
            allocate.put(d);
        }
        allocate.flip();
        return Collections.singletonList(allocate);
    }

    /* renamed from: d */
    public AbstractC21145f m2727d(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        return m2736a(byteBuffer, this.f65656c);
    }

    /* renamed from: a */
    public int m2738a(int i) throws LimitExedeedException, InvalidDataException {
        if (i >= 0) {
            return i;
        }
        throw new InvalidDataException(1002, "Negative count");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m2729b(AbstractC21145f fVar) {
        String b = fVar.mo2764b("Sec-WebSocket-Version");
        if (b.length() > 0) {
            try {
                return new Integer(b.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* renamed from: a */
    public void m2735a(WebSocket.Role role) {
        this.f65656c = role;
    }

    /* renamed from: d */
    public WebSocket.Role m2728d() {
        return this.f65656c;
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
