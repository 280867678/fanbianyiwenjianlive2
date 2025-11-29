package com.googlecode.mp4parser.p235b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7397d;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.a */
/* loaded from: classes4.dex */
public class C7316a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24387a = "dac3";

    /* renamed from: b */
    int f24388b;

    /* renamed from: c */
    int f24389c;

    /* renamed from: d */
    int f24390d;

    /* renamed from: e */
    int f24391e;

    /* renamed from: f */
    int f24392f;

    /* renamed from: o */
    int f24393o;

    /* renamed from: p */
    int f24394p;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 3L;
    }

    public C7316a() {
        super(f24387a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        C7396c cVar = new C7396c(byteBuffer);
        this.f24388b = cVar.m45403a(2);
        this.f24389c = cVar.m45403a(5);
        this.f24390d = cVar.m45403a(3);
        this.f24391e = cVar.m45403a(3);
        this.f24392f = cVar.m45403a(1);
        this.f24393o = cVar.m45403a(5);
        this.f24394p = cVar.m45403a(5);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C7397d dVar = new C7397d(byteBuffer);
        dVar.m45399a(this.f24388b, 2);
        dVar.m45399a(this.f24389c, 5);
        dVar.m45399a(this.f24390d, 3);
        dVar.m45399a(this.f24391e, 3);
        dVar.m45399a(this.f24392f, 1);
        dVar.m45399a(this.f24393o, 5);
        dVar.m45399a(this.f24394p, 5);
    }

    /* renamed from: a */
    public int m45724a() {
        return this.f24388b;
    }

    /* renamed from: a */
    public void m45723a(int i) {
        this.f24388b = i;
    }

    /* renamed from: b */
    public int m45722b() {
        return this.f24389c;
    }

    /* renamed from: b */
    public void m45721b(int i) {
        this.f24389c = i;
    }

    /* renamed from: c */
    public int m45720c() {
        return this.f24390d;
    }

    /* renamed from: c */
    public void m45719c(int i) {
        this.f24390d = i;
    }

    /* renamed from: i */
    public int m45714i() {
        return this.f24391e;
    }

    /* renamed from: d */
    public void m45718d(int i) {
        this.f24391e = i;
    }

    /* renamed from: j */
    public int m45713j() {
        return this.f24392f;
    }

    /* renamed from: e */
    public void m45717e(int i) {
        this.f24392f = i;
    }

    /* renamed from: k */
    public int m45712k() {
        return this.f24393o;
    }

    /* renamed from: f */
    public void m45716f(int i) {
        this.f24393o = i;
    }

    /* renamed from: l */
    public int m45711l() {
        return this.f24394p;
    }

    /* renamed from: g */
    public void m45715g(int i) {
        this.f24394p = i;
    }

    public String toString() {
        return "AC3SpecificBox{fscod=" + this.f24388b + ", bsid=" + this.f24389c + ", bsmod=" + this.f24390d + ", acmod=" + this.f24391e + ", lfeon=" + this.f24392f + ", bitRateCode=" + this.f24393o + ", reserved=" + this.f24394p + '}';
    }
}
