package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.c */
/* loaded from: classes4.dex */
public class C7089c implements AbstractC7093g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public int mo46573a() {
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public void mo46571a(C7094h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m46616h()) {
                break;
            }
            char b = hVar.m46624b();
            hVar.f23324a++;
            int a = mo46572a(b, sb);
            int e = hVar.m46619e() + ((sb.length() / 3) << 1);
            hVar.m46621c(e);
            int g = hVar.m46614j().m46577g() - e;
            if (hVar.m46616h()) {
                if (sb.length() % 3 == 0 && C7096j.m46604a(hVar.m46630a(), hVar.f23324a, mo46573a()) != mo46573a()) {
                    hVar.m46623b(0);
                    break;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && g != 2) {
                    a = m46648a(hVar, sb, sb2, a);
                }
                while (sb.length() % 3 == 1 && (a > 3 || g != 1)) {
                    a = m46648a(hVar, sb, sb2, a);
                }
            }
        }
        mo46570b(hVar, sb);
    }

    /* renamed from: a */
    private int m46648a(C7094h hVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        hVar.f23324a--;
        int a = mo46572a(hVar.m46624b(), sb2);
        hVar.m46612l();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m46649a(C7094h hVar, StringBuilder sb) {
        hVar.m46625a(m46647a(sb, 0));
        sb.delete(0, 3);
    }

    /* renamed from: b */
    void mo46570b(C7094h hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int e = hVar.m46619e() + ((sb.length() / 3) << 1);
        hVar.m46621c(e);
        int g = hVar.m46614j().m46577g() - e;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m46649a(hVar, sb);
            }
            if (hVar.m46616h()) {
                hVar.m46629a((char) 254);
            }
        } else if (g == 1 && length == 1) {
            while (sb.length() >= 3) {
                m46649a(hVar, sb);
            }
            if (hVar.m46616h()) {
                hVar.m46629a((char) 254);
            }
            hVar.f23324a--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                m46649a(hVar, sb);
            }
            if (g > 0 || hVar.m46616h()) {
                hVar.m46629a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.m46623b(0);
    }

    /* renamed from: a */
    int mo46572a(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        } else if (c >= '0' && c <= '9') {
            sb.append((char) ((c - '0') + 4));
            return 1;
        } else if (c >= 'A' && c <= 'Z') {
            sb.append((char) ((c - 'A') + 14));
            return 1;
        } else if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        } else if (c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        } else if (c <= '@') {
            sb.append((char) 1);
            sb.append((char) ((c - ':') + 15));
            return 2;
        } else if (c <= '_') {
            sb.append((char) 1);
            sb.append((char) ((c - '[') + 22));
            return 2;
        } else if (c <= 127) {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        } else {
            sb.append("\u0001\u001e");
            return mo46572a((char) (c - 128), sb) + 2;
        }
    }

    /* renamed from: a */
    private static String m46647a(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }
}
