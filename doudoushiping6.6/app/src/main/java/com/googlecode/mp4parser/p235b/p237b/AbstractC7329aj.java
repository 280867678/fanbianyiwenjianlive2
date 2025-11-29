package com.googlecode.mp4parser.p235b.p237b;

import com.p117c.p118a.C3929h;
import com.p117c.p118a.C3931j;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.aj */
/* loaded from: classes4.dex */
public abstract class AbstractC7329aj extends AbstractC7354j {

    /* renamed from: d */
    long f24402d;

    /* renamed from: e */
    int f24403e = 1;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7329aj(String str) {
        super(str, 15);
    }

    /* renamed from: a */
    public int m45699a() {
        return this.f24403e;
    }

    /* renamed from: c */
    public void m45697c(int i) {
        this.f24403e = i;
    }

    /* renamed from: m */
    public long m45696m() {
        if (!m45971x()) {
            m45972v();
        }
        return this.f24402d;
    }

    /* renamed from: a */
    public void m45698a(long j) {
        if (j <= 127 && j > -128) {
            this.f24403e = 1;
        } else if (j <= 32767 && j > -32768 && this.f24403e < 2) {
            this.f24403e = 2;
        } else if (j > 8388607 || j <= -8388608 || this.f24403e >= 3) {
            this.f24403e = 4;
        } else {
            this.f24403e = 3;
        }
        this.f24402d = j;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: b */
    protected byte[] mo45572b() {
        int c = mo45570c();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[c]);
        C3931j.m57251a(this.f24402d, wrap, c);
        return wrap.array();
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected void mo45569c(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        this.f24402d = C3929h.m57267a(byteBuffer, remaining);
        this.f24403e = remaining;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected int mo45570c() {
        return this.f24403e;
    }
}
