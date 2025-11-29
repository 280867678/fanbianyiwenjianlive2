package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: C40Encoder.java */
/* loaded from: classes2.dex */
public class c implements g {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(h hVar, StringBuilder sb) {
        hVar.a(a(sb, 0));
        sb.delete(0, 3);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char d2 = hVar.d();
            hVar.f++;
            int a2 = a(d2, sb);
            int a3 = hVar.a() + ((sb.length() / 3) << 1);
            hVar.c(a3);
            int b2 = hVar.h().b() - a3;
            if (hVar.i()) {
                if (sb.length() % 3 == 0 && j.a(hVar.e(), hVar.f, a()) != a()) {
                    hVar.b(0);
                    break;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (b2 < 2 || b2 > 2)) {
                    a2 = a(hVar, sb, sb2, a2);
                }
                while (sb.length() % 3 == 1 && ((a2 <= 3 && b2 != 1) || a2 > 3)) {
                    a2 = a(hVar, sb, sb2, a2);
                }
            }
        }
        a(hVar, sb);
    }

    private int a(h hVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        hVar.f--;
        int a2 = a(hVar.d(), sb2);
        hVar.k();
        return a2;
    }

    void a(h hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int a2 = hVar.a() + ((sb.length() / 3) << 1);
        hVar.c(a2);
        int b2 = hVar.h().b() - a2;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                b(hVar, sb);
            }
            if (hVar.i()) {
                hVar.a((char) 254);
            }
        } else if (b2 == 1 && length == 1) {
            while (sb.length() >= 3) {
                b(hVar, sb);
            }
            if (hVar.i()) {
                hVar.a((char) 254);
            }
            hVar.f--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                b(hVar, sb);
            }
            if (b2 > 0 || hVar.i()) {
                hVar.a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.b(0);
    }

    int a(char c2, StringBuilder sb) {
        if (c2 == ' ') {
            sb.append((char) 3);
            return 1;
        } else if (c2 >= '0' && c2 <= '9') {
            sb.append((char) ((c2 - '0') + 4));
            return 1;
        } else if (c2 >= 'A' && c2 <= 'Z') {
            sb.append((char) ((c2 - 'A') + 14));
            return 1;
        } else if (c2 < ' ') {
            sb.append((char) 0);
            sb.append(c2);
            return 2;
        } else if (c2 >= '!' && c2 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c2 - '!'));
            return 2;
        } else if (c2 >= ':' && c2 <= '@') {
            sb.append((char) 1);
            sb.append((char) ((c2 - ':') + 15));
            return 2;
        } else if (c2 >= '[' && c2 <= '_') {
            sb.append((char) 1);
            sb.append((char) ((c2 - '[') + 22));
            return 2;
        } else if (c2 < '`' || c2 > 127) {
            sb.append("\u0001\u001e");
            return a((char) (c2 - 128), sb) + 2;
        } else {
            sb.append((char) 2);
            sb.append((char) (c2 - '`'));
            return 2;
        }
    }

    private static String a(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }
}
