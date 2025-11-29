package p067e.p170j.p222b.p229p.p231d;

import com.bumptech.glide.gifdecoder.GifHeaderParser;

/* renamed from: e.j.b.p.d.b */
/* loaded from: classes.dex */
public final class Base256Encoder implements AbstractC4678g {
    /* renamed from: a */
    public int m5702a() {
        return 5;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.AbstractC4678g
    /* renamed from: a */
    public void mo5632a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.m5668i()) {
                break;
            }
            sb.append(hVar.m5675c());
            hVar.f16762f++;
            if (C4679j.m5658a(hVar.m5673d(), hVar.f16762f, m5702a()) != m5702a()) {
                hVar.m5676b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int a = hVar.m5683a() + length + 1;
        hVar.m5674c(a);
        boolean z = hVar.m5670g().m5646a() - a > 0;
        if (hVar.m5668i() || z) {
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
        for (int i = 0; i < length2; i++) {
            hVar.m5682a(m5701a(sb.charAt(i), hVar.m5683a() + 1));
        }
    }

    /* renamed from: a */
    public static char m5701a(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 - 256);
    }
}
