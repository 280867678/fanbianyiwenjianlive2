package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.e */
/* loaded from: classes.dex */
public class C4216e implements AbstractC4213b {

    /* renamed from: a */
    public static final C4216e f15859a = new C4216e(0);

    /* renamed from: b */
    private final int f15860b;

    /* renamed from: c */
    private int f15861c;

    public C4216e(int i) {
        this.f15860b = i;
    }

    /* renamed from: c */
    public static C4216e m18163c(GifReader gifReader) {
        int peek = gifReader.peek() & 255;
        if (peek == 0) {
            return f15859a;
        }
        C4216e c4216e = new C4216e(peek);
        c4216e.f15861c = gifReader.position();
        c4216e.mo14996a(gifReader);
        return c4216e;
    }

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        gifReader.skip(this.f15860b);
    }

    /* renamed from: b */
    public boolean mo14998b() {
        return this == f15859a;
    }
}
