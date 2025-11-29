package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.a */
/* loaded from: classes.dex */
public class C4307a extends AbstractC4312f {

    /* renamed from: a */
    public int f16041a = -1;

    /* renamed from: b */
    public String f16042b;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        byte peek = gifReader.peek();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < peek; i++) {
            sb.append((char) gifReader.peek());
        }
        String sb2 = sb.toString();
        this.f16042b = sb2;
        if (!"NETSCAPE2.0".equals(sb2)) {
            do {
            } while (!C4311e.m13204c(gifReader).m13205b());
            return;
        }
        if ((gifReader.peek() & 255) == 3 && (gifReader.peek() & 255) == 1) {
            this.f16041a = gifReader.m13180b();
        }
        do {
        } while (!C4311e.m13204c(gifReader).m13205b());
    }
}
