package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.ao */
/* loaded from: classes4.dex */
public class C7334ao extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24404a = "gmin";

    /* renamed from: b */
    short f24405b = 64;

    /* renamed from: c */
    int f24406c = 32768;

    /* renamed from: d */
    int f24407d = 32768;

    /* renamed from: e */
    int f24408e = 32768;

    /* renamed from: f */
    short f24409f;

    /* renamed from: o */
    short f24410o;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 16L;
    }

    public C7334ao() {
        super(f24404a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.putShort(this.f24405b);
        C3930i.m57261b(byteBuffer, this.f24406c);
        C3930i.m57261b(byteBuffer, this.f24407d);
        C3930i.m57261b(byteBuffer, this.f24408e);
        byteBuffer.putShort(this.f24409f);
        byteBuffer.putShort(this.f24410o);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24405b = byteBuffer.getShort();
        this.f24406c = C3928g.m57278d(byteBuffer);
        this.f24407d = C3928g.m57278d(byteBuffer);
        this.f24408e = C3928g.m57278d(byteBuffer);
        this.f24409f = byteBuffer.getShort();
        this.f24410o = byteBuffer.getShort();
    }

    /* renamed from: c */
    public short m45693c() {
        return this.f24405b;
    }

    /* renamed from: a */
    public void m45695a(short s) {
        this.f24405b = s;
    }

    /* renamed from: i */
    public int m45688i() {
        return this.f24406c;
    }

    /* renamed from: c */
    public void m45692c(int i) {
        this.f24406c = i;
    }

    /* renamed from: j */
    public int m45687j() {
        return this.f24407d;
    }

    /* renamed from: d */
    public void m45690d(int i) {
        this.f24407d = i;
    }

    /* renamed from: k */
    public int m45686k() {
        return this.f24408e;
    }

    /* renamed from: e */
    public void m45689e(int i) {
        this.f24408e = i;
    }

    /* renamed from: l */
    public short m45685l() {
        return this.f24409f;
    }

    /* renamed from: b */
    public void m45694b(short s) {
        this.f24409f = s;
    }

    /* renamed from: m */
    public short m45684m() {
        return this.f24410o;
    }

    /* renamed from: c */
    public void m45691c(short s) {
        this.f24410o = s;
    }

    public String toString() {
        return "BaseMediaInfoAtom{graphicsMode=" + ((int) this.f24405b) + ", opColorR=" + this.f24406c + ", opColorG=" + this.f24407d + ", opColorB=" + this.f24408e + ", balance=" + ((int) this.f24409f) + ", reserved=" + ((int) this.f24410o) + '}';
    }
}
