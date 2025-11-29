package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.m */
/* loaded from: classes2.dex */
public final class X12Encoder extends C40Encoder {
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public int mo15284a() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public void mo15282a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m15327h()) {
                break;
            }
            char b = hVar.m15335b();
            hVar.f26210a++;
            mo15283a(b, sb);
            if (sb.length() % 3 == 0) {
                m15360a(hVar, sb);
                if (C4647j.m15315a(hVar.m15341a(), hVar.f26210a, mo15284a()) != mo15284a()) {
                    hVar.m15334b(0);
                    break;
                }
            }
        }
        mo15281b(hVar, sb);
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    /* renamed from: a */
    int mo15283a(char c, StringBuilder sb) {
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
            C4647j.m15309c(c);
        } else {
            sb.append((char) ((c - 'A') + 14));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    /* renamed from: b */
    void mo15281b(EncoderContext hVar, StringBuilder sb) {
        hVar.m15324k();
        int g = hVar.m15325j().m15288g() - hVar.m15330e();
        hVar.f26210a -= sb.length();
        if (hVar.m15326i() > 1 || g > 1 || hVar.m15326i() != g) {
            hVar.m15340a((char) 254);
        }
        if (hVar.m15329f() < 0) {
            hVar.m15334b(0);
        }
    }
}
