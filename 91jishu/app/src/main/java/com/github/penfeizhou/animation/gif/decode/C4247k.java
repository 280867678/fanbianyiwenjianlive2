package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.k */
/* loaded from: classes.dex */
public class C4247k implements AbstractC4235b {

    /* renamed from: a */
    public int f15894a;

    /* renamed from: b */
    public int f15895b;

    /* renamed from: c */
    byte f15896c;

    /* renamed from: d */
    public byte f15897d;

    /* renamed from: e */
    byte f15898e;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        this.f15894a = gifReader.m12270b();
        this.f15895b = gifReader.m12270b();
        this.f15896c = gifReader.peek();
        this.f15897d = gifReader.peek();
        this.f15898e = gifReader.peek();
    }

    /* renamed from: b */
    public boolean m12274b() {
        return (this.f15896c & 128) == 128;
    }

    /* renamed from: c */
    public int m12273c() {
        return 2 << (this.f15896c & 7);
    }
}
