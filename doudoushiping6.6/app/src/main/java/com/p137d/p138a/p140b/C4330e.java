package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.b.e */
/* loaded from: classes2.dex */
public class C4330e extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12690a = "svpr";

    /* renamed from: c */
    int f12692c;

    /* renamed from: e */
    int f12694e;

    /* renamed from: b */
    int f12691b = 0;

    /* renamed from: d */
    int f12693d = 0;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 2L;
    }

    public C4330e() {
        super(f12690a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C3930i.m57254d(byteBuffer, (this.f12691b << 6) + this.f12692c);
        C3930i.m57254d(byteBuffer, (this.f12693d << 6) + this.f12694e);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f12692c = C3928g.m57276f(byteBuffer);
        int i = this.f12692c;
        this.f12691b = (i & 192) >> 6;
        this.f12692c = i & 63;
        this.f12694e = C3928g.m57276f(byteBuffer);
        int i2 = this.f12694e;
        this.f12693d = (i2 & 192) >> 6;
        this.f12694e = i2 & 63;
    }

    /* renamed from: a */
    public int m56113a() {
        return this.f12691b;
    }

    /* renamed from: a */
    public void m56112a(int i) {
        this.f12691b = i;
    }

    /* renamed from: b */
    public int m56111b() {
        return this.f12692c;
    }

    /* renamed from: b */
    public void m56110b(int i) {
        this.f12692c = i;
    }

    /* renamed from: c */
    public int m56109c() {
        return this.f12693d;
    }

    /* renamed from: c */
    public void m56108c(int i) {
        this.f12693d = i;
    }

    /* renamed from: i */
    public int m56106i() {
        return this.f12694e;
    }

    /* renamed from: d */
    public void m56107d(int i) {
        this.f12694e = i;
    }
}
