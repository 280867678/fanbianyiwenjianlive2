package b.b.a;

import b.b.a.a.c;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public class w implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ boolean f120a = !w.class.desiredAssertionStatus();

    /* renamed from: b  reason: collision with root package name */
    public Charset f121b;
    public n c;
    public a d;

    /* loaded from: classes2.dex */
    public interface a {
        void a(String str);
    }

    public w() {
        this(null);
    }

    public w(Charset charset) {
        this.c = new n();
        this.f121b = charset;
    }

    @Override // b.b.a.a.c
    public void a(p pVar, n nVar) {
        ByteBuffer allocate = ByteBuffer.allocate(nVar.m());
        while (nVar.m() > 0) {
            byte a2 = nVar.a();
            if (a2 != 10) {
                allocate.put(a2);
            } else if (f120a || this.d != null) {
                allocate.flip();
                this.c.a(allocate);
                this.d.a(this.c.b(this.f121b));
                this.c = new n();
                return;
            } else {
                throw new AssertionError();
            }
        }
        allocate.flip();
        this.c.a(allocate);
    }

    public void a(a aVar) {
        this.d = aVar;
    }
}
