package e.j.b.p.d;

import com.bumptech.glide.gifdecoder.GifHeaderParser;

/* compiled from: Base256Encoder.java */
/* loaded from: classes.dex */
public final class b implements g {
    public int a() {
        return 5;
    }

    @Override // e.j.b.p.d.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.i()) {
                break;
            }
            sb.append(hVar.c());
            hVar.f11134f++;
            if (j.a(hVar.d(), hVar.f11134f, a()) != a()) {
                hVar.b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int a2 = hVar.a() + length + 1;
        hVar.c(a2);
        boolean z = hVar.g().a() - a2 > 0;
        if (hVar.i() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / 250) + GifHeaderParser.LABEL_GRAPHIC_CONTROL_EXTENSION));
                sb.insert(1, (char) (length % 250));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length2 = sb.length();
        for (int i2 = 0; i2 < length2; i2++) {
            hVar.a(a(sb.charAt(i2), hVar.a() + 1));
        }
    }

    public static char a(char c2, int i2) {
        int i3 = c2 + ((i2 * 149) % 255) + 1;
        return i3 <= 255 ? (char) i3 : (char) (i3 - 256);
    }
}
