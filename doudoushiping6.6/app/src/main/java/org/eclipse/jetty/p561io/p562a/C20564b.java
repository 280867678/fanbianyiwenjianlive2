package org.eclipse.jetty.p561io.p562a;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SocketChannel;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.a.b */
/* loaded from: classes.dex */
public class C20564b implements AbstractC20604n {

    /* renamed from: g */
    private static final AbstractC20904e f63842g = C20902d.m3444a(C20564b.class);

    /* renamed from: a */
    protected final ByteChannel f63843a;

    /* renamed from: b */
    protected final ByteBuffer[] f63844b;

    /* renamed from: c */
    protected final Socket f63845c;

    /* renamed from: d */
    protected final InetSocketAddress f63846d;

    /* renamed from: e */
    protected final InetSocketAddress f63847e;

    /* renamed from: f */
    protected volatile int f63848f;

    /* renamed from: h */
    private volatile boolean f63849h;

    /* renamed from: i */
    private volatile boolean f63850i;

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public boolean mo5392a(long j) throws IOException {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public boolean mo5391b(long j) throws IOException {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: v */
    public void mo5379v() throws IOException {
    }

    public C20564b(ByteChannel byteChannel) throws IOException {
        this.f63844b = new ByteBuffer[2];
        this.f63843a = byteChannel;
        this.f63845c = byteChannel instanceof SocketChannel ? ((SocketChannel) byteChannel).socket() : null;
        Socket socket = this.f63845c;
        if (socket != null) {
            this.f63846d = (InetSocketAddress) socket.getLocalSocketAddress();
            this.f63847e = (InetSocketAddress) this.f63845c.getRemoteSocketAddress();
            this.f63848f = this.f63845c.getSoTimeout();
            return;
        }
        this.f63847e = null;
        this.f63846d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20564b(ByteChannel byteChannel, int i) throws IOException {
        this.f63844b = new ByteBuffer[2];
        this.f63843a = byteChannel;
        this.f63848f = i;
        this.f63845c = byteChannel instanceof SocketChannel ? ((SocketChannel) byteChannel).socket() : null;
        Socket socket = this.f63845c;
        if (socket != null) {
            this.f63846d = (InetSocketAddress) socket.getLocalSocketAddress();
            this.f63847e = (InetSocketAddress) this.f63845c.getRemoteSocketAddress();
            this.f63845c.setSoTimeout(this.f63848f);
            return;
        }
        this.f63847e = null;
        this.f63846d = null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: s */
    public boolean mo5382s() {
        ByteChannel byteChannel = this.f63843a;
        return !(byteChannel instanceof SelectableChannel) || ((SelectableChannel) byteChannel).isBlocking();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: t */
    public boolean mo5381t() {
        return this.f63843a.isOpen();
    }

    /* renamed from: a */
    protected final void m5588a() throws IOException {
        Socket socket;
        f63842g.mo3394c("ishut {}", this);
        this.f63849h = true;
        if (this.f63843a.isOpen() && (socket = this.f63845c) != null) {
            try {
                try {
                    if (!socket.isInputShutdown()) {
                        this.f63845c.shutdownInput();
                    }
                    if (!this.f63850i) {
                        return;
                    }
                } catch (SocketException e) {
                    f63842g.mo3394c(e.toString(), new Object[0]);
                    f63842g.mo3390d(e);
                    if (!this.f63850i) {
                        return;
                    }
                }
                mo4644j();
            } catch (Throwable th) {
                if (this.f63850i) {
                    mo4644j();
                }
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: g */
    public void mo4645g() throws IOException {
        m5588a();
    }

    /* renamed from: y */
    protected final void m5587y() throws IOException {
        Socket socket;
        f63842g.mo3394c("oshut {}", this);
        this.f63850i = true;
        if (this.f63843a.isOpen() && (socket = this.f63845c) != null) {
            try {
                try {
                    if (!socket.isOutputShutdown()) {
                        this.f63845c.shutdownOutput();
                    }
                    if (!this.f63849h) {
                        return;
                    }
                } catch (SocketException e) {
                    f63842g.mo3394c(e.toString(), new Object[0]);
                    f63842g.mo3390d(e);
                    if (!this.f63849h) {
                        return;
                    }
                }
                mo4644j();
            } catch (Throwable th) {
                if (this.f63849h) {
                    mo4644j();
                }
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: c */
    public void mo4646c() throws IOException {
        m5587y();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: f */
    public boolean mo5390f() {
        Socket socket;
        return this.f63850i || !this.f63843a.isOpen() || ((socket = this.f63845c) != null && socket.isOutputShutdown());
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: i */
    public boolean mo5389i() {
        Socket socket;
        return this.f63849h || !this.f63843a.isOpen() || ((socket = this.f63845c) != null && socket.isInputShutdown());
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: j */
    public void mo4644j() throws IOException {
        f63842g.mo3394c("close {}", this);
        this.f63843a.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r3 >= 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (mo5381t() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (mo5389i() != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        mo4645g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (mo5390f() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        r5.f63843a.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0083, code lost:
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #1 {Exception -> 0x007b, blocks: (B:33:0x006d, B:35:0x0075), top: B:43:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo4648a(org.eclipse.jetty.p561io.AbstractC20592e r6) throws java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r5.f63849h
            r1 = -1
            if (r0 == 0) goto L6
            return r1
        L6:
            org.eclipse.jetty.io.e r0 = r6.mo5356f()
            boolean r2 = r0 instanceof org.eclipse.jetty.p561io.p562a.AbstractC20567e
            if (r2 == 0) goto L85
            org.eclipse.jetty.io.a.e r0 = (org.eclipse.jetty.p561io.p562a.AbstractC20567e) r0
            java.nio.ByteBuffer r0 = r0.mo5584D()
            r2 = 0
            monitor-enter(r0)     // Catch: java.io.IOException -> L64
            int r3 = r6.mo5437s()     // Catch: java.lang.Throwable -> L52
            r0.position(r3)     // Catch: java.lang.Throwable -> L52
            java.nio.channels.ByteChannel r3 = r5.f63843a     // Catch: java.lang.Throwable -> L52
            int r3 = r3.read(r0)     // Catch: java.lang.Throwable -> L52
            int r4 = r0.position()     // Catch: java.lang.Throwable -> L4f
            r6.mo5447f(r4)     // Catch: java.lang.Throwable -> L4f
            r0.position(r2)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            if (r3 >= 0) goto L4d
            boolean r6 = r5.mo5381t()     // Catch: java.io.IOException -> L4b
            if (r6 == 0) goto L4d
            boolean r6 = r5.mo5389i()     // Catch: java.io.IOException -> L4b
            if (r6 != 0) goto L3f
            r5.mo4645g()     // Catch: java.io.IOException -> L4b
        L3f:
            boolean r6 = r5.mo5390f()     // Catch: java.io.IOException -> L4b
            if (r6 == 0) goto L4d
            java.nio.channels.ByteChannel r6 = r5.f63843a     // Catch: java.io.IOException -> L4b
            r6.close()     // Catch: java.io.IOException -> L4b
            goto L4d
        L4b:
            r6 = move-exception
            goto L66
        L4d:
            r1 = r3
            goto L83
        L4f:
            r6 = move-exception
            r2 = r3
            goto L5f
        L52:
            r3 = move-exception
            int r4 = r0.position()     // Catch: java.lang.Throwable -> L5e
            r6.mo5447f(r4)     // Catch: java.lang.Throwable -> L5e
            r0.position(r2)     // Catch: java.lang.Throwable -> L5e
            throw r3     // Catch: java.lang.Throwable -> L5e
        L5e:
            r6 = move-exception
        L5f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            throw r6     // Catch: java.io.IOException -> L61
        L61:
            r6 = move-exception
            r3 = r2
            goto L66
        L64:
            r6 = move-exception
            r3 = 0
        L66:
            org.eclipse.jetty.util.c.e r0 = org.eclipse.jetty.p561io.p562a.C20564b.f63842g
            java.lang.String r2 = "Exception while filling"
            r0.mo3395c(r2, r6)
            java.nio.channels.ByteChannel r0 = r5.f63843a     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.isOpen()     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L81
            java.nio.channels.ByteChannel r0 = r5.f63843a     // Catch: java.lang.Exception -> L7b
            r0.close()     // Catch: java.lang.Exception -> L7b
            goto L81
        L7b:
            r0 = move-exception
            org.eclipse.jetty.util.c.e r2 = org.eclipse.jetty.p561io.p562a.C20564b.f63842g
            r2.mo3390d(r0)
        L81:
            if (r3 > 0) goto L84
        L83:
            return r1
        L84:
            throw r6
        L85:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r0 = "Not Implemented"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p561io.p562a.C20564b.mo4648a(org.eclipse.jetty.io.e):int");
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public int mo4953b(AbstractC20592e eVar) throws IOException {
        int i;
        AbstractC20592e f = eVar.mo5356f();
        if (f instanceof AbstractC20567e) {
            ByteBuffer asReadOnlyBuffer = ((AbstractC20567e) f).mo5584D().asReadOnlyBuffer();
            asReadOnlyBuffer.position(eVar.mo5444j());
            asReadOnlyBuffer.limit(eVar.mo5437s());
            i = this.f63843a.write(asReadOnlyBuffer);
            if (i > 0) {
                eVar.mo5446g(i);
            }
        } else if (f instanceof C20569g) {
            i = ((C20569g) f).m5578a(this.f63843a, eVar.mo5444j(), eVar.mo5441o());
            if (i > 0) {
                eVar.mo5446g(i);
            }
        } else if (eVar.mo5365A() != null) {
            i = this.f63843a.write(ByteBuffer.wrap(eVar.mo5365A(), eVar.mo5444j(), eVar.mo5441o()));
            if (i > 0) {
                eVar.mo5446g(i);
            }
        } else {
            throw new IOException("Not Implemented");
        }
        return i;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
        AbstractC20592e eVar4 = null;
        AbstractC20592e f = eVar == null ? null : eVar.mo5356f();
        if (eVar2 != null) {
            eVar4 = eVar2.mo5356f();
        }
        if ((this.f63843a instanceof GatheringByteChannel) && eVar != null && eVar.mo5441o() != 0 && (f instanceof AbstractC20567e) && eVar2 != null && eVar2.mo5441o() != 0 && (eVar4 instanceof AbstractC20567e)) {
            return mo5579a(eVar, ((AbstractC20567e) f).mo5584D(), eVar2, ((AbstractC20567e) eVar4).mo5584D());
        }
        int b = (eVar == null || eVar.mo5441o() <= 0) ? 0 : mo4953b(eVar);
        if ((eVar == null || eVar.mo5441o() == 0) && eVar2 != null && eVar2.mo5441o() > 0) {
            b += mo4953b(eVar2);
        }
        return ((eVar == null || eVar.mo5441o() == 0) && (eVar2 == null || eVar2.mo5441o() == 0) && eVar3 != null && eVar3.mo5441o() > 0) ? mo4953b(eVar3) + b : b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int mo5579a(AbstractC20592e eVar, ByteBuffer byteBuffer, AbstractC20592e eVar2, ByteBuffer byteBuffer2) throws IOException {
        int write;
        synchronized (this) {
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            asReadOnlyBuffer.position(eVar.mo5444j());
            asReadOnlyBuffer.limit(eVar.mo5437s());
            ByteBuffer asReadOnlyBuffer2 = byteBuffer2.asReadOnlyBuffer();
            asReadOnlyBuffer2.position(eVar2.mo5444j());
            asReadOnlyBuffer2.limit(eVar2.mo5437s());
            this.f63844b[0] = asReadOnlyBuffer;
            this.f63844b[1] = asReadOnlyBuffer2;
            write = (int) ((GatheringByteChannel) this.f63843a).write(this.f63844b);
            int o = eVar.mo5441o();
            if (write > o) {
                eVar.mo5355g();
                eVar2.mo5446g(write - o);
            } else if (write > 0) {
                eVar.mo5446g(write);
            }
        }
        return write;
    }

    /* renamed from: z */
    public ByteChannel m5586z() {
        return this.f63843a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: m */
    public String mo5388m() {
        if (this.f63845c == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this.f63846d;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.f63846d.getAddress().isAnyLocalAddress()) ? C20975u.f65392a : this.f63846d.getAddress().getHostAddress();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: n */
    public String mo5387n() {
        if (this.f63845c == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this.f63846d;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.f63846d.getAddress().isAnyLocalAddress()) ? C20975u.f65392a : this.f63846d.getAddress().getCanonicalHostName();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: o */
    public int mo5386o() {
        if (this.f63845c == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this.f63846d;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: p */
    public String mo5385p() {
        InetSocketAddress inetSocketAddress;
        if (this.f63845c == null || (inetSocketAddress = this.f63847e) == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getHostAddress();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: q */
    public String mo5384q() {
        InetSocketAddress inetSocketAddress;
        if (this.f63845c == null || (inetSocketAddress = this.f63847e) == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getCanonicalHostName();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: r */
    public int mo5383r() {
        if (this.f63845c == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this.f63847e;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: u */
    public Object mo5380u() {
        return this.f63843a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: w */
    public int mo5378w() {
        return this.f63848f;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public void mo5393a(int i) throws IOException {
        if (!(this.f63845c == null || i == this.f63848f)) {
            this.f63845c.setSoTimeout(i > 0 ? i : 0);
        }
        this.f63848f = i;
    }
}
