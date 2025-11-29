package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;
import com.umeng.analytics.pro.C6879cb;

/* renamed from: com.github.penfeizhou.animation.gif.decode.j */
/* loaded from: classes.dex */
public class C4319j implements AbstractC4308b {

    /* renamed from: a */
    public int f16059a;

    /* renamed from: b */
    public int f16060b;

    /* renamed from: c */
    public int f16061c;

    /* renamed from: d */
    public int f16062d;

    /* renamed from: e */
    private byte f16063e;

    /* renamed from: f */
    public C4309c f16064f;

    /* renamed from: g */
    public int f16065g;

    /* renamed from: h */
    public int f16066h;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        this.f16059a = gifReader.m13180b();
        this.f16060b = gifReader.m13180b();
        this.f16061c = gifReader.m13180b();
        this.f16062d = gifReader.m13180b();
        this.f16063e = gifReader.peek();
        if (m13186c()) {
            C4309c c4309c = new C4309c(m13185d());
            this.f16064f = c4309c;
            c4309c.mo13182a(gifReader);
        }
        this.f16065g = gifReader.peek() & 255;
        this.f16066h = gifReader.position();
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
    public boolean m13187b() {
        return (this.f16063e & 64) == 64;
    }

    /* renamed from: c */
    public boolean m13186c() {
        return (this.f16063e & 128) == 128;
    }

    /* renamed from: d */
    public int m13185d() {
        return 2 << (this.f16063e & C6879cb.f27188m);
    }
}
