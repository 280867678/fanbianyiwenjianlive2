package p007b.p012b.p013a;

import android.util.Log;
import com.koushikdutta.async.AsyncServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0606c;
import p007b.p012b.p013a.p014a.AbstractC0610f;
import p007b.p012b.p013a.p021e.C0693a;

/* renamed from: b.b.a.d */
public class C0684d implements AbstractC0705l {

    /* renamed from: a */
    public static final /* synthetic */ boolean f289a = (!C0684d.class.desiredAssertionStatus());

    /* renamed from: c */
    public AbstractC0709o f290c;

    /* renamed from: d */
    public SelectionKey f291d;

    /* renamed from: e */
    public AsyncServer f292e;

    /* renamed from: f */
    public C0707n f293f = new C0707n();

    /* renamed from: g */
    public C0693a f294g;

    /* renamed from: h */
    public boolean f295h;

    /* renamed from: i */
    public AbstractC0610f f296i;

    /* renamed from: j */
    public AbstractC0606c f297j;

    /* renamed from: k */
    public AbstractC0603a f298k;

    /* renamed from: l */
    public boolean f299l;

    /* renamed from: m */
    public Exception f300m;

    /* renamed from: n */
    public AbstractC0603a f301n;

    /* renamed from: o */
    public boolean f302o = false;

    /* renamed from: a */
    public final void mo11406a() {
        this.f291d.cancel();
        try {
            this.f290c.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public final void mo11407a(int i) {
        SelectionKey selectionKey;
        int i2;
        if (this.f291d.isValid()) {
            if (i <= 0) {
                selectionKey = this.f291d;
                i2 = selectionKey.interestOps() & -5;
            } else if (f289a || !this.f290c.mo11469a()) {
                selectionKey = this.f291d;
                i2 = selectionKey.interestOps() | 4;
            } else {
                throw new AssertionError();
            }
            selectionKey.interestOps(i2);
            return;
        }
        throw new IOException(new CancelledKeyException());
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: a */
    public void mo11408a(AbstractC0603a aVar) {
        this.f301n = aVar;
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: a */
    public void mo11373a(AbstractC0606c cVar) {
        this.f297j = cVar;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: a */
    public void mo11387a(AbstractC0610f fVar) {
        this.f296i = fVar;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: a */
    public void mo11388a(C0707n nVar) {
        if (this.f292e.mo34557b() != Thread.currentThread()) {
            this.f292e.mo34559b(new RunnableC0602a(this, nVar));
        } else if (!this.f290c.mo11262b()) {
            mo11410a((Exception) null);
            if (!f289a && this.f290c.mo11469a()) {
                throw new AssertionError();
            }
        } else {
            try {
                int m = nVar.mo11463m();
                ByteBuffer[] b = nVar.mo11452b();
                this.f290c.mo11260a(b);
                nVar.mo11443a(b);
                mo11407a(nVar.mo11463m());
                this.f292e.mo34558b(m - nVar.mo11463m());
            } catch (IOException unused) {
                mo11406a();
            }
        }
    }

    /* renamed from: a */
    public void mo11409a(AsyncServer asyncServer, SelectionKey selectionKey) {
        this.f292e = asyncServer;
        this.f291d = selectionKey;
    }

    /* renamed from: a */
    public void mo11410a(Exception exc) {
        if (!this.f295h) {
            this.f295h = true;
            AbstractC0603a aVar = this.f298k;
            if (aVar != null) {
                aVar.mo11271a(exc);
                this.f298k = null;
            }
        }
    }

    /* renamed from: a */
    public void mo11411a(SocketChannel socketChannel, InetSocketAddress inetSocketAddress) {
        this.f294g = new C0693a();
        this.f290c = new C0599I(socketChannel);
    }

    /* renamed from: b */
    public void mo11412b(int i) {
        try {
            this.f291d.interestOps(i | this.f291d.interestOps());
        } catch (CancelledKeyException e) {
            e.printStackTrace();
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: b */
    public void mo11392b(AbstractC0603a aVar) {
        this.f298k = aVar;
    }

    /* renamed from: b */
    public void mo11413b(Exception exc) {
        if (!this.f299l) {
            this.f299l = true;
            AbstractC0603a aVar = this.f301n;
            if (aVar != null) {
                aVar.mo11271a(exc);
            } else if (exc != null) {
                Log.e("NIO", "Unhandled exception", exc);
            }
        }
    }

    /* renamed from: b */
    public boolean mo11414b() {
        return this.f290c.mo11262b() && this.f291d.isValid();
    }

    @Override // p007b.p012b.p013a.AbstractC0712r, p007b.p012b.p013a.AbstractC0710p, p007b.p012b.p013a.AbstractC0705l
    /* renamed from: c */
    public AsyncServer mo11393c() {
        return this.f292e;
    }

    /* renamed from: c */
    public void mo11415c(Exception exc) {
        if (this.f293f.mo11458h()) {
            this.f300m = exc;
        } else {
            mo11413b(exc);
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    public void close() {
        mo11406a();
        mo11410a((Exception) null);
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: d */
    public void mo11375d() {
        if (this.f292e.mo34557b() != Thread.currentThread()) {
            this.f292e.mo34559b(new RunnableC0625c(this));
        } else if (this.f302o) {
            this.f302o = false;
            try {
                this.f291d.interestOps(this.f291d.interestOps() | 1);
            } catch (Exception unused) {
            }
            mo11420k();
            if (!mo11414b()) {
                mo11415c(this.f300m);
            }
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: e */
    public String mo11417e() {
        return null;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    public void end() {
        this.f290c.mo11263c();
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: f */
    public boolean mo11376f() {
        return this.f302o;
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: g */
    public AbstractC0606c mo11377g() {
        return this.f297j;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: h */
    public AbstractC0610f mo11397h() {
        return this.f296i;
    }

    /* renamed from: i */
    public void mo11418i() {
        if (!this.f290c.mo11469a()) {
            SelectionKey selectionKey = this.f291d;
            selectionKey.interestOps(selectionKey.interestOps() & -5);
        }
        AbstractC0610f fVar = this.f296i;
        if (fVar != null) {
            fVar.mo11243a();
        }
    }

    /* renamed from: j */
    public int mo11419j() {
        long j;
        int i;
        mo11420k();
        boolean z = false;
        if (this.f302o) {
            return 0;
        }
        ByteBuffer a = this.f294g.mo11427a();
        try {
            j = (long) this.f290c.read(a);
        } catch (Exception e) {
            mo11406a();
            mo11415c(e);
            mo11410a(e);
            j = -1;
        }
        int i2 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i2 < 0) {
            mo11406a();
            z = true;
            i = 0;
        } else {
            i = (int) (((long) 0) + j);
        }
        if (i2 > 0) {
            this.f294g.mo11429a(j);
            a.flip();
            this.f293f.mo11441a(a);
            C0601K.m93a(this, this.f293f);
        } else {
            C0707n.m344c(a);
        }
        if (z) {
            mo11415c(null);
            mo11410a((Exception) null);
        }
        return i;
    }

    /* renamed from: k */
    public final void mo11420k() {
        if (this.f293f.mo11458h()) {
            C0601K.m93a(this, this.f293f);
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    public void pause() {
        if (this.f292e.mo34557b() != Thread.currentThread()) {
            this.f292e.mo34559b(new RunnableC0611b(this));
        } else if (!this.f302o) {
            this.f302o = true;
            try {
                this.f291d.interestOps(this.f291d.interestOps() & -2);
            } catch (Exception unused) {
            }
        }
    }
}
