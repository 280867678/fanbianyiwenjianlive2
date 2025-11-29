package e.j.b.n.e;

import e.j.b.o.a;

/* compiled from: BinaryShiftToken.java */
/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: c  reason: collision with root package name */
    public final short f11032c;

    /* renamed from: d  reason: collision with root package name */
    public final short f11033d;

    public b(g gVar, int i2, int i3) {
        super(gVar);
        this.f11032c = (short) i2;
        this.f11033d = (short) i3;
    }

    @Override // e.j.b.n.e.g
    public void a(a aVar, byte[] bArr) {
        int i2 = 0;
        while (true) {
            short s = this.f11033d;
            if (i2 < s) {
                if (i2 == 0 || (i2 == 31 && s <= 62)) {
                    aVar.a(31, 5);
                    short s2 = this.f11033d;
                    if (s2 > 62) {
                        aVar.a(s2 - 31, 16);
                    } else if (i2 == 0) {
                        aVar.a(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.a(s2 - 31, 5);
                    }
                }
                aVar.a(bArr[this.f11032c + i2], 8);
                i2++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f11032c);
        sb.append("::");
        sb.append((this.f11032c + this.f11033d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
