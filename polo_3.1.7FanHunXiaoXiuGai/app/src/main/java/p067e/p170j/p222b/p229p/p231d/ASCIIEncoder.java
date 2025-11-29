package p067e.p170j.p222b.p229p.p231d;

import io.agora.rtc.Constants;

/* renamed from: e.j.b.p.d.a */
/* loaded from: classes.dex */
public final class ASCIIEncoder implements AbstractC4678g {
    /* renamed from: a */
    public int m5704a() {
        return 0;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.AbstractC4678g
    /* renamed from: a */
    public void mo5632a(EncoderContext hVar) {
        if (C4679j.m5659a(hVar.m5673d(), hVar.f16762f) >= 2) {
            hVar.m5682a(m5703a(hVar.m5673d().charAt(hVar.f16762f), hVar.m5673d().charAt(hVar.f16762f + 1)));
            hVar.f16762f += 2;
            return;
        }
        char c = hVar.m5675c();
        int a = C4679j.m5658a(hVar.m5673d(), hVar.f16762f, m5704a());
        if (a != m5704a()) {
            if (a == 1) {
                hVar.m5682a((char) 230);
                hVar.m5676b(1);
            } else if (a == 2) {
                hVar.m5682a((char) 239);
                hVar.m5676b(2);
            } else if (a == 3) {
                hVar.m5682a((char) 238);
                hVar.m5676b(3);
            } else if (a == 4) {
                hVar.m5682a((char) 240);
                hVar.m5676b(4);
            } else if (a == 5) {
                hVar.m5682a((char) 231);
                hVar.m5676b(5);
            } else {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(a)));
            }
        } else if (C4679j.m5653c(c)) {
            hVar.m5682a((char) 235);
            hVar.m5682a((char) ((c - 128) + 1));
            hVar.f16762f++;
        } else {
            hVar.m5682a((char) (c + 1));
            hVar.f16762f++;
        }
    }

    /* renamed from: a */
    public static char m5703a(char c, char c2) {
        if (C4679j.m5654b(c) && C4679j.m5654b(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }
}
