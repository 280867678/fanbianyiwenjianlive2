package com.google.zxing.datamatrix.encoder;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ASCIIEncoder.java */
/* loaded from: classes2.dex */
public final class a implements g {
    @Override // com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 0;
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void a(h hVar) {
        if (j.a(hVar.e(), hVar.f) >= 2) {
            hVar.a(a(hVar.e().charAt(hVar.f), hVar.e().charAt(hVar.f + 1)));
            hVar.f += 2;
            return;
        }
        char d2 = hVar.d();
        int a2 = j.a(hVar.e(), hVar.f, a());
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
        } else if (j.c(d2)) {
            hVar.a((char) 235);
            hVar.a((char) ((d2 - 128) + 1));
            hVar.f++;
        } else {
            hVar.a((char) (d2 + 1));
            hVar.f++;
        }
    }

    private static char a(char c2, char c3) {
        if (j.b(c2) && j.b(c3)) {
            return (char) (((c2 - '0') * 10) + (c3 - '0') + TsExtractor.z);
        }
        throw new IllegalArgumentException("not digits: " + c2 + c3);
    }
}
