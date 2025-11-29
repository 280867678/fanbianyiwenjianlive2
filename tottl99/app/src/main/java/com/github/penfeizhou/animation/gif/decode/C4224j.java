package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;
import com.umeng.analytics.pro.C6510cb;

/* renamed from: com.github.penfeizhou.animation.gif.decode.j */
/* loaded from: classes.dex */
public class C4224j implements AbstractC4213b {

    /* renamed from: a */
    public int f15873a;

    /* renamed from: b */
    public int f15874b;

    /* renamed from: c */
    public int f15875c;

    /* renamed from: d */
    public int f15876d;

    /* renamed from: e */
    private byte f15877e;

    /* renamed from: f */
    public C4214c f15878f;

    /* renamed from: g */
    public int f15879g;

    /* renamed from: h */
    public int f15880h;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        this.f15873a = gifReader.mo15009b();
        this.f15874b = gifReader.mo15009b();
        this.f15875c = gifReader.mo15009b();
        this.f15876d = gifReader.mo15009b();
        this.f15877e = gifReader.peek();
        if (mo15005c()) {
            C4214c c4214c = new C4214c(mo15006d());
            this.f15878f = c4214c;
            c4214c.mo14996a(gifReader);
        }
        this.f15879g = gifReader.peek() & 255;
        this.f15880h = gifReader.position();
        while (true) {
            byte peek = gifReader.peek();
            if (peek != 0) {
                gifReader.skip(peek & 255);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public boolean mo15004b() {
        return (this.f15877e & 64) == 64;
    }

    /* renamed from: c */
    public boolean mo15005c() {
        return (this.f15877e & 128) == 128;
    }

    /* renamed from: d */
    public int mo15006d() {
        return 2 << (this.f15877e & C6510cb.f24269m);
    }
}
