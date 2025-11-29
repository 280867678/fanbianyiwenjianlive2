package p007b.p012b.p013a;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* renamed from: b.b.a.w */
public class C0718w implements AbstractC0606c {

    /* renamed from: a */
    public static final /* synthetic */ boolean f349a = (!C0718w.class.desiredAssertionStatus());

    /* renamed from: b */
    public Charset f350b;

    /* renamed from: c */
    public C0707n f351c;

    /* renamed from: d */
    public AbstractC0719a f352d;

    /* renamed from: b.b.a.w$a */
    public interface AbstractC0719a {
        /* renamed from: a */
        void mo11316a(String str);
    }

    public C0718w() {
        this(null);
    }

    public C0718w(Charset charset) {
        this.f351c = new C0707n();
        this.f350b = charset;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        ByteBuffer allocate = ByteBuffer.allocate(nVar.mo11463m());
        while (nVar.mo11463m() > 0) {
            byte a = nVar.mo11440a();
            if (a != 10) {
                allocate.put(a);
            } else if (f349a || this.f352d != null) {
                allocate.flip();
                this.f351c.mo11441a(allocate);
                this.f352d.mo11316a(this.f351c.mo11450b(this.f350b));
                this.f351c = new C0707n();
                return;
            } else {
                throw new AssertionError();
            }
        }
        allocate.flip();
        this.f351c.mo11441a(allocate);
    }

    /* renamed from: a */
    public void mo11475a(AbstractC0719a aVar) {
        this.f352d = aVar;
    }
}
