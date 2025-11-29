package org.eclipse.jetty.p561io.bio;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.bio.a */
/* loaded from: classes.dex */
public class C20587a extends C20588b {

    /* renamed from: i */
    private static final AbstractC20904e f63953i = C20902d.m3444a(C20587a.class);

    /* renamed from: a */
    final Socket f63954a;

    /* renamed from: b */
    final InetSocketAddress f63955b;

    /* renamed from: c */
    final InetSocketAddress f63956c;

    public C20587a(Socket socket) throws IOException {
        super(socket.getInputStream(), socket.getOutputStream());
        this.f63954a = socket;
        this.f63955b = (InetSocketAddress) this.f63954a.getLocalSocketAddress();
        this.f63956c = (InetSocketAddress) this.f63954a.getRemoteSocketAddress();
        super.mo5393a(this.f63954a.getSoTimeout());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20587a(Socket socket, int i) throws IOException {
        super(socket.getInputStream(), socket.getOutputStream());
        this.f63954a = socket;
        this.f63955b = (InetSocketAddress) this.f63954a.getLocalSocketAddress();
        this.f63956c = (InetSocketAddress) this.f63954a.getRemoteSocketAddress();
        this.f63954a.setSoTimeout(i > 0 ? i : 0);
        super.mo5393a(i);
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: t */
    public boolean mo5381t() {
        Socket socket;
        return super.mo5381t() && (socket = this.f63954a) != null && !socket.isClosed();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: i */
    public boolean mo5389i() {
        Socket socket = this.f63954a;
        if (socket instanceof SSLSocket) {
            return super.mo5389i();
        }
        return socket.isClosed() || this.f63954a.isInputShutdown();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: f */
    public boolean mo5390f() {
        Socket socket = this.f63954a;
        if (socket instanceof SSLSocket) {
            return super.mo5390f();
        }
        return socket.isClosed() || this.f63954a.isOutputShutdown();
    }

    /* renamed from: a */
    protected final void m5485a() throws IOException {
        if (!this.f63954a.isClosed()) {
            if (!this.f63954a.isOutputShutdown()) {
                this.f63954a.shutdownOutput();
            }
            if (this.f63954a.isInputShutdown()) {
                this.f63954a.close();
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: c */
    public void mo4646c() throws IOException {
        if (this.f63954a instanceof SSLSocket) {
            super.mo4646c();
        } else {
            m5485a();
        }
    }

    /* renamed from: d */
    public void m5484d() throws IOException {
        if (!this.f63954a.isClosed()) {
            if (!this.f63954a.isInputShutdown()) {
                this.f63954a.shutdownInput();
            }
            if (this.f63954a.isOutputShutdown()) {
                this.f63954a.close();
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: g */
    public void mo4645g() throws IOException {
        if (this.f63954a instanceof SSLSocket) {
            super.mo4645g();
        } else {
            m5484d();
        }
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: j */
    public void mo4644j() throws IOException {
        this.f63954a.close();
        this.f63957d = null;
        this.f63958e = null;
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: m */
    public String mo5388m() {
        InetSocketAddress inetSocketAddress = this.f63955b;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.f63955b.getAddress().isAnyLocalAddress()) ? C20975u.f65392a : this.f63955b.getAddress().getHostAddress();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: n */
    public String mo5387n() {
        InetSocketAddress inetSocketAddress = this.f63955b;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.f63955b.getAddress().isAnyLocalAddress()) ? C20975u.f65392a : this.f63955b.getAddress().getCanonicalHostName();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: o */
    public int mo5386o() {
        InetSocketAddress inetSocketAddress = this.f63955b;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: p */
    public String mo5385p() {
        InetAddress address;
        InetSocketAddress inetSocketAddress = this.f63956c;
        if (inetSocketAddress == null || (address = inetSocketAddress.getAddress()) == null) {
            return null;
        }
        return address.getHostAddress();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: q */
    public String mo5384q() {
        InetSocketAddress inetSocketAddress = this.f63956c;
        if (inetSocketAddress == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getCanonicalHostName();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: r */
    public int mo5383r() {
        InetSocketAddress inetSocketAddress = this.f63956c;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: u */
    public Object mo5380u() {
        return this.f63954a;
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public void mo5393a(int i) throws IOException {
        if (i != mo5378w()) {
            this.f63954a.setSoTimeout(i > 0 ? i : 0);
        }
        super.mo5393a(i);
    }

    @Override // org.eclipse.jetty.p561io.bio.C20588b
    /* renamed from: e */
    protected void mo5481e() throws IOException {
        try {
            if (!mo5389i()) {
                mo4645g();
            }
        } catch (IOException e) {
            f63953i.mo3390d(e);
            this.f63954a.close();
        }
    }

    public String toString() {
        return this.f63955b + " <--> " + this.f63956c;
    }
}
