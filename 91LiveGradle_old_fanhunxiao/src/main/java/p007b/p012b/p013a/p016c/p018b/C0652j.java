package p007b.p012b.p013a.p016c.p018b;

import com.koushikdutta.async.http.filter.DataRemainingException;
import java.nio.ByteBuffer;
import java.util.zip.Inflater;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0601K;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0716u;

/* renamed from: b.b.a.c.b.j */
public class C0652j extends C0716u {

    /* renamed from: h */
    public static final /* synthetic */ boolean f230h = (!C0652j.class.desiredAssertionStatus());

    /* renamed from: i */
    public Inflater f231i;

    /* renamed from: j */
    public C0707n f232j;

    public C0652j() {
        this(new Inflater());
    }

    public C0652j(Inflater inflater) {
        this.f232j = new C0707n();
        this.f231i = inflater;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c, p007b.p012b.p013a.C0716u
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        try {
            ByteBuffer b = C0707n.m343b(nVar.mo11463m() * 2);
            while (nVar.mo11465o() > 0) {
                ByteBuffer n = nVar.mo11464n();
                if (n.hasRemaining()) {
                    int remaining = n.remaining();
                    this.f231i.setInput(n.array(), n.arrayOffset() + n.position(), n.remaining());
                    do {
                        b.position(b.position() + this.f231i.inflate(b.array(), b.arrayOffset() + b.position(), b.remaining()));
                        if (!b.hasRemaining()) {
                            b.flip();
                            this.f232j.mo11441a(b);
                            if (!f230h) {
                                if (remaining == 0) {
                                    throw new AssertionError();
                                }
                            }
                            b = C0707n.m343b(b.capacity() * 2);
                        }
                        if (this.f231i.needsInput()) {
                            break;
                        }
                    } while (!this.f231i.finished());
                }
                C0707n.m344c(n);
            }
            b.flip();
            this.f232j.mo11441a(b);
            C0601K.m93a(this, this.f232j);
        } catch (Exception e) {
            mo11341b(e);
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0711q
    /* renamed from: b */
    public void mo11341b(Exception exc) {
        this.f231i.end();
        if (exc != null && this.f231i.getRemaining() > 0) {
            exc = new DataRemainingException("data still remaining in inflater", exc);
        }
        super.mo11341b(exc);
    }
}
