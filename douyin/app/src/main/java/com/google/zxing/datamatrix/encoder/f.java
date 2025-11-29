package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EdifactEncoder.java */
/* loaded from: classes2.dex */
public final class f implements g {
    @Override // com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 4;
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            a(hVar.d(), sb);
            hVar.f++;
            if (sb.length() >= 4) {
                hVar.a(a(sb, 0));
                sb.delete(0, 4);
                if (j.a(hVar.e(), hVar.f, a()) != a()) {
                    hVar.b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        a(hVar, sb);
    }

    private static void a(h hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length != 0) {
                boolean z = true;
                if (length == 1) {
                    hVar.l();
                    int b2 = hVar.h().b() - hVar.a();
                    int g = hVar.g();
                    if (g > b2) {
                        hVar.c(hVar.a() + 1);
                        b2 = hVar.h().b() - hVar.a();
                    }
                    if (g <= b2 && b2 <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i = length - 1;
                    String a2 = a(charSequence, 0);
                    if (!(!hVar.i()) || i > 2) {
                        z = false;
                    }
                    if (i <= 2) {
                        hVar.c(hVar.a() + i);
                        if (hVar.h().b() - hVar.a() >= 3) {
                            hVar.c(hVar.a() + a2.length());
                            z = false;
                        }
                    }
                    if (z) {
                        hVar.k();
                        hVar.f -= i;
                    } else {
                        hVar.a(a2);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            hVar.b(0);
        }
    }

    private static void a(char c2, StringBuilder sb) {
        if (c2 >= ' ' && c2 <= '?') {
            sb.append(c2);
        } else if (c2 < '@' || c2 > '^') {
            j.a(c2);
        } else {
            sb.append((char) (c2 - '@'));
        }
    }

    private static String a(CharSequence charSequence, int i) {
        int length = charSequence.length() - i;
        if (length != 0) {
            char charAt = charSequence.charAt(i);
            char c2 = 0;
            char charAt2 = length >= 2 ? charSequence.charAt(i + 1) : (char) 0;
            char charAt3 = length >= 3 ? charSequence.charAt(i + 2) : (char) 0;
            if (length >= 4) {
                c2 = charSequence.charAt(i + 3);
            }
            int i2 = (charAt << 18) + (charAt2 << '\f') + (charAt3 << 6) + c2;
            char c3 = (char) ((i2 >> 8) & 255);
            char c4 = (char) (i2 & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append((char) ((i2 >> 16) & 255));
            if (length >= 2) {
                sb.append(c3);
            }
            if (length >= 3) {
                sb.append(c4);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
