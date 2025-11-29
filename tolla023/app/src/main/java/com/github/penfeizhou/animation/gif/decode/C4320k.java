package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.k */
/* loaded from: classes.dex */
public class C4320k implements AbstractC4308b {

    /* renamed from: a */
    public int f16067a;

    /* renamed from: b */
    public int f16068b;

    /* renamed from: c */
    byte f16069c;

    /* renamed from: d */
    public byte f16070d;

    /* renamed from: e */
    byte f16071e;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        this.f16067a = gifReader.m13180b();
        this.f16068b = gifReader.m13180b();
        this.f16069c = gifReader.peek();
        this.f16070d = gifReader.peek();
        this.f16071e = gifReader.peek();
    }

    /* renamed from: b */
    public boolean m13184b() {
        return (this.f16069c & 128) == 128;
    }

    /* renamed from: c */
    public int m13183c() {
        return 2 << (this.f16069c & 7);
    }
}
