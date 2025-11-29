package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.a */
/* loaded from: classes.dex */
public class C4234a extends AbstractC4239f {

    /* renamed from: a */
    public int f15868a = -1;

    /* renamed from: b */
    public String f15869b;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        byte peek = gifReader.peek();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < peek; i++) {
            sb.append((char) gifReader.peek());
        }
        String sb2 = sb.toString();
        this.f15869b = sb2;
        if (!"NETSCAPE2.0".equals(sb2)) {
            do {
            } while (!C4238e.m12294c(gifReader).m12295b());
            return;
        }
        if ((gifReader.peek() & 255) == 3 && (gifReader.peek() & 255) == 1) {
            this.f15868a = gifReader.m12270b();
        }
        do {
        } while (!C4238e.m12294c(gifReader).m12295b());
    }
}
