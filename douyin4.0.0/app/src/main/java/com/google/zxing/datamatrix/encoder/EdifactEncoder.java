package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.f */
/* loaded from: classes2.dex */
public final class EdifactEncoder implements AbstractC4646g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public int mo15284a() {
        return 4;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public void mo15282a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m15327h()) {
                break;
            }
            m15344a(hVar.m15335b(), sb);
            hVar.f26210a++;
            if (sb.length() >= 4) {
                hVar.m15336a(m15342a(sb, 0));
                sb.delete(0, 4);
                if (C4647j.m15315a(hVar.m15341a(), hVar.f26210a, mo15284a()) != mo15284a()) {
                    hVar.m15334b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        m15343a(hVar, sb);
    }

    /* renamed from: a */
    private static void m15343a(EncoderContext hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length != 0) {
                boolean z = true;
                if (length == 1) {
                    hVar.m15324k();
                    int g = hVar.m15325j().m15288g() - hVar.m15330e();
                    int i = hVar.m15326i();
                    if (i > g) {
                        hVar.m15332c(hVar.m15330e() + 1);
                        g = hVar.m15325j().m15288g() - hVar.m15330e();
                    }
                    if (i <= g && g <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i2 = length - 1;
                    String a = m15342a(charSequence, 0);
                    if (!(!hVar.m15327h()) || i2 > 2) {
                        z = false;
                    }
                    if (i2 <= 2) {
                        hVar.m15332c(hVar.m15330e() + i2);
                        if (hVar.m15325j().m15288g() - hVar.m15330e() >= 3) {
                            hVar.m15332c(hVar.m15330e() + a.length());
                            z = false;
                        }
                    }
                    if (z) {
                        hVar.m15323l();
                        hVar.f26210a -= i2;
                    } else {
                        hVar.m15336a(a);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            hVar.m15334b(0);
        }
    }

    /* renamed from: a */
    private static void m15344a(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c < '@' || c > '^') {
            C4647j.m15309c(c);
        } else {
            sb.append((char) (c - '@'));
        }
    }

    /* renamed from: a */
    private static String m15342a(CharSequence charSequence, int i) {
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
