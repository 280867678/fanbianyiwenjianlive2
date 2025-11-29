package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.c */
/* loaded from: classes.dex */
public class C40Encoder implements AbstractC4283g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public int mo12699a() {
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public void mo12697a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m12742h()) {
                break;
            }
            char b = hVar.m12750b();
            hVar.f24184a++;
            int a = mo12698a(b, sb);
            int e = hVar.m12745e() + ((sb.length() / 3) << 1);
            hVar.m12747c(e);
            int g = hVar.m12740j().m12703g() - e;
            if (hVar.m12742h()) {
                if (sb.length() % 3 == 0 && C4284j.m12730a(hVar.m12756a(), hVar.f24184a, mo12699a()) != mo12699a()) {
                    hVar.m12749b(0);
                    break;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (g < 2 || g > 2)) {
                    a = m12774a(hVar, sb, sb2, a);
                }
                while (sb.length() % 3 == 1 && ((a <= 3 && g != 1) || a > 3)) {
                    a = m12774a(hVar, sb, sb2, a);
                }
            }
        }
        mo12696b(hVar, sb);
    }

    /* renamed from: a */
    private int m12774a(EncoderContext hVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        hVar.f24184a--;
        int a = mo12698a(hVar.m12750b(), sb2);
        hVar.m12738l();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12775a(EncoderContext hVar, StringBuilder sb) {
        hVar.m12751a(m12773a(sb, 0));
        sb.delete(0, 3);
    }

    /* renamed from: b */
    void mo12696b(EncoderContext hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int e = hVar.m12745e() + ((sb.length() / 3) << 1);
        hVar.m12747c(e);
        int g = hVar.m12740j().m12703g() - e;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m12775a(hVar, sb);
            }
            if (hVar.m12742h()) {
                hVar.m12755a((char) 254);
            }
        } else if (g == 1 && length == 1) {
            while (sb.length() >= 3) {
                m12775a(hVar, sb);
            }
            if (hVar.m12742h()) {
                hVar.m12755a((char) 254);
            }
            hVar.f24184a--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                m12775a(hVar, sb);
            }
            if (g > 0 || hVar.m12742h()) {
                hVar.m12755a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.m12749b(0);
    }

    /* renamed from: a */
    int mo12698a(char c, StringBuilder sb) {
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
            return mo12698a((char) (c - 128), sb) + 2;
        } else {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        }
    }

    /* renamed from: a */
    private static String m12773a(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }
}
