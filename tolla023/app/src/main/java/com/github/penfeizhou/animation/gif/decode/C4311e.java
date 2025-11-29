package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.e */
/* loaded from: classes.dex */
public class C4311e implements AbstractC4308b {

    /* renamed from: a */
    public static final C4311e f16045a = new C4311e(0);

    /* renamed from: b */
    private final int f16046b;

    /* renamed from: c */
    private int f16047c;

    public C4311e(int i) {
        this.f16046b = i;
    }

    /* renamed from: c */
    public static C4311e m13204c(GifReader gifReader) {
        int peek = gifReader.peek() & 255;
        if (peek == 0) {
            return f16045a;
        }
        C4311e c4311e = new C4311e(peek);
        c4311e.f16047c = gifReader.position();
        c4311e.mo13182a(gifReader);
        return c4311e;
    }

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        gifReader.skip(this.f16046b);
    }

    /* renamed from: b */
    public boolean m13205b() {
        return this == f16045a;
    }
}
