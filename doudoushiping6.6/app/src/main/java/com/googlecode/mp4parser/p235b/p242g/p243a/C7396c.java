package com.googlecode.mp4parser.p235b.p242g.p243a;

import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.g.a.c */
/* loaded from: classes4.dex */
public class C7396c {

    /* renamed from: a */
    int f24654a;

    /* renamed from: b */
    int f24655b;

    /* renamed from: c */
    private ByteBuffer f24656c;

    public C7396c(ByteBuffer byteBuffer) {
        this.f24656c = byteBuffer;
        this.f24654a = byteBuffer.position();
    }

    /* renamed from: a */
    public boolean m45404a() {
        return m45403a(1) == 1;
    }

    /* renamed from: a */
    public int m45403a(int i) {
        int i2;
        int i3 = this.f24656c.get(this.f24654a + (this.f24655b / 8));
        if (i3 < 0) {
            i3 += 256;
        }
        int i4 = this.f24655b;
        int i5 = 8 - (i4 % 8);
        if (i <= i5) {
            i2 = ((i3 << (i4 % 8)) & 255) >> ((i4 % 8) + (i5 - i));
            this.f24655b = i4 + i;
        } else {
            int i6 = i - i5;
            i2 = (m45403a(i5) << i6) + m45403a(i6);
        }
        ByteBuffer byteBuffer = this.f24656c;
        int i7 = this.f24654a;
        double d = this.f24655b;
        Double.isNaN(d);
        byteBuffer.position(i7 + ((int) Math.ceil(d / 8.0d)));
        return i2;
    }

    /* renamed from: b */
    public int m45402b() {
        return this.f24655b;
    }

    /* renamed from: c */
    public int m45401c() {
        int i = 8 - (this.f24655b % 8);
        if (i == 8) {
            i = 0;
        }
        m45403a(i);
        return i;
    }

    /* renamed from: d */
    public int m45400d() {
        return (this.f24656c.limit() * 8) - this.f24655b;
    }
}
