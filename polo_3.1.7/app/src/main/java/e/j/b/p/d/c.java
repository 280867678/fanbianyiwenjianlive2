package e.j.b.p.d;

/* compiled from: C40Encoder.java */
/* loaded from: classes.dex */
public class c implements g {
    public static void b(h hVar, StringBuilder sb) {
        hVar.a(a(sb, 0));
        sb.delete(0, 3);
    }

    public int a() {
        return 1;
    }

    @Override // e.j.b.p.d.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char c2 = hVar.c();
            hVar.f11134f++;
            int a2 = a(c2, sb);
            int a3 = hVar.a() + ((sb.length() / 3) << 1);
            hVar.c(a3);
            int a4 = hVar.g().a() - a3;
            if (hVar.i()) {
                if (sb.length() % 3 == 0 && j.a(hVar.d(), hVar.f11134f, a()) != a()) {
                    hVar.b(0);
                    break;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (a4 < 2 || a4 > 2)) {
                    a2 = a(hVar, sb, sb2, a2);
                }
                while (sb.length() % 3 == 1 && ((a2 <= 3 && a4 != 1) || a2 > 3)) {
                    a2 = a(hVar, sb, sb2, a2);
                }
            }
        }
        a(hVar, sb);
    }

    public final int a(h hVar, StringBuilder sb, StringBuilder sb2, int i2) {
        int length = sb.length();
        sb.delete(length - i2, length);
        hVar.f11134f--;
        int a2 = a(hVar.c(), sb2);
        hVar.k();
        return a2;
    }

    public void a(h hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int a2 = hVar.a() + ((sb.length() / 3) << 1);
        hVar.c(a2);
        int a3 = hVar.g().a() - a2;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                b(hVar, sb);
            }
            if (hVar.i()) {
                hVar.a((char) 254);
            }
        } else if (a3 == 1 && length == 1) {
            while (sb.length() >= 3) {
                b(hVar, sb);
            }
            if (hVar.i()) {
                hVar.a((char) 254);
            }
            hVar.f11134f--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                b(hVar, sb);
            }
            if (a3 > 0 || hVar.i()) {
                hVar.a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.b(0);
    }

    public int a(char c2, StringBuilder sb) {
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

    public static String a(CharSequence charSequence, int i2) {
        int charAt = (charSequence.charAt(i2) * 1600) + (charSequence.charAt(i2 + 1) * '(') + charSequence.charAt(i2 + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }
}
