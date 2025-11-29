package p067e.p170j.p222b.p229p.p231d;

/* renamed from: e.j.b.p.d.f */
/* loaded from: classes.dex */
public final class EdifactEncoder implements AbstractC4678g {
    /* renamed from: a */
    public int m5687a() {
        return 4;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.AbstractC4678g
    /* renamed from: a */
    public void mo5632a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m5668i()) {
                break;
            }
            m5686a(hVar.m5675c(), sb);
            hVar.f16762f++;
            if (sb.length() >= 4) {
                hVar.m5678a(m5684a(sb, 0));
                sb.delete(0, 4);
                if (C4679j.m5658a(hVar.m5673d(), hVar.f16762f, m5687a()) != m5687a()) {
                    hVar.m5676b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        m5685a(hVar, sb);
    }

    /* renamed from: a */
    public static void m5685a(EncoderContext hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length != 0) {
                boolean z = true;
                if (length == 1) {
                    hVar.m5665l();
                    int a = hVar.m5670g().m5646a() - hVar.m5683a();
                    int f = hVar.m5671f();
                    if (f > a) {
                        hVar.m5674c(hVar.m5683a() + 1);
                        a = hVar.m5670g().m5646a() - hVar.m5683a();
                    }
                    if (f <= a && a <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i = length - 1;
                    String a2 = m5684a(charSequence, 0);
                    if (!(!hVar.m5668i()) || i > 2) {
                        z = false;
                    }
                    if (i <= 2) {
                        hVar.m5674c(hVar.m5683a() + i);
                        if (hVar.m5670g().m5646a() - hVar.m5683a() >= 3) {
                            hVar.m5674c(hVar.m5683a() + a2.length());
                            z = false;
                        }
                    }
                    if (z) {
                        hVar.m5666k();
                        hVar.f16762f -= i;
                    } else {
                        hVar.m5678a(a2);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            hVar.m5676b(0);
        }
    }

    /* renamed from: a */
    public static void m5686a(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c < '@' || c > '^') {
            C4679j.m5661a(c);
            throw null;
        } else {
            sb.append((char) (c - '@'));
        }
    }

    /* renamed from: a */
    public static String m5684a(CharSequence charSequence, int i) {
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
