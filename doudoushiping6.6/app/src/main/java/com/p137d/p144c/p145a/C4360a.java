package com.p137d.p144c.p145a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.d.c.a.a */
/* loaded from: classes2.dex */
public class C4360a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f12791a = "emsg";

    /* renamed from: b */
    String f12792b;

    /* renamed from: c */
    String f12793c;

    /* renamed from: d */
    long f12794d;

    /* renamed from: e */
    long f12795e;

    /* renamed from: f */
    long f12796f;

    /* renamed from: o */
    long f12797o;

    /* renamed from: p */
    byte[] f12798p;

    public C4360a() {
        super(f12791a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f12792b = C3928g.m57275g(byteBuffer);
        this.f12793c = C3928g.m57275g(byteBuffer);
        this.f12794d = C3928g.m57280b(byteBuffer);
        this.f12795e = C3928g.m57280b(byteBuffer);
        this.f12796f = C3928g.m57280b(byteBuffer);
        this.f12797o = C3928g.m57280b(byteBuffer);
        this.f12798p = new byte[byteBuffer.remaining()];
        byteBuffer.get(this.f12798p);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57252d(byteBuffer, this.f12792b);
        C3930i.m57252d(byteBuffer, this.f12793c);
        C3930i.m57260b(byteBuffer, this.f12794d);
        C3930i.m57260b(byteBuffer, this.f12795e);
        C3930i.m57260b(byteBuffer, this.f12796f);
        C3930i.m57260b(byteBuffer, this.f12797o);
        byteBuffer.put(this.f12798p);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f12792b) + 22 + C3933l.m57246b(this.f12793c) + this.f12798p.length;
    }

    /* renamed from: c */
    public String m56018c() {
        return this.f12792b;
    }

    /* renamed from: a */
    public void m56022a(String str) {
        this.f12792b = str;
    }

    /* renamed from: i */
    public String m56015i() {
        return this.f12793c;
    }

    /* renamed from: b */
    public void m56019b(String str) {
        this.f12793c = str;
    }

    /* renamed from: j */
    public long m56014j() {
        return this.f12794d;
    }

    /* renamed from: a */
    public void m56023a(long j) {
        this.f12794d = j;
    }

    /* renamed from: k */
    public long m56013k() {
        return this.f12795e;
    }

    /* renamed from: b */
    public void m56020b(long j) {
        this.f12795e = j;
    }

    /* renamed from: l */
    public long m56012l() {
        return this.f12796f;
    }

    /* renamed from: c */
    public void m56017c(long j) {
        this.f12796f = j;
    }

    /* renamed from: m */
    public long m56011m() {
        return this.f12797o;
    }

    /* renamed from: d */
    public void m56016d(long j) {
        this.f12797o = j;
    }

    /* renamed from: n */
    public byte[] m56010n() {
        return this.f12798p;
    }

    /* renamed from: a */
    public void m56021a(byte[] bArr) {
        this.f12798p = bArr;
    }
}
