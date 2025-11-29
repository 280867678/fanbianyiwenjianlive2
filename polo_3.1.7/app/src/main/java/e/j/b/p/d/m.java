package e.j.b.p.d;

/* compiled from: X12Encoder.java */
/* loaded from: classes.dex */
public final class m extends c {
    @Override // e.j.b.p.d.c
    public int a() {
        return 3;
    }

    @Override // e.j.b.p.d.c, e.j.b.p.d.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char c2 = hVar.c();
            hVar.f11134f++;
            a(c2, sb);
            if (sb.length() % 3 == 0) {
                c.b(hVar, sb);
                if (j.a(hVar.d(), hVar.f11134f, a()) != a()) {
                    hVar.b(0);
                    break;
                }
            }
        }
        a(hVar, sb);
    }

    @Override // e.j.b.p.d.c
    public int a(char c2, StringBuilder sb) {
        if (c2 == '\r') {
            sb.append((char) 0);
        } else if (c2 == ' ') {
            sb.append((char) 3);
        } else if (c2 == '*') {
            sb.append((char) 1);
        } else if (c2 == '>') {
            sb.append((char) 2);
        } else if (c2 >= '0' && c2 <= '9') {
            sb.append((char) ((c2 - '0') + 4));
        } else if (c2 < 'A' || c2 > 'Z') {
            j.a(c2);
            throw null;
        } else {
            sb.append((char) ((c2 - 'A') + 14));
        }
        return 1;
    }

    @Override // e.j.b.p.d.c
    public void a(h hVar, StringBuilder sb) {
        hVar.l();
        int a2 = hVar.g().a() - hVar.a();
        hVar.f11134f -= sb.length();
        if (hVar.f() > 1 || a2 > 1 || hVar.f() != a2) {
            hVar.a((char) 254);
        }
        if (hVar.e() < 0) {
            hVar.b(0);
        }
    }
}
