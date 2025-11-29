package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.b.j */
/* loaded from: classes2.dex */
public class C4335j extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12713a = "tibr";

    /* renamed from: b */
    long f12714b;

    /* renamed from: c */
    long f12715c;

    /* renamed from: d */
    long f12716d;

    /* renamed from: e */
    long f12717e;

    /* renamed from: f */
    long f12718f;

    /* renamed from: o */
    long f12719o;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 24L;
    }

    public C4335j() {
        super(f12713a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C3930i.m57260b(byteBuffer, this.f12714b);
        C3930i.m57260b(byteBuffer, this.f12715c);
        C3930i.m57260b(byteBuffer, this.f12716d);
        C3930i.m57260b(byteBuffer, this.f12717e);
        C3930i.m57260b(byteBuffer, this.f12718f);
        C3930i.m57260b(byteBuffer, this.f12719o);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f12714b = C3928g.m57280b(byteBuffer);
        this.f12715c = C3928g.m57280b(byteBuffer);
        this.f12716d = C3928g.m57280b(byteBuffer);
        this.f12717e = C3928g.m57280b(byteBuffer);
        this.f12718f = C3928g.m57280b(byteBuffer);
        this.f12719o = C3928g.m57280b(byteBuffer);
    }

    /* renamed from: a */
    public long m56079a() {
        return this.f12714b;
    }

    /* renamed from: a */
    public void m56078a(long j) {
        this.f12714b = j;
    }

    /* renamed from: b */
    public long m56077b() {
        return this.f12715c;
    }

    /* renamed from: b */
    public void m56076b(long j) {
        this.f12715c = j;
    }

    /* renamed from: c */
    public long m56075c() {
        return this.f12716d;
    }

    /* renamed from: c */
    public void m56074c(long j) {
        this.f12716d = j;
    }

    /* renamed from: i */
    public long m56070i() {
        return this.f12717e;
    }

    /* renamed from: d */
    public void m56073d(long j) {
        this.f12717e = j;
    }

    /* renamed from: j */
    public long m56069j() {
        return this.f12718f;
    }

    /* renamed from: e */
    public void m56072e(long j) {
        this.f12718f = j;
    }

    /* renamed from: k */
    public long m56068k() {
        return this.f12719o;
    }

    /* renamed from: f */
    public void m56071f(long j) {
        this.f12719o = j;
    }
}
