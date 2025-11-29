package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.e */
/* loaded from: classes.dex */
public class C4238e implements AbstractC4235b {

    /* renamed from: a */
    public static final C4238e f15872a = new C4238e(0);

    /* renamed from: b */
    private final int f15873b;

    /* renamed from: c */
    private int f15874c;

    public C4238e(int i) {
        this.f15873b = i;
    }

    /* renamed from: c */
    public static C4238e m12294c(GifReader gifReader) {
        int peek = gifReader.peek() & 255;
        if (peek == 0) {
            return f15872a;
        }
        C4238e c4238e = new C4238e(peek);
        c4238e.f15874c = gifReader.position();
        c4238e.mo12272a(gifReader);
        return c4238e;
    }

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        gifReader.skip(this.f15873b);
    }

    /* renamed from: b */
    public boolean m12295b() {
        return this == f15872a;
    }
}
