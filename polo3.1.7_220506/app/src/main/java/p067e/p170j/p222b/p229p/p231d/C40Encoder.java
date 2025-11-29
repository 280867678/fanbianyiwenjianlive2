package p067e.p170j.p222b.p229p.p231d;

/* renamed from: e.j.b.p.d.c */
/* loaded from: classes.dex */
public class C40Encoder implements AbstractC4678g {
    /* renamed from: b */
    public static void m5698b(EncoderContext hVar, StringBuilder sb) {
        hVar.m5678a(m5699a(sb, 0));
        sb.delete(0, 3);
    }

    /* renamed from: a */
    public int mo5634a() {
        return 1;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.AbstractC4678g
    /* renamed from: a */
    public void mo5632a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.m5668i()) {
                break;
            }
            char c = hVar.m5675c();
            hVar.f16762f++;
            int a = mo5633a(c, sb);
            int a2 = hVar.m5683a() + ((sb.length() / 3) << 1);
            hVar.m5674c(a2);
            int a3 = hVar.m5670g().m5646a() - a2;
            if (hVar.m5668i()) {
                if (sb.length() % 3 == 0 && C4679j.m5658a(hVar.m5673d(), hVar.f16762f, mo5634a()) != mo5634a()) {
                    hVar.m5676b(0);
                    break;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (a3 < 2 || a3 > 2)) {
                    a = m5700a(hVar, sb, sb2, a);
                }
                while (sb.length() % 3 == 1 && ((a <= 3 && a3 != 1) || a > 3)) {
                    a = m5700a(hVar, sb, sb2, a);
                }
            }
        }
        mo5631a(hVar, sb);
    }

    /* renamed from: a */
    public final int m5700a(EncoderContext hVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        hVar.f16762f--;
        int a = mo5633a(hVar.m5675c(), sb2);
        hVar.m5666k();
        return a;
    }

    /* renamed from: a */
    public void mo5631a(EncoderContext hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int a = hVar.m5683a() + ((sb.length() / 3) << 1);
        hVar.m5674c(a);
        int a2 = hVar.m5670g().m5646a() - a;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m5698b(hVar, sb);
            }
            if (hVar.m5668i()) {
                hVar.m5682a((char) 254);
            }
        } else if (a2 == 1 && length == 1) {
            while (sb.length() >= 3) {
                m5698b(hVar, sb);
            }
            if (hVar.m5668i()) {
                hVar.m5682a((char) 254);
            }
            hVar.f16762f--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                m5698b(hVar, sb);
            }
            if (a2 > 0 || hVar.m5668i()) {
                hVar.m5682a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.m5676b(0);
    }

    /* renamed from: a */
    public int mo5633a(char c, StringBuilder sb) {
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
            return mo5633a((char) (c - 128), sb) + 2;
        } else {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        }
    }

    /* renamed from: a */
    public static String m5699a(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }
}
