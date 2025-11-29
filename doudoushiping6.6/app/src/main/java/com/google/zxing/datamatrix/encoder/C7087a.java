package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.a */
/* loaded from: classes4.dex */
public final class C7087a implements AbstractC7093g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public int mo46573a() {
        return 0;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public void mo46571a(C7094h hVar) {
        if (C7096j.m46605a(hVar.m46630a(), hVar.f23324a) >= 2) {
            hVar.m46629a(m46651a(hVar.m46630a().charAt(hVar.f23324a), hVar.m46630a().charAt(hVar.f23324a + 1)));
            hVar.f23324a += 2;
            return;
        }
        char b = hVar.m46624b();
        int a = C7096j.m46604a(hVar.m46630a(), hVar.f23324a, mo46573a());
        if (a != mo46573a()) {
            if (a == 1) {
                hVar.m46629a((char) 230);
                hVar.m46623b(1);
            } else if (a == 2) {
                hVar.m46629a((char) 239);
                hVar.m46623b(2);
            } else if (a == 3) {
                hVar.m46629a((char) 238);
                hVar.m46623b(3);
            } else if (a == 4) {
                hVar.m46629a((char) 240);
                hVar.m46623b(4);
            } else if (a == 5) {
                hVar.m46629a((char) 231);
                hVar.m46623b(5);
            } else {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(a)));
            }
        } else if (C7096j.m46599b(b)) {
            hVar.m46629a((char) 235);
            hVar.m46629a((char) ((b - 128) + 1));
            hVar.f23324a++;
        } else {
            hVar.m46629a((char) (b + 1));
            hVar.f23324a++;
        }
    }

    /* renamed from: a */
    private static char m46651a(char c, char c2) {
        if (C7096j.m46607a(c) && C7096j.m46607a(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }
}
