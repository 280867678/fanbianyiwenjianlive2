package p067e.p170j.p222b.p229p.p231d;

/* renamed from: e.j.b.p.d.m */
/* loaded from: classes.dex */
public final class X12Encoder extends C40Encoder {
    @Override // p067e.p170j.p222b.p229p.p231d.C40Encoder
    /* renamed from: a */
    public int mo5634a() {
        return 3;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.C40Encoder, p067e.p170j.p222b.p229p.p231d.AbstractC4678g
    /* renamed from: a */
    public void mo5632a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m5668i()) {
                break;
            }
            char c = hVar.m5675c();
            hVar.f16762f++;
            mo5633a(c, sb);
            if (sb.length() % 3 == 0) {
                C40Encoder.m5698b(hVar, sb);
                if (C4679j.m5658a(hVar.m5673d(), hVar.f16762f, mo5634a()) != mo5634a()) {
                    hVar.m5676b(0);
                    break;
                }
            }
        }
        mo5631a(hVar, sb);
    }

    @Override // p067e.p170j.p222b.p229p.p231d.C40Encoder
    /* renamed from: a */
    public int mo5633a(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) ((c - '0') + 4));
        } else if (c < 'A' || c > 'Z') {
            C4679j.m5661a(c);
            throw null;
        } else {
            sb.append((char) ((c - 'A') + 14));
        }
        return 1;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.C40Encoder
    /* renamed from: a */
    public void mo5631a(EncoderContext hVar, StringBuilder sb) {
        hVar.m5665l();
        int a = hVar.m5670g().m5646a() - hVar.m5683a();
        hVar.f16762f -= sb.length();
        if (hVar.m5671f() > 1 || a > 1 || hVar.m5671f() != a) {
            hVar.m5682a((char) 254);
        }
        if (hVar.m5672e() < 0) {
            hVar.m5676b(0);
        }
    }
}
