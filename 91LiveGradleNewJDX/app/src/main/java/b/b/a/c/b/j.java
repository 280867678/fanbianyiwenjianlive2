package b.b.a.c.b;

import b.b.a.K;
import b.b.a.n;
import b.b.a.p;
import b.b.a.u;
import com.koushikdutta.async.http.filter.DataRemainingException;
import java.nio.ByteBuffer;
import java.util.zip.Inflater;

/* loaded from: classes2.dex */
public class j extends u {
    public static final /* synthetic */ boolean h = !j.class.desiredAssertionStatus();
    public Inflater i;
    public n j;

    public j() {
        this(new Inflater());
    }

    public j(Inflater inflater) {
        this.j = new n();
        this.i = inflater;
    }

    @Override // b.b.a.u, b.b.a.a.c
    public void a(p pVar, n nVar) {
        try {
            ByteBuffer b2 = n.b(nVar.m() * 2);
            while (nVar.o() > 0) {
                ByteBuffer n = nVar.n();
                if (n.hasRemaining()) {
                    int remaining = n.remaining();
                    this.i.setInput(n.array(), n.arrayOffset() + n.position(), n.remaining());
                    do {
                        b2.position(b2.position() + this.i.inflate(b2.array(), b2.arrayOffset() + b2.position(), b2.remaining()));
                        if (!b2.hasRemaining()) {
                            b2.flip();
                            this.j.a(b2);
                            if (!h && remaining == 0) {
                                throw new AssertionError();
                            }
                            b2 = n.b(b2.capacity() * 2);
                        }
                        if (!this.i.needsInput()) {
                        }
                    } while (!this.i.finished());
                }
                n.c(n);
            }
            b2.flip();
            this.j.a(b2);
            K.a(this, this.j);
        } catch (Exception e) {
            b(e);
        }
    }

    @Override // b.b.a.q
    public void b(Exception exc) {
        this.i.end();
        if (exc != null && this.i.getRemaining() > 0) {
            exc = new DataRemainingException("data still remaining in inflater", exc);
        }
        super.b(exc);
    }
}
