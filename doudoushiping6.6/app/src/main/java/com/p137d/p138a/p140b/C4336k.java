package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.b.k */
/* loaded from: classes2.dex */
public class C4336k extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12720a = "tiri";

    /* renamed from: b */
    int f12721b;

    /* renamed from: c */
    int f12722c;

    /* renamed from: d */
    int f12723d;

    /* renamed from: e */
    int f12724e;

    /* renamed from: o */
    int f12726o;

    /* renamed from: p */
    int f12727p;

    /* renamed from: q */
    int f12728q;

    /* renamed from: r */
    int f12729r;

    /* renamed from: t */
    int f12731t;

    /* renamed from: f */
    int f12725f = 0;

    /* renamed from: s */
    int f12730s = 0;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 13L;
    }

    public C4336k() {
        super(f12720a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C3930i.m57261b(byteBuffer, this.f12721b);
        C3930i.m57254d(byteBuffer, this.f12722c);
        C3930i.m57254d(byteBuffer, this.f12723d);
        C3930i.m57254d(byteBuffer, this.f12724e);
        C3930i.m57254d(byteBuffer, this.f12725f);
        C3930i.m57261b(byteBuffer, this.f12726o);
        C3930i.m57261b(byteBuffer, this.f12727p);
        C3930i.m57254d(byteBuffer, (this.f12728q << 6) + (this.f12729r << 4) + this.f12730s);
        C3930i.m57261b(byteBuffer, this.f12731t);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f12721b = C3928g.m57278d(byteBuffer);
        this.f12722c = C3928g.m57276f(byteBuffer);
        this.f12723d = C3928g.m57276f(byteBuffer);
        this.f12724e = C3928g.m57276f(byteBuffer);
        this.f12725f = C3928g.m57276f(byteBuffer);
        this.f12726o = C3928g.m57278d(byteBuffer);
        this.f12727p = C3928g.m57278d(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f12728q = (f & 192) >> 6;
        this.f12729r = (f & 48) >> 4;
        this.f12730s = f & 15;
        this.f12731t = C3928g.m57278d(byteBuffer);
    }

    /* renamed from: a */
    public int m56067a() {
        return this.f12721b;
    }

    /* renamed from: a */
    public void m56066a(int i) {
        this.f12721b = i;
    }

    /* renamed from: b */
    public int m56065b() {
        return this.f12722c;
    }

    /* renamed from: b */
    public void m56064b(int i) {
        this.f12722c = i;
    }

    /* renamed from: c */
    public int m56063c() {
        return this.f12723d;
    }

    /* renamed from: c */
    public void m56062c(int i) {
        this.f12723d = i;
    }

    /* renamed from: i */
    public int m56056i() {
        return this.f12724e;
    }

    /* renamed from: d */
    public void m56061d(int i) {
        this.f12724e = i;
    }

    /* renamed from: j */
    public int m56054j() {
        return this.f12725f;
    }

    /* renamed from: e */
    public void m56060e(int i) {
        this.f12725f = i;
    }

    /* renamed from: k */
    public int m56052k() {
        return this.f12726o;
    }

    /* renamed from: f */
    public void m56059f(int i) {
        this.f12726o = i;
    }

    /* renamed from: l */
    public int m56050l() {
        return this.f12727p;
    }

    /* renamed from: g */
    public void m56058g(int i) {
        this.f12727p = i;
    }

    /* renamed from: m */
    public int m56049m() {
        return this.f12728q;
    }

    /* renamed from: h */
    public void m56057h(int i) {
        this.f12728q = i;
    }

    /* renamed from: n */
    public int m56048n() {
        return this.f12729r;
    }

    /* renamed from: i */
    public void m56055i(int i) {
        this.f12729r = i;
    }

    /* renamed from: o */
    public int m56047o() {
        return this.f12730s;
    }

    /* renamed from: j */
    public void m56053j(int i) {
        this.f12730s = i;
    }

    /* renamed from: p */
    public int m56046p() {
        return this.f12731t;
    }

    /* renamed from: k */
    public void m56051k(int i) {
        this.f12731t = i;
    }
}
