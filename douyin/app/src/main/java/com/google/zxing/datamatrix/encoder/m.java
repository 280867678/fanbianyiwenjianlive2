package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: X12Encoder.java */
/* loaded from: classes2.dex */
public final class m extends c {
    @Override // com.google.zxing.datamatrix.encoder.c, com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.c, com.google.zxing.datamatrix.encoder.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char d2 = hVar.d();
            hVar.f++;
            a(d2, sb);
            if (sb.length() % 3 == 0) {
                c.b(hVar, sb);
                if (j.a(hVar.e(), hVar.f, a()) != a()) {
                    hVar.b(0);
                    break;
                }
            }
        }
        a(hVar, sb);
    }

    @Override // com.google.zxing.datamatrix.encoder.c
    int a(char c2, StringBuilder sb) {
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
        } else {
            sb.append((char) ((c2 - 'A') + 14));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.c
    void a(h hVar, StringBuilder sb) {
        hVar.l();
        int b2 = hVar.h().b() - hVar.a();
        hVar.f -= sb.length();
        if (hVar.g() > 1 || b2 > 1 || hVar.g() != b2) {
            hVar.a((char) 254);
        }
        if (hVar.f() < 0) {
            hVar.b(0);
        }
    }
}
