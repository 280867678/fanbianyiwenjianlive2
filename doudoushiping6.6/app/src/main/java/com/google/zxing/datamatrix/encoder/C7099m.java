package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.m */
/* loaded from: classes4.dex */
public final class C7099m extends C7089c {
    @Override // com.google.zxing.datamatrix.encoder.C7089c, com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public int mo46573a() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.C7089c, com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public void mo46571a(C7094h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m46616h()) {
                break;
            }
            char b = hVar.m46624b();
            hVar.f23324a++;
            mo46572a(b, sb);
            if (sb.length() % 3 == 0) {
                m46649a(hVar, sb);
                if (C7096j.m46604a(hVar.m46630a(), hVar.f23324a, mo46573a()) != mo46573a()) {
                    hVar.m46623b(0);
                    break;
                }
            }
        }
        mo46570b(hVar, sb);
    }

    @Override // com.google.zxing.datamatrix.encoder.C7089c
    /* renamed from: a */
    int mo46572a(char c, StringBuilder sb) {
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
            C7096j.m46598c(c);
        } else {
            sb.append((char) ((c - 'A') + 14));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.C7089c
    /* renamed from: b */
    void mo46570b(C7094h hVar, StringBuilder sb) {
        hVar.m46613k();
        int g = hVar.m46614j().m46577g() - hVar.m46619e();
        hVar.f23324a -= sb.length();
        if (hVar.m46615i() > 1 || g > 1 || hVar.m46615i() != g) {
            hVar.m46629a((char) 254);
        }
        if (hVar.m46618f() < 0) {
            hVar.m46623b(0);
        }
    }
}
