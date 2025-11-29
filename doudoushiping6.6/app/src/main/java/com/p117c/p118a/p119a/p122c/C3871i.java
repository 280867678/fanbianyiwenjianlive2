package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.i */
/* loaded from: classes2.dex */
public class C3871i extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11370a = "trex";

    /* renamed from: b */
    private long f11371b;

    /* renamed from: c */
    private long f11372c;

    /* renamed from: d */
    private long f11373d;

    /* renamed from: e */
    private long f11374e;

    /* renamed from: f */
    private C3869g f11375f;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 24L;
    }

    public C3871i() {
        super(f11370a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11371b);
        C3930i.m57260b(byteBuffer, this.f11372c);
        C3930i.m57260b(byteBuffer, this.f11373d);
        C3930i.m57260b(byteBuffer, this.f11374e);
        this.f11375f.m57594a(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11371b = C3928g.m57280b(byteBuffer);
        this.f11372c = C3928g.m57280b(byteBuffer);
        this.f11373d = C3928g.m57280b(byteBuffer);
        this.f11374e = C3928g.m57280b(byteBuffer);
        this.f11375f = new C3869g(byteBuffer);
    }

    /* renamed from: c */
    public long m57572c() {
        return this.f11371b;
    }

    /* renamed from: i */
    public long m57569i() {
        return this.f11372c;
    }

    /* renamed from: j */
    public long m57568j() {
        return this.f11373d;
    }

    /* renamed from: k */
    public long m57567k() {
        return this.f11374e;
    }

    /* renamed from: l */
    public C3869g m57566l() {
        return this.f11375f;
    }

    /* renamed from: m */
    public String m57565m() {
        return this.f11375f.toString();
    }

    /* renamed from: a */
    public void m57575a(long j) {
        this.f11371b = j;
    }

    /* renamed from: b */
    public void m57573b(long j) {
        this.f11372c = j;
    }

    /* renamed from: c */
    public void m57571c(long j) {
        this.f11373d = j;
    }

    /* renamed from: d */
    public void m57570d(long j) {
        this.f11374e = j;
    }

    /* renamed from: a */
    public void m57574a(C3869g gVar) {
        this.f11375f = gVar;
    }
}
