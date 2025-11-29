package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;
import com.umeng.analytics.pro.C6537cb;

/* renamed from: com.github.penfeizhou.animation.gif.decode.j */
/* loaded from: classes.dex */
public class C4246j implements AbstractC4235b {

    /* renamed from: a */
    public int f15886a;

    /* renamed from: b */
    public int f15887b;

    /* renamed from: c */
    public int f15888c;

    /* renamed from: d */
    public int f15889d;

    /* renamed from: e */
    private byte f15890e;

    /* renamed from: f */
    public C4236c f15891f;

    /* renamed from: g */
    public int f15892g;

    /* renamed from: h */
    public int f15893h;

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        this.f15886a = gifReader.m12270b();
        this.f15887b = gifReader.m12270b();
        this.f15888c = gifReader.m12270b();
        this.f15889d = gifReader.m12270b();
        this.f15890e = gifReader.peek();
        if (m12276c()) {
            C4236c c4236c = new C4236c(m12275d());
            this.f15891f = c4236c;
            c4236c.mo12272a(gifReader);
        }
        this.f15892g = gifReader.peek() & 255;
        this.f15893h = gifReader.position();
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
    public boolean m12277b() {
        return (this.f15890e & 64) == 64;
    }

    /* renamed from: c */
    public boolean m12276c() {
        return (this.f15890e & 128) == 128;
    }

    /* renamed from: d */
    public int m12275d() {
        return 2 << (this.f15890e & C6537cb.f26430m);
    }
}
