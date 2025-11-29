package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.c */
/* loaded from: classes.dex */
public class C4214c implements AbstractC4213b {

    /* renamed from: a */
    private int[] f15857a;

    public C4214c(int i) {
        this.f15857a = new int[i];
    }

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        for (int i = 0; i < this.f15857a.length; i++) {
            byte peek = gifReader.peek();
            byte peek2 = gifReader.peek();
            int i2 = (peek2 & 255) << 8;
            int i3 = peek & 255;
            this.f15857a[i] = i3 | i2 | ((gifReader.peek() & 255) << 16) | (-16777216);
        }
    }

    /* renamed from: b */
    public int[] mo14997b() {
        return this.f15857a;
    }
}
