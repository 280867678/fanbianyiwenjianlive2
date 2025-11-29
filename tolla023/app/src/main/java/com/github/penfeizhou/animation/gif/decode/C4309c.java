package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.c */
/* loaded from: classes.dex */
public class C4309c implements AbstractC4308b {

    /* renamed from: a */
    private int[] f16043a;

    public C4309c(int i) {
        this.f16043a = new int[i];
    }

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        for (int i = 0; i < this.f16043a.length; i++) {
            byte peek = gifReader.peek();
            byte peek2 = gifReader.peek();
            int i2 = (peek2 & 255) << 8;
            int i3 = peek & 255;
            this.f16043a[i] = i3 | i2 | ((gifReader.peek() & 255) << 16) | (-16777216);
        }
    }

    /* renamed from: b */
    public int[] m13206b() {
        return this.f16043a;
    }
}
