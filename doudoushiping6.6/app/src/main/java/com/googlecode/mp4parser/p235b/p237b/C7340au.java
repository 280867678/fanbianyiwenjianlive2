package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.p124e.AbstractC3889f;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.au */
/* loaded from: classes4.dex */
public class C7340au extends AbstractC7231a implements AbstractC3889f {

    /* renamed from: a */
    public static final String f24445a = "tmcd";

    /* renamed from: b */
    int f24446b;

    /* renamed from: c */
    int f24447c;

    /* renamed from: d */
    int f24448d;

    /* renamed from: e */
    int f24449e;

    /* renamed from: f */
    int f24450f;

    /* renamed from: o */
    long f24451o;

    /* renamed from: p */
    int f24452p;

    /* renamed from: q */
    byte[] f24453q = new byte[0];

    public C7340au() {
        super(f24445a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f24453q.length + 28;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(new byte[]{0, 0, 0, 0, 0, 0});
        C3930i.m57261b(byteBuffer, this.f24452p);
        byteBuffer.putInt(this.f24449e);
        C3930i.m57260b(byteBuffer, this.f24451o);
        byteBuffer.putInt(this.f24446b);
        byteBuffer.putInt(this.f24447c);
        C3930i.m57254d(byteBuffer, this.f24448d);
        C3930i.m57265a(byteBuffer, this.f24450f);
        byteBuffer.put(this.f24453q);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        byteBuffer.position(6);
        this.f24452p = C3928g.m57278d(byteBuffer);
        this.f24449e = byteBuffer.getInt();
        this.f24451o = C3928g.m57280b(byteBuffer);
        this.f24446b = byteBuffer.getInt();
        this.f24447c = byteBuffer.getInt();
        this.f24448d = C3928g.m57276f(byteBuffer);
        this.f24450f = C3928g.m57279c(byteBuffer);
        this.f24453q = new byte[byteBuffer.remaining()];
        byteBuffer.get(this.f24453q);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3889f
    /* renamed from: a */
    public int mo45627a() {
        return this.f24452p;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3889f
    /* renamed from: a */
    public void mo45626a(int i) {
        this.f24452p = i;
    }

    public String toString() {
        return "TimeCodeBox{timeScale=" + this.f24446b + ", frameDuration=" + this.f24447c + ", numberOfFrames=" + this.f24448d + ", reserved1=" + this.f24449e + ", reserved2=" + this.f24450f + ", flags=" + this.f24451o + '}';
    }

    /* renamed from: b */
    public int m45623b() {
        return this.f24446b;
    }

    /* renamed from: b */
    public void m45622b(int i) {
        this.f24446b = i;
    }

    /* renamed from: c */
    public int m45621c() {
        return this.f24447c;
    }

    /* renamed from: c */
    public void m45620c(int i) {
        this.f24447c = i;
    }

    /* renamed from: i */
    public int m45616i() {
        return this.f24448d;
    }

    /* renamed from: d */
    public void m45619d(int i) {
        this.f24448d = i;
    }

    /* renamed from: j */
    public int m45615j() {
        return this.f24449e;
    }

    /* renamed from: e */
    public void m45618e(int i) {
        this.f24449e = i;
    }

    /* renamed from: k */
    public int m45614k() {
        return this.f24450f;
    }

    /* renamed from: f */
    public void m45617f(int i) {
        this.f24450f = i;
    }

    /* renamed from: l */
    public long m45613l() {
        return this.f24451o;
    }

    /* renamed from: a */
    public void m45625a(long j) {
        this.f24451o = j;
    }

    /* renamed from: m */
    public byte[] m45612m() {
        return this.f24453q;
    }

    /* renamed from: a */
    public void m45624a(byte[] bArr) {
        this.f24453q = bArr;
    }
}
