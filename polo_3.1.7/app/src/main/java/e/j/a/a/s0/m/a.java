package e.j.a.a.s0.m;

import e.j.a.a.s0.c;
import e.j.a.a.w0.v;
import java.util.List;

/* compiled from: DvbDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {
    public final b n;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        v vVar = new v(list.get(0));
        this.n = new b(vVar.A(), vVar.A());
    }

    @Override // e.j.a.a.s0.c
    public c a(byte[] bArr, int i2, boolean z) {
        if (z) {
            this.n.a();
        }
        return new c(this.n.a(bArr, i2));
    }
}
