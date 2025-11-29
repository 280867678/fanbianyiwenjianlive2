package com.google.zxing.datamatrix.encoder;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.f */
/* loaded from: classes.dex */
public final class EdifactEncoder implements AbstractC4283g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public int mo12699a() {
        return 4;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public void mo12697a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m12742h()) {
                break;
            }
            m12759a(hVar.m12750b(), sb);
            hVar.f24184a++;
            if (sb.length() >= 4) {
                hVar.m12751a(m12757a(sb, 0));
                sb.delete(0, 4);
                if (C4284j.m12730a(hVar.m12756a(), hVar.f24184a, mo12699a()) != mo12699a()) {
                    hVar.m12749b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        m12758a(hVar, sb);
    }

    /* renamed from: a */
    private static void m12758a(EncoderContext hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length != 0) {
                boolean z = true;
                if (length == 1) {
                    hVar.m12739k();
                    int g = hVar.m12740j().m12703g() - hVar.m12745e();
                    int i = hVar.m12741i();
                    if (i > g) {
                        hVar.m12747c(hVar.m12745e() + 1);
                        g = hVar.m12740j().m12703g() - hVar.m12745e();
                    }
                    if (i <= g && g <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i2 = length - 1;
                    String a = m12757a(charSequence, 0);
                    if (!(!hVar.m12742h()) || i2 > 2) {
                        z = false;
                    }
                    if (i2 <= 2) {
                        hVar.m12747c(hVar.m12745e() + i2);
                        if (hVar.m12740j().m12703g() - hVar.m12745e() >= 3) {
                            hVar.m12747c(hVar.m12745e() + a.length());
                            z = false;
                        }
                    }
                    if (z) {
                        hVar.m12738l();
                        hVar.f24184a -= i2;
                    } else {
                        hVar.m12751a(a);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            hVar.m12749b(0);
        }
    }

    /* renamed from: a */
    private static void m12759a(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c < '@' || c > '^') {
            C4284j.m12724c(c);
        } else {
            sb.append((char) (c - '@'));
        }
    }

    /* renamed from: a */
    private static String m12757a(CharSequence charSequence, int i) {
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
