package e.j.b.p.d;

import io.agora.rtc.Constants;

/* compiled from: ASCIIEncoder.java */
/* loaded from: classes.dex */
public final class a implements g {
    public int a() {
        return 0;
    }

    @Override // e.j.b.p.d.g
    public void a(h hVar) {
        if (j.a(hVar.d(), hVar.f11134f) >= 2) {
            hVar.a(a(hVar.d().charAt(hVar.f11134f), hVar.d().charAt(hVar.f11134f + 1)));
            hVar.f11134f += 2;
            return;
        }
        char c2 = hVar.c();
        int a2 = j.a(hVar.d(), hVar.f11134f, a());
        if (a2 != a()) {
            if (a2 == 1) {
                hVar.a((char) 230);
                hVar.b(1);
            } else if (a2 == 2) {
                hVar.a((char) 239);
                hVar.b(2);
            } else if (a2 == 3) {
                hVar.a((char) 238);
                hVar.b(3);
            } else if (a2 == 4) {
                hVar.a((char) 240);
                hVar.b(4);
            } else if (a2 == 5) {
                hVar.a((char) 231);
                hVar.b(5);
            } else {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(a2)));
            }
        } else if (j.c(c2)) {
            hVar.a((char) 235);
            hVar.a((char) ((c2 - 128) + 1));
            hVar.f11134f++;
        } else {
            hVar.a((char) (c2 + 1));
            hVar.f11134f++;
        }
    }

    public static char a(char c2, char c3) {
        if (j.b(c2) && j.b(c3)) {
            return (char) (((c2 - '0') * 10) + (c3 - '0') + Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED);
        }
        throw new IllegalArgumentException("not digits: " + c2 + c3);
    }
}
