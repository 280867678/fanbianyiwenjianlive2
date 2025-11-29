package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.f */
/* loaded from: classes4.dex */
public final class C7092f implements AbstractC7093g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public int mo46573a() {
        return 4;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public void mo46571a(C7094h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m46616h()) {
                break;
            }
            m46633a(hVar.m46624b(), sb);
            hVar.f23324a++;
            if (sb.length() >= 4) {
                hVar.m46625a(m46631a(sb, 0));
                sb.delete(0, 4);
                if (C7096j.m46604a(hVar.m46630a(), hVar.f23324a, mo46573a()) != mo46573a()) {
                    hVar.m46623b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        m46632a(hVar, sb);
    }

    /* renamed from: a */
    private static void m46632a(C7094h hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length != 0) {
                boolean z = true;
                if (length == 1) {
                    hVar.m46613k();
                    int g = hVar.m46614j().m46577g() - hVar.m46619e();
                    int i = hVar.m46615i();
                    if (i > g) {
                        hVar.m46621c(hVar.m46619e() + 1);
                        g = hVar.m46614j().m46577g() - hVar.m46619e();
                    }
                    if (i <= g && g <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i2 = length - 1;
                    String a = m46631a(charSequence, 0);
                    if (!(!hVar.m46616h()) || i2 > 2) {
                        z = false;
                    }
                    if (i2 <= 2) {
                        hVar.m46621c(hVar.m46619e() + i2);
                        if (hVar.m46614j().m46577g() - hVar.m46619e() >= 3) {
                            hVar.m46621c(hVar.m46619e() + a.length());
                            z = false;
                        }
                    }
                    if (z) {
                        hVar.m46612l();
                        hVar.f23324a -= i2;
                    } else {
                        hVar.m46625a(a);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            hVar.m46623b(0);
        }
    }

    /* renamed from: a */
    private static void m46633a(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c < '@' || c > '^') {
            C7096j.m46598c(c);
        } else {
            sb.append((char) (c - '@'));
        }
    }

    /* renamed from: a */
    private static String m46631a(CharSequence charSequence, int i) {
        int length = charSequence.length() - i;
        if (length != 0) {
            char charAt = charSequence.charAt(i);
            char c = 0;
            char charAt2 = length >= 2 ? charSequence.charAt(i + 1) : (char) 0;
            char charAt3 = length >= 3 ? charSequence.charAt(i + 2) : (char) 0;
            if (length >= 4) {
                c = charSequence.charAt(i + 3);
            }
            int i2 = (charAt << 18) + (charAt2 << '\f') + (charAt3 << 6) + c;
            char c2 = (char) ((i2 >> 8) & 255);
            char c3 = (char) (i2 & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append((char) ((i2 >> 16) & 255));
            if (length >= 2) {
                sb.append(c2);
            }
            if (length >= 3) {
                sb.append(c3);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
