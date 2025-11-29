package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.a */
/* loaded from: classes.dex */
public class C4212a extends AbstractC4217f {

    /* renamed from: a */
    public int f15855a = -1;

    /* renamed from: b */
    public String f15856b;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        byte peek = gifReader.peek();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < peek; i++) {
            sb.append((char) gifReader.peek());
        }
        String sb2 = sb.toString();
        this.f15856b = sb2;
        if (!"NETSCAPE2.0".equals(sb2)) {
            do {
            } while (!C4216e.m18163c(gifReader).mo14998b());
            return;
        }
        if ((gifReader.peek() & 255) == 3 && (gifReader.peek() & 255) == 1) {
            this.f15855a = gifReader.mo15009b();
        }
        do {
        } while (!C4216e.m18163c(gifReader).mo14998b());
    }
}
