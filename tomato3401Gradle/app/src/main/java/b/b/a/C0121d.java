package b.b.a;

import android.util.Log;
import b.b.a.a.c;
import b.b.a.a.f;
import b.b.a.e.a;
import com.koushikdutta.async.AsyncServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;

/* renamed from: b.b.a.d  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0121d implements l {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ boolean f110a = !C0121d.class.desiredAssertionStatus();
    public o c;
    public SelectionKey d;
    public AsyncServer e;
    public a g;
    public boolean h;
    public f i;
    public c j;
    public b.b.a.a.a k;
    public boolean l;
    public Exception m;
    public b.b.a.a.a n;
    public n f = new n();
    public boolean o = false;

    public final void a() {
        this.d.cancel();
        try {
            this.c.close();
        } catch (IOException unused) {
        }
    }

    public final void a(int i) {
        SelectionKey selectionKey;
        int i2;
        if (this.d.isValid()) {
            if (i <= 0) {
                selectionKey = this.d;
                i2 = selectionKey.interestOps() & (-5);
            } else if (f110a || !this.c.a()) {
                selectionKey = this.d;
                i2 = selectionKey.interestOps() | 4;
            } else {
                throw new AssertionError();
            }
            selectionKey.interestOps(i2);
            return;
        }
        throw new IOException(new CancelledKeyException());
    }

    @Override // b.b.a.p
    public void a(b.b.a.a.a aVar) {
        this.n = aVar;
    }

    @Override // b.b.a.p
    public void a(c cVar) {
        this.j = cVar;
    }

    @Override // b.b.a.r
    public void a(f fVar) {
        this.i = fVar;
    }

    @Override // b.b.a.r
    public void a(n nVar) {
        if (this.e.b() != Thread.currentThread()) {
            this.e.b(new RunnableC0118a(this, nVar));
        } else if (!this.c.b()) {
            a((Exception) null);
            if (!f110a && this.c.a()) {
                throw new AssertionError();
            }
        } else {
            try {
                int m = nVar.m();
                ByteBuffer[] b2 = nVar.b();
                this.c.a(b2);
                nVar.a(b2);
                a(nVar.m());
                this.e.b(m - nVar.m());
            } catch (IOException unused) {
                a();
            }
        }
    }

    public void a(AsyncServer asyncServer, SelectionKey selectionKey) {
        this.e = asyncServer;
        this.d = selectionKey;
    }

    public void a(Exception exc) {
        if (!this.h) {
            this.h = true;
            b.b.a.a.a aVar = this.k;
            if (aVar != null) {
                aVar.a(exc);
                this.k = null;
            }
        }
    }

    public void a(SocketChannel socketChannel, InetSocketAddress inetSocketAddress) {
        this.g = new a();
        this.c = new I(socketChannel);
    }

    public void b(int i) {
        try {
            this.d.interestOps(i | this.d.interestOps());
        } catch (CancelledKeyException e) {
            e.printStackTrace();
        }
    }

    @Override // b.b.a.r
    public void b(b.b.a.a.a aVar) {
        this.k = aVar;
    }

    public void b(Exception exc) {
        if (!this.l) {
            this.l = true;
            b.b.a.a.a aVar = this.n;
            if (aVar != null) {
                aVar.a(exc);
            } else if (exc != null) {
                Log.e("NIO", "Unhandled exception", exc);
            }
        }
    }

    public boolean b() {
        return this.c.b() && this.d.isValid();
    }

    @Override // b.b.a.l, b.b.a.p, b.b.a.r
    public AsyncServer c() {
        return this.e;
    }

    public void c(Exception exc) {
        if (this.f.h()) {
            this.m = exc;
        } else {
            b(exc);
        }
    }

    @Override // b.b.a.p
    public void close() {
        a();
        a((Exception) null);
    }

    @Override // b.b.a.p
    public void d() {
        if (this.e.b() != Thread.currentThread()) {
            this.e.b(new RunnableC0120c(this));
        } else if (this.o) {
            this.o = false;
            try {
                this.d.interestOps(this.d.interestOps() | 1);
            } catch (Exception unused) {
            }
            k();
            if (!b()) {
                c(this.m);
            }
        }
    }

    @Override // b.b.a.p
    public String e() {
        return null;
    }

    @Override // b.b.a.r
    public void end() {
        this.c.c();
    }

    @Override // b.b.a.p
    public boolean f() {
        return this.o;
    }

    @Override // b.b.a.p
    public c g() {
        return this.j;
    }

    @Override // b.b.a.r
    public f h() {
        return this.i;
    }

    public void i() {
        if (!this.c.a()) {
            SelectionKey selectionKey = this.d;
            selectionKey.interestOps(selectionKey.interestOps() & (-5));
        }
        f fVar = this.i;
        if (fVar != null) {
            fVar.a();
        }
    }

    public int j() {
        long j;
        int i;
        k();
        boolean z = false;
        if (this.o) {
            return 0;
        }
        ByteBuffer a2 = this.g.a();
        try {
            j = this.c.read(a2);
        } catch (Exception e) {
            j = -1;
            a();
            c(e);
            a(e);
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i2 < 0) {
            a();
            z = true;
            i = 0;
        } else {
            i = (int) (0 + j);
        }
        if (i2 > 0) {
            this.g.a(j);
            a2.flip();
            this.f.a(a2);
            K.a(this, this.f);
        } else {
            n.c(a2);
        }
        if (z) {
            c(null);
            a((Exception) null);
        }
        return i;
    }

    public final void k() {
        if (this.f.h()) {
            K.a(this, this.f);
        }
    }

    @Override // b.b.a.p
    public void pause() {
        if (this.e.b() != Thread.currentThread()) {
            this.e.b(new RunnableC0119b(this));
        } else if (!this.o) {
            this.o = true;
            try {
                this.d.interestOps(this.d.interestOps() & (-2));
            } catch (Exception unused) {
            }
        }
    }
}
