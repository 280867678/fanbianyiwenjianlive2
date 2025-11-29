package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.m */
/* loaded from: classes.dex */
public final class X12Encoder extends C40Encoder {
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public int mo12699a() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public void mo12697a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m12742h()) {
                break;
            }
            char b = hVar.m12750b();
            hVar.f24184a++;
            mo12698a(b, sb);
            if (sb.length() % 3 == 0) {
                m12775a(hVar, sb);
                if (C4284j.m12730a(hVar.m12756a(), hVar.f24184a, mo12699a()) != mo12699a()) {
                    hVar.m12749b(0);
                    break;
                }
            }
        }
        mo12696b(hVar, sb);
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    /* renamed from: a */
    int mo12698a(char c, StringBuilder sb) {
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
            C4284j.m12724c(c);
        } else {
            sb.append((char) ((c - 'A') + 14));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    /* renamed from: b */
    void mo12696b(EncoderContext hVar, StringBuilder sb) {
        hVar.m12739k();
        int g = hVar.m12740j().m12703g() - hVar.m12745e();
        hVar.f24184a -= sb.length();
        if (hVar.m12741i() > 1 || g > 1 || hVar.m12741i() != g) {
            hVar.m12755a((char) 254);
        }
        if (hVar.m12744f() < 0) {
            hVar.m12749b(0);
        }
    }
}
