package b.b.a.c.b;

import b.b.a.F;
import b.b.a.a.c;
import b.b.a.p;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.Locale;

/* loaded from: classes2.dex */
public class h implements F.b<byte[]> {

    /* renamed from: a */
    public int f83a;

    /* renamed from: b */
    public boolean f84b;
    public final /* synthetic */ p c;
    public final /* synthetic */ F d;
    public final /* synthetic */ i e;

    public h(i iVar, p pVar, F f) {
        this.e = iVar;
        this.c = pVar;
        this.d = f;
    }

    public static /* synthetic */ void a(h hVar) {
        hVar.b();
    }

    public final void a() {
        if (this.f84b) {
            this.d.a(2, new g(this));
            return;
        }
        i iVar = this.e;
        iVar.k = false;
        iVar.a(this.c);
    }

    public void a(byte[] bArr) {
        short a2 = i.a(bArr, 0, ByteOrder.LITTLE_ENDIAN);
        boolean z = true;
        if (a2 != -29921) {
            this.e.b(new IOException(String.format(Locale.ENGLISH, "unknown format (magic number %x)", Short.valueOf(a2))));
            this.c.a(new c.a());
            return;
        }
        this.f83a = bArr[3];
        if ((this.f83a & 2) == 0) {
            z = false;
        }
        this.f84b = z;
        if (this.f84b) {
            this.e.l.update(bArr, 0, bArr.length);
        }
        if ((this.f83a & 4) != 0) {
            this.d.a(2, new e(this));
        } else {
            b();
        }
    }

    public final void b() {
        F f = new F(this.c);
        f fVar = new f(this);
        int i = this.f83a;
        if ((i & 8) != 0) {
            f.a((byte) 0, fVar);
        } else if ((i & 16) != 0) {
            f.a((byte) 0, fVar);
        } else {
            a();
        }
    }
}
