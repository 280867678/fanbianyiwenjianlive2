package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.decode.C4221h;
import com.github.penfeizhou.animation.gif.p318io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.i */
/* loaded from: classes.dex */
public class C4223i extends AbstractC4217f {

    /* renamed from: a */
    private int f15869a;

    /* renamed from: b */
    private byte f15870b;

    /* renamed from: c */
    public int f15871c;

    /* renamed from: d */
    public int f15872d;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        this.f15869a = gifReader.peek() & 255;
        this.f15870b = gifReader.peek();
        this.f15871c = gifReader.mo15009b();
        this.f15872d = gifReader.peek() & 255;
        if (gifReader.peek() == 0) {
            return;
        }
        throw new C4221h.C4222a();
    }

    /* renamed from: c */
    public int mo15002c() {
        return (this.f15870b >> 2) & 7;
    }

    /* renamed from: d */
    public boolean mo15003d() {
        return (this.f15870b & 1) == 1;
    }
}
