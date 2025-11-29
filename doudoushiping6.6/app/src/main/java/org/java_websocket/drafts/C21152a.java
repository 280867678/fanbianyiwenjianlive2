package org.java_websocket.drafts;

import com.amazonaws.util.DateUtils;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.PrintStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import kotlin.jvm.internal.C19592n;
import org.eclipse.jetty.http.AbstractC20557o;
import org.java_websocket.C21177h;
import org.java_websocket.WebSocket;
import org.java_websocket.drafts.Draft;
import org.java_websocket.exceptions.IncompleteException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExedeedException;
import org.java_websocket.exceptions.NotSendableException;
import org.java_websocket.framing.AbstractC21171f;
import org.java_websocket.framing.C21166a;
import org.java_websocket.framing.C21167b;
import org.java_websocket.framing.C21175i;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p583b.AbstractC21137c;
import org.java_websocket.p583b.C21136b;
import org.java_websocket.p584c.AbstractC21140a;
import org.java_websocket.p584c.AbstractC21141b;
import org.java_websocket.p584c.AbstractC21142c;
import org.java_websocket.p584c.AbstractC21145f;
import org.java_websocket.p584c.AbstractC21147h;
import org.java_websocket.p584c.AbstractC21148i;
import org.java_websocket.p585d.AbstractC21150a;
import org.java_websocket.p585d.C21151b;
import org.java_websocket.p587f.C21161a;
import org.java_websocket.p587f.C21165c;

/* renamed from: org.java_websocket.drafts.a */
/* loaded from: classes.dex */
public class C21152a extends Draft {

    /* renamed from: e */
    static final /* synthetic */ boolean f65660e = !C21152a.class.desiredAssertionStatus();

    /* renamed from: f */
    private AbstractC21137c f65661f;

    /* renamed from: g */
    private List<AbstractC21137c> f65662g;

    /* renamed from: h */
    private AbstractC21150a f65663h;

    /* renamed from: i */
    private List<AbstractC21150a> f65664i;

    /* renamed from: j */
    private Framedata f65665j;

    /* renamed from: k */
    private List<ByteBuffer> f65666k;

    /* renamed from: l */
    private ByteBuffer f65667l;

    /* renamed from: m */
    private final Random f65668m;

    public C21152a() {
        this(Collections.emptyList());
    }

    public C21152a(AbstractC21137c cVar) {
        this(Collections.singletonList(cVar));
    }

    public C21152a(List<AbstractC21137c> list) {
        this(list, Collections.singletonList(new C21151b("")));
    }

    public C21152a(List<AbstractC21137c> list, List<AbstractC21150a> list2) {
        this.f65661f = new C21136b();
        this.f65668m = new Random();
        if (list == null || list2 == null) {
            throw new IllegalArgumentException();
        }
        this.f65662g = new ArrayList(list.size());
        this.f65664i = new ArrayList(list2.size());
        boolean z = false;
        this.f65666k = new ArrayList();
        for (AbstractC21137c cVar : list) {
            if (cVar.getClass().equals(C21136b.class)) {
                z = true;
            }
        }
        this.f65662g.addAll(list);
        if (!z) {
            List<AbstractC21137c> list3 = this.f65662g;
            list3.add(list3.size(), this.f65661f);
        }
        this.f65664i.addAll(list2);
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo2719a(AbstractC21140a aVar) throws InvalidHandshakeException {
        if (m2729b(aVar) != 13) {
            m2723a((Object) "acceptHandshakeAsServer - Wrong websocket version.");
            return Draft.HandshakeState.NOT_MATCHED;
        }
        Draft.HandshakeState handshakeState = Draft.HandshakeState.NOT_MATCHED;
        String b = aVar.mo2764b("Sec-WebSocket-Extensions");
        Iterator<AbstractC21137c> it2 = this.f65662g.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AbstractC21137c next = it2.next();
            if (next.mo2783a(b)) {
                this.f65661f = next;
                handshakeState = Draft.HandshakeState.MATCHED;
                m2723a((Object) ("acceptHandshakeAsServer - Matching extension found: " + this.f65661f.toString()));
                break;
            }
        }
        Draft.HandshakeState handshakeState2 = Draft.HandshakeState.NOT_MATCHED;
        String b2 = aVar.mo2764b("Sec-WebSocket-Protocol");
        Iterator<AbstractC21150a> it3 = this.f65664i.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            AbstractC21150a next2 = it3.next();
            if (next2.mo2740a(b2)) {
                this.f65663h = next2;
                handshakeState2 = Draft.HandshakeState.MATCHED;
                m2723a((Object) ("acceptHandshakeAsServer - Matching protocol found: " + this.f65663h.toString()));
                break;
            }
        }
        if (handshakeState2 == Draft.HandshakeState.MATCHED && handshakeState == Draft.HandshakeState.MATCHED) {
            return Draft.HandshakeState.MATCHED;
        }
        m2723a((Object) "acceptHandshakeAsServer - No matching extension or protocol found.");
        return Draft.HandshakeState.NOT_MATCHED;
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo2718a(AbstractC21140a aVar, AbstractC21147h hVar) throws InvalidHandshakeException {
        if (!m2734a((AbstractC21145f) hVar)) {
            m2723a((Object) "acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.");
            return Draft.HandshakeState.NOT_MATCHED;
        } else if (!aVar.mo2762c("Sec-WebSocket-Key") || !hVar.mo2762c("Sec-WebSocket-Accept")) {
            m2723a((Object) "acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept");
            return Draft.HandshakeState.NOT_MATCHED;
        } else {
            if (!m2722a(aVar.mo2764b("Sec-WebSocket-Key")).equals(hVar.mo2764b("Sec-WebSocket-Accept"))) {
                m2723a((Object) "acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.");
                return Draft.HandshakeState.NOT_MATCHED;
            }
            Draft.HandshakeState handshakeState = Draft.HandshakeState.NOT_MATCHED;
            String b = hVar.mo2764b("Sec-WebSocket-Extensions");
            Iterator<AbstractC21137c> it2 = this.f65662g.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbstractC21137c next = it2.next();
                if (next.mo2780b(b)) {
                    this.f65661f = next;
                    handshakeState = Draft.HandshakeState.MATCHED;
                    m2723a((Object) ("acceptHandshakeAsClient - Matching extension found: " + this.f65661f.toString()));
                    break;
                }
            }
            Draft.HandshakeState handshakeState2 = Draft.HandshakeState.NOT_MATCHED;
            String b2 = hVar.mo2764b("Sec-WebSocket-Protocol");
            Iterator<AbstractC21150a> it3 = this.f65664i.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                AbstractC21150a next2 = it3.next();
                if (next2.mo2740a(b2)) {
                    this.f65663h = next2;
                    handshakeState2 = Draft.HandshakeState.MATCHED;
                    m2723a((Object) ("acceptHandshakeAsClient - Matching protocol found: " + this.f65663h.toString()));
                    break;
                }
            }
            if (handshakeState2 == Draft.HandshakeState.MATCHED && handshakeState == Draft.HandshakeState.MATCHED) {
                return Draft.HandshakeState.MATCHED;
            }
            m2723a((Object) "acceptHandshakeAsClient - No matching extension or protocol found.");
            return Draft.HandshakeState.NOT_MATCHED;
        }
    }

    /* renamed from: e */
    public AbstractC21137c m2708e() {
        return this.f65661f;
    }

    /* renamed from: f */
    public List<AbstractC21137c> m2706f() {
        return this.f65662g;
    }

    /* renamed from: g */
    public AbstractC21150a m2705g() {
        return this.f65663h;
    }

    /* renamed from: h */
    public List<AbstractC21150a> m2704h() {
        return this.f65664i;
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC21141b mo2716a(AbstractC21141b bVar) {
        bVar.mo2766a("Upgrade", "websocket");
        bVar.mo2766a("Connection", "Upgrade");
        byte[] bArr = new byte[16];
        this.f65668m.nextBytes(bArr);
        bVar.mo2766a("Sec-WebSocket-Key", C21161a.m2655a(bArr));
        bVar.mo2766a("Sec-WebSocket-Version", "13");
        StringBuilder sb = new StringBuilder();
        for (AbstractC21137c cVar : this.f65662g) {
            if (!(cVar.mo2784a() == null || cVar.mo2784a().length() == 0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(cVar.mo2784a());
            }
        }
        if (sb.length() != 0) {
            bVar.mo2766a("Sec-WebSocket-Extensions", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        for (AbstractC21150a aVar : this.f65664i) {
            if (aVar.mo2741a().length() != 0) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(aVar.mo2741a());
            }
        }
        if (sb2.length() != 0) {
            bVar.mo2766a("Sec-WebSocket-Protocol", sb2.toString());
        }
        return bVar;
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC21142c mo2717a(AbstractC21140a aVar, AbstractC21148i iVar) throws InvalidHandshakeException {
        iVar.mo2766a("Upgrade", "websocket");
        iVar.mo2766a("Connection", aVar.mo2764b("Connection"));
        String b = aVar.mo2764b("Sec-WebSocket-Key");
        if (b != null) {
            iVar.mo2766a("Sec-WebSocket-Accept", m2722a(b));
            if (m2708e().mo2781b().length() != 0) {
                iVar.mo2766a("Sec-WebSocket-Extensions", m2708e().mo2781b());
            }
            if (!(m2705g() == null || m2705g().mo2741a().length() == 0)) {
                iVar.mo2766a("Sec-WebSocket-Protocol", m2705g().mo2741a());
            }
            iVar.mo2758a("Web Socket Protocol Handshake");
            iVar.mo2766a("Server", "TooTallNate Java-WebSocket");
            iVar.mo2766a("Date", m2703i());
            return iVar;
        }
        throw new InvalidHandshakeException("missing Sec-WebSocket-Key");
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: c */
    public Draft mo2710c() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC21137c cVar : m2706f()) {
            arrayList.add(cVar.mo2778c());
        }
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC21150a aVar : m2704h()) {
            arrayList2.add(aVar.mo2739b());
        }
        return new C21152a(arrayList, arrayList2);
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public ByteBuffer mo2714a(Framedata framedata) {
        m2708e().mo2777c(framedata);
        if (C21177h.f65765d) {
            PrintStream printStream = System.out;
            StringBuilder sb = new StringBuilder();
            sb.append("afterEnconding(");
            sb.append(framedata.mo2616d().remaining());
            sb.append("): {");
            sb.append(framedata.mo2616d().remaining() > 1000 ? "too big to display" : new String(framedata.mo2616d().array()));
            sb.append('}');
            printStream.println(sb.toString());
        }
        return m2711b(framedata);
    }

    /* renamed from: b */
    private ByteBuffer m2711b(Framedata framedata) {
        ByteBuffer d = framedata.mo2616d();
        int i = 0;
        boolean z = this.f65656c == WebSocket.Role.CLIENT;
        int i2 = d.remaining() <= 125 ? 1 : d.remaining() <= 65535 ? 2 : 8;
        ByteBuffer allocate = ByteBuffer.allocate((i2 > 1 ? i2 + 1 : i2) + 1 + (z ? 4 : 0) + d.remaining());
        byte a = m2715a(framedata.mo2608j());
        boolean e = framedata.mo2614e();
        byte b = C19592n.f60139a;
        allocate.put((byte) (((byte) (e ? -128 : 0)) | a));
        byte[] a2 = m2724a(d.remaining(), i2);
        if (f65660e || a2.length == i2) {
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
                allocate2.putInt(this.f65668m.nextInt());
                allocate.put(allocate2.array());
                while (d.hasRemaining()) {
                    allocate.put((byte) (d.get() ^ allocate2.get(i % 4)));
                    i++;
                }
            } else {
                allocate.put(d);
                d.flip();
            }
            if (f65660e || allocate.remaining() == 0) {
                allocate.flip();
                return allocate;
            }
            throw new AssertionError(allocate.remaining());
        }
        throw new AssertionError();
    }

    /* renamed from: e */
    public Framedata m2707e(ByteBuffer byteBuffer) throws IncompleteException, InvalidDataException {
        boolean z;
        int i;
        int remaining = byteBuffer.remaining();
        int i2 = 2;
        if (remaining >= 2) {
            byte b = byteBuffer.get();
            boolean z2 = (b >> 8) != 0;
            boolean z3 = (b & 64) != 0;
            boolean z4 = (b & AbstractC20557o.f63715b) != 0;
            boolean z5 = (b & C16075n.f50007n) != 0;
            byte b2 = byteBuffer.get();
            boolean z6 = (b2 & C19592n.f60139a) != 0;
            byte b3 = (byte) (b2 & C19592n.f60140b);
            Framedata.Opcode a = m2725a((byte) (b & C16075n.f50006m));
            if (b3 >= 0 && b3 <= 125) {
                z = z3;
                i = b3;
            } else if (a == Framedata.Opcode.PING || a == Framedata.Opcode.PONG || a == Framedata.Opcode.CLOSING) {
                throw new InvalidFrameException("more than 125 octets");
            } else if (b3 != 126) {
                i2 = 10;
                if (remaining >= 10) {
                    byte[] bArr = new byte[8];
                    for (int i3 = 0; i3 < 8; i3++) {
                        bArr[i3] = byteBuffer.get();
                    }
                    z = z3;
                    long longValue = new BigInteger(bArr).longValue();
                    if (longValue <= 2147483647L) {
                        i = (int) longValue;
                    } else {
                        throw new LimitExedeedException("Payloadsize is to big...");
                    }
                } else {
                    throw new IncompleteException(10);
                }
            } else if (remaining >= 4) {
                i = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
                z = z3;
                i2 = 4;
            } else {
                throw new IncompleteException(4);
            }
            int i4 = i2 + (z6 ? 4 : 0) + i;
            if (remaining >= i4) {
                ByteBuffer allocate = ByteBuffer.allocate(m2738a(i));
                if (z6) {
                    byte[] bArr2 = new byte[4];
                    byteBuffer.get(bArr2);
                    for (int i5 = 0; i5 < i; i5++) {
                        allocate.put((byte) (byteBuffer.get() ^ bArr2[i5 % 4]));
                    }
                } else {
                    allocate.put(byteBuffer.array(), byteBuffer.position(), allocate.limit());
                    byteBuffer.position(byteBuffer.position() + allocate.limit());
                }
                AbstractC21171f a2 = AbstractC21171f.m2621a(a);
                a2.m2619a(z2);
                a2.m2618b(z);
                a2.m2617c(z4);
                a2.m2615d(z5);
                allocate.flip();
                a2.mo2622a(allocate);
                m2708e().mo2782a(a2);
                m2708e().mo2779b(a2);
                if (C21177h.f65765d) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = new StringBuilder();
                    sb.append("afterDecoding(");
                    sb.append(a2.mo2616d().remaining());
                    sb.append("): {");
                    sb.append(a2.mo2616d().remaining() > 1000 ? "too big to display" : new String(a2.mo2616d().array()));
                    sb.append('}');
                    printStream.println(sb.toString());
                }
                a2.mo2607c();
                return a2;
            }
            throw new IncompleteException(i4);
        }
        throw new IncompleteException(2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
        if (r6.hasRemaining() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0097, code lost:
        r6.mark();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009a, code lost:
        r0.add(m2707e(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a2, code lost:
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
        r6.reset();
        r5.f65667l = java.nio.ByteBuffer.allocate(m2738a(r1.getPreferredSize()));
        r5.f65667l.put(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b9, code lost:
        return r0;
     */
    @Override // org.java_websocket.drafts.Draft
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<org.java_websocket.framing.Framedata> mo2709c(java.nio.ByteBuffer r6) throws org.java_websocket.exceptions.InvalidDataException {
        /*
            r5 = this;
        L0:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.nio.ByteBuffer r1 = r5.f65667l
            if (r1 == 0) goto L91
            r6.mark()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r1 = r6.remaining()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            java.nio.ByteBuffer r2 = r5.f65667l     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r2 = r2.remaining()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            if (r2 <= r1) goto L32
            java.nio.ByteBuffer r0 = r5.f65667l     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            byte[] r2 = r6.array()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r3 = r6.position()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            r0.put(r2, r3, r1)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r0 = r6.position()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r0 = r0 + r1
            r6.position(r0)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            java.util.List r6 = java.util.Collections.emptyList()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            return r6
        L32:
            java.nio.ByteBuffer r1 = r5.f65667l     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            byte[] r3 = r6.array()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r4 = r6.position()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            r1.put(r3, r4, r2)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r1 = r6.position()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            int r1 = r1 + r2
            r6.position(r1)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            java.nio.ByteBuffer r1 = r5.f65667l     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            java.nio.ByteBuffer r1 = r1.duplicate()     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            r2 = 0
            java.nio.Buffer r1 = r1.position(r2)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            org.java_websocket.framing.Framedata r1 = r5.m2707e(r1)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            r0.add(r1)     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            r1 = 0
            r5.f65667l = r1     // Catch: org.java_websocket.exceptions.IncompleteException -> L5f
            goto L91
        L5f:
            r0 = move-exception
            int r0 = r0.getPreferredSize()
            int r0 = r5.m2738a(r0)
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            boolean r1 = org.java_websocket.drafts.C21152a.f65660e
            if (r1 != 0) goto L83
            int r1 = r0.limit()
            java.nio.ByteBuffer r2 = r5.f65667l
            int r2 = r2.limit()
            if (r1 <= r2) goto L7d
            goto L83
        L7d:
            java.lang.AssertionError r6 = new java.lang.AssertionError
            r6.<init>()
            throw r6
        L83:
            java.nio.ByteBuffer r1 = r5.f65667l
            r1.rewind()
            java.nio.ByteBuffer r1 = r5.f65667l
            r0.put(r1)
            r5.f65667l = r0
            goto L0
        L91:
            boolean r1 = r6.hasRemaining()
            if (r1 == 0) goto Lb9
            r6.mark()
            org.java_websocket.framing.Framedata r1 = r5.m2707e(r6)     // Catch: org.java_websocket.exceptions.IncompleteException -> La2
            r0.add(r1)     // Catch: org.java_websocket.exceptions.IncompleteException -> La2
            goto L91
        La2:
            r1 = move-exception
            r6.reset()
            int r1 = r1.getPreferredSize()
            int r1 = r5.m2738a(r1)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            r5.f65667l = r1
            java.nio.ByteBuffer r1 = r5.f65667l
            r1.put(r6)
        Lb9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.drafts.C21152a.mo2709c(java.nio.ByteBuffer):java.util.List");
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public List<Framedata> mo2720a(ByteBuffer byteBuffer, boolean z) {
        C21166a aVar = new C21166a();
        aVar.mo2622a(byteBuffer);
        aVar.m2613e(z);
        try {
            aVar.mo2607c();
            return Collections.singletonList(aVar);
        } catch (InvalidDataException e) {
            throw new NotSendableException(e);
        }
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public List<Framedata> mo2721a(String str, boolean z) {
        C21175i iVar = new C21175i();
        iVar.mo2622a(ByteBuffer.wrap(C21165c.m2635a(str)));
        iVar.m2613e(z);
        try {
            iVar.mo2607c();
            return Collections.singletonList(iVar);
        } catch (InvalidDataException e) {
            throw new NotSendableException(e);
        }
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public void mo2726a() {
        this.f65667l = null;
        AbstractC21137c cVar = this.f65661f;
        if (cVar != null) {
            cVar.mo2776d();
        }
        this.f65661f = new C21136b();
        this.f65663h = null;
    }

    /* renamed from: i */
    private String m2703i() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.f9164c, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    /* renamed from: a */
    private String m2722a(String str) {
        try {
            return C21161a.m2655a(MessageDigest.getInstance("SHA1").digest((str.trim() + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    private byte[] m2724a(long j, int i) {
        byte[] bArr = new byte[i];
        int i2 = (i * 8) - 8;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (j >>> (i2 - (i3 * 8)));
        }
        return bArr;
    }

    /* renamed from: a */
    private byte m2715a(Framedata.Opcode opcode) {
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
        throw new IllegalArgumentException("Don't know how to handle " + opcode.toString());
    }

    /* renamed from: a */
    private Framedata.Opcode m2725a(byte b) throws InvalidFrameException {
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
                throw new InvalidFrameException("Unknown opcode " + ((int) b));
        }
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: a */
    public void mo2713a(C21177h hVar, Framedata framedata) throws InvalidDataException {
        String str;
        Framedata.Opcode j = framedata.mo2608j();
        if (j == Framedata.Opcode.CLOSING) {
            int i = 1005;
            if (framedata instanceof C21167b) {
                C21167b bVar = (C21167b) framedata;
                i = bVar.m2627a();
                str = bVar.m2624b();
            } else {
                str = "";
            }
            if (hVar.getReadyState() == WebSocket.READYSTATE.CLOSING) {
                hVar.m2591b(i, str, true);
            } else if (mo2712b() == Draft.CloseHandshakeType.TWOWAY) {
                hVar.m2602a(i, str, true);
            } else {
                hVar.m2587c(i, str, false);
            }
        } else if (j == Framedata.Opcode.PING) {
            hVar.m2583e().onWebsocketPing(hVar, framedata);
        } else if (j == Framedata.Opcode.PONG) {
            hVar.m2585d();
            hVar.m2583e().onWebsocketPong(hVar, framedata);
        } else if (!framedata.mo2614e() || j == Framedata.Opcode.CONTINUOUS) {
            if (j != Framedata.Opcode.CONTINUOUS) {
                if (this.f65665j == null) {
                    this.f65665j = framedata;
                    this.f65666k.add(framedata.mo2616d());
                } else {
                    throw new InvalidDataException(1002, "Previous continuous frame sequence not completed.");
                }
            } else if (framedata.mo2614e()) {
                if (this.f65665j != null) {
                    this.f65666k.add(framedata.mo2616d());
                    if (this.f65665j.mo2608j() == Framedata.Opcode.TEXT) {
                        ((AbstractC21171f) this.f65665j).mo2622a(m2702j());
                        ((AbstractC21171f) this.f65665j).mo2607c();
                        try {
                            hVar.m2583e().onWebsocketMessage(hVar, C21165c.m2634a(this.f65665j.mo2616d()));
                        } catch (RuntimeException e) {
                            hVar.m2583e().onWebsocketError(hVar, e);
                        }
                    } else if (this.f65665j.mo2608j() == Framedata.Opcode.BINARY) {
                        ((AbstractC21171f) this.f65665j).mo2622a(m2702j());
                        ((AbstractC21171f) this.f65665j).mo2607c();
                        try {
                            hVar.m2583e().onWebsocketMessage(hVar, this.f65665j.mo2616d());
                        } catch (RuntimeException e2) {
                            hVar.m2583e().onWebsocketError(hVar, e2);
                        }
                    }
                    this.f65665j = null;
                    this.f65666k.clear();
                } else {
                    throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
                }
            } else if (this.f65665j == null) {
                throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
            }
            if (j == Framedata.Opcode.TEXT && !C21165c.m2629b(framedata.mo2616d())) {
                throw new InvalidDataException(1007);
            } else if (j == Framedata.Opcode.CONTINUOUS && this.f65665j != null) {
                this.f65666k.add(framedata.mo2616d());
            }
        } else if (this.f65665j != null) {
            throw new InvalidDataException(1002, "Continuous frame sequence not completed.");
        } else if (j == Framedata.Opcode.TEXT) {
            try {
                hVar.m2583e().onWebsocketMessage(hVar, C21165c.m2634a(framedata.mo2616d()));
            } catch (RuntimeException e3) {
                hVar.m2583e().onWebsocketError(hVar, e3);
            }
        } else if (j == Framedata.Opcode.BINARY) {
            try {
                hVar.m2583e().onWebsocketMessage(hVar, framedata.mo2616d());
            } catch (RuntimeException e4) {
                hVar.m2583e().onWebsocketError(hVar, e4);
            }
        } else {
            throw new InvalidDataException(1002, "non control or continious frame expected");
        }
    }

    @Override // org.java_websocket.drafts.Draft
    /* renamed from: b */
    public Draft.CloseHandshakeType mo2712b() {
        return Draft.CloseHandshakeType.TWOWAY;
    }

    @Override // org.java_websocket.drafts.Draft
    public String toString() {
        String draft = super.toString();
        if (m2708e() != null) {
            draft = draft + " extension: " + m2708e().toString();
        }
        if (m2705g() == null) {
            return draft;
        }
        return draft + " protocol: " + m2705g().toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21152a aVar = (C21152a) obj;
        AbstractC21137c cVar = this.f65661f;
        if (cVar == null ? aVar.f65661f != null : !cVar.equals(aVar.f65661f)) {
            return false;
        }
        AbstractC21150a aVar2 = this.f65663h;
        return aVar2 != null ? aVar2.equals(aVar.f65663h) : aVar.f65663h == null;
    }

    public int hashCode() {
        AbstractC21137c cVar = this.f65661f;
        int i = 0;
        int hashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        AbstractC21150a aVar = this.f65663h;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return hashCode + i;
    }

    /* renamed from: j */
    private ByteBuffer m2702j() throws LimitExedeedException {
        long j = 0;
        for (ByteBuffer byteBuffer : this.f65666k) {
            j += byteBuffer.limit();
        }
        if (j <= 2147483647L) {
            ByteBuffer allocate = ByteBuffer.allocate((int) j);
            for (ByteBuffer byteBuffer2 : this.f65666k) {
                allocate.put(byteBuffer2);
            }
            allocate.flip();
            return allocate;
        }
        throw new LimitExedeedException("Payloadsize is to big...");
    }

    /* renamed from: a */
    private static void m2723a(Object obj) {
        if (C21177h.f65765d) {
            System.out.println(obj);
        }
    }
}
