package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.decode.C4243h;
import com.github.penfeizhou.animation.gif.p317io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.i */
/* loaded from: classes.dex */
public class C4245i extends AbstractC4239f {

    /* renamed from: a */
    private int f15882a;

    /* renamed from: b */
    private byte f15883b;

    /* renamed from: c */
    public int f15884c;

    /* renamed from: d */
    public int f15885d;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        this.f15882a = gifReader.peek() & 255;
        this.f15883b = gifReader.peek();
        this.f15884c = gifReader.m12270b();
        this.f15885d = gifReader.peek() & 255;
        if (gifReader.peek() == 0) {
            return;
        }
        throw new C4243h.C4244a();
    }

    /* renamed from: c */
    public int m12279c() {
        return (this.f15883b >> 2) & 7;
    }

    /* renamed from: d */
    public boolean m12278d() {
        return (this.f15883b & 1) == 1;
    }
}
