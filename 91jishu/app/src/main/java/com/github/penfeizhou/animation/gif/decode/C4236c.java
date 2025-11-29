package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.c */
/* loaded from: classes.dex */
public class C4236c implements AbstractC4235b {

    /* renamed from: a */
    private int[] f15870a;

    public C4236c(int i) {
        this.f15870a = new int[i];
    }

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        for (int i = 0; i < this.f15870a.length; i++) {
            byte peek = gifReader.peek();
            byte peek2 = gifReader.peek();
            int i2 = (peek2 & 255) << 8;
            int i3 = peek & 255;
            this.f15870a[i] = i3 | i2 | ((gifReader.peek() & 255) << 16) | (-16777216);
        }
    }

    /* renamed from: b */
    public int[] m12296b() {
        return this.f15870a;
    }
}
