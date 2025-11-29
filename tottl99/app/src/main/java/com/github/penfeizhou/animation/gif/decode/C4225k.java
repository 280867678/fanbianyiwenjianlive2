package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.k */
/* loaded from: classes.dex */
public class C4225k implements AbstractC4213b {

    /* renamed from: a */
    public int f15881a;

    /* renamed from: b */
    public int f15882b;

    /* renamed from: c */
    byte f15883c;

    /* renamed from: d */
    public byte f15884d;

    /* renamed from: e */
    byte f15885e;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        this.f15881a = gifReader.mo15009b();
        this.f15882b = gifReader.mo15009b();
        this.f15883c = gifReader.peek();
        this.f15884d = gifReader.peek();
        this.f15885e = gifReader.peek();
    }

    /* renamed from: b */
    public boolean mo15007b() {
        return (this.f15883c & 128) == 128;
    }

    /* renamed from: c */
    public int mo15008c() {
        return 2 << (this.f15883c & 7);
    }
}
