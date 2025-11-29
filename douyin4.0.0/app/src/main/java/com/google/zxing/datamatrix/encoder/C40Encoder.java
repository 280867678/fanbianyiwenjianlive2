package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.c */
/* loaded from: classes2.dex */
public class C40Encoder implements AbstractC4646g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public int mo15284a() {
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public void mo15282a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m15327h()) {
                break;
            }
            char b = hVar.m15335b();
            hVar.f26210a++;
            int a = mo15283a(b, sb);
            int e = hVar.m15330e() + ((sb.length() / 3) << 1);
            hVar.m15332c(e);
            int g = hVar.m15325j().m15288g() - e;
            if (hVar.m15327h()) {
                if (sb.length() % 3 == 0 && C4647j.m15315a(hVar.m15341a(), hVar.f26210a, mo15284a()) != mo15284a()) {
                    hVar.m15334b(0);
                    break;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (g < 2 || g > 2)) {
                    a = m15359a(hVar, sb, sb2, a);
                }
                while (sb.length() % 3 == 1 && ((a <= 3 && g != 1) || a > 3)) {
                    a = m15359a(hVar, sb, sb2, a);
                }
            }
        }
        mo15281b(hVar, sb);
    }

    /* renamed from: a */
    private int m15359a(EncoderContext hVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        hVar.f26210a--;
        int a = mo15283a(hVar.m15335b(), sb2);
        hVar.m15323l();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m15360a(EncoderContext hVar, StringBuilder sb) {
        hVar.m15336a(m15358a(sb, 0));
        sb.delete(0, 3);
    }

    /* renamed from: b */
    void mo15281b(EncoderContext hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int e = hVar.m15330e() + ((sb.length() / 3) << 1);
        hVar.m15332c(e);
        int g = hVar.m15325j().m15288g() - e;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m15360a(hVar, sb);
            }
            if (hVar.m15327h()) {
                hVar.m15340a((char) 254);
            }
        } else if (g == 1 && length == 1) {
            while (sb.length() >= 3) {
                m15360a(hVar, sb);
            }
            if (hVar.m15327h()) {
                hVar.m15340a((char) 254);
            }
            hVar.f26210a--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                m15360a(hVar, sb);
            }
            if (g > 0 || hVar.m15327h()) {
                hVar.m15340a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.m15334b(0);
    }

    /* renamed from: a */
    int mo15283a(char c, StringBuilder sb) {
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
        } else if (c >= '!' && c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        } else if (c >= ':' && c <= '@') {
            sb.append((char) 1);
            sb.append((char) ((c - ':') + 15));
            return 2;
        } else if (c >= '[' && c <= '_') {
            sb.append((char) 1);
            sb.append((char) ((c - '[') + 22));
            return 2;
        } else if (c < '`' || c > 127) {
            sb.append("\u0001\u001e");
            return mo15283a((char) (c - 128), sb) + 2;
        } else {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        }
    }

    /* renamed from: a */
    private static String m15358a(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }
}
