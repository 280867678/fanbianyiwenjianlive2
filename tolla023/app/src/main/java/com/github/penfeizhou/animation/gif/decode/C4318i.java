package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.decode.C4316h;
import com.github.penfeizhou.animation.gif.p322io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.i */
/* loaded from: classes.dex */
public class C4318i extends AbstractC4312f {

    /* renamed from: a */
    private int f16055a;

    /* renamed from: b */
    private byte f16056b;

    /* renamed from: c */
    public int f16057c;

    /* renamed from: d */
    public int f16058d;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        this.f16055a = gifReader.peek() & 255;
        this.f16056b = gifReader.peek();
        this.f16057c = gifReader.m13180b();
        this.f16058d = gifReader.peek() & 255;
        if (gifReader.peek() == 0) {
            return;
        }
        throw new C4316h.C4317a();
    }

    /* renamed from: c */
    public int m13189c() {
        return (this.f16056b >> 2) & 7;
    }

    /* renamed from: d */
    public boolean m13188d() {
        return (this.f16056b & 1) == 1;
    }
}
