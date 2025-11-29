package e.j.b.p.d;

/* compiled from: EdifactEncoder.java */
/* loaded from: classes.dex */
public final class f implements g {
    public int a() {
        return 4;
    }

    @Override // e.j.b.p.d.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            a(hVar.c(), sb);
            hVar.f11134f++;
            if (sb.length() >= 4) {
                hVar.a(a(sb, 0));
                sb.delete(0, 4);
                if (j.a(hVar.d(), hVar.f11134f, a()) != a()) {
                    hVar.b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        a(hVar, sb);
    }

    public static void a(h hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length != 0) {
                boolean z = true;
                if (length == 1) {
                    hVar.l();
                    int a2 = hVar.g().a() - hVar.a();
                    int f2 = hVar.f();
                    if (f2 > a2) {
                        hVar.c(hVar.a() + 1);
                        a2 = hVar.g().a() - hVar.a();
                    }
                    if (f2 <= a2 && a2 <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i2 = length - 1;
                    String a3 = a(charSequence, 0);
                    if (!(!hVar.i()) || i2 > 2) {
                        z = false;
                    }
                    if (i2 <= 2) {
                        hVar.c(hVar.a() + i2);
                        if (hVar.g().a() - hVar.a() >= 3) {
                            hVar.c(hVar.a() + a3.length());
                            z = false;
                        }
                    }
                    if (z) {
                        hVar.k();
                        hVar.f11134f -= i2;
                    } else {
                        hVar.a(a3);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            hVar.b(0);
        }
    }

    public static void a(char c2, StringBuilder sb) {
        if (c2 >= ' ' && c2 <= '?') {
            sb.append(c2);
        } else if (c2 < '@' || c2 > '^') {
            j.a(c2);
            throw null;
        } else {
            sb.append((char) (c2 - '@'));
        }
    }

    public static String a(CharSequence charSequence, int i2) {
        int length = charSequence.length() - i2;
        if (length != 0) {
            char charAt = charSequence.charAt(i2);
            char c2 = 0;
            char charAt2 = length >= 2 ? charSequence.charAt(i2 + 1) : (char) 0;
            char charAt3 = length >= 3 ? charSequence.charAt(i2 + 2) : (char) 0;
            if (length >= 4) {
                c2 = charSequence.charAt(i2 + 3);
            }
            int i3 = (charAt << 18) + (charAt2 << '\f') + (charAt3 << 6) + c2;
            char c3 = (char) ((i3 >> 8) & 255);
            char c4 = (char) (i3 & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append((char) ((i3 >> 16) & 255));
            if (length >= 2) {
                sb.append(c3);
            }
            if (length >= 3) {
                sb.append(c4);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
