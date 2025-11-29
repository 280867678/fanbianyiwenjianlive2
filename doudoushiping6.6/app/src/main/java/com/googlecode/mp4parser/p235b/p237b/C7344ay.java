package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.ay */
/* loaded from: classes4.dex */
public class C7344ay extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24463a = "prof";

    /* renamed from: b */
    double f24464b;

    /* renamed from: c */
    double f24465c;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 12L;
    }

    public C7344ay() {
        super(f24463a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57266a(byteBuffer, this.f24464b);
        C3930i.m57266a(byteBuffer, this.f24465c);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24464b = C3928g.m57273i(byteBuffer);
        this.f24465c = C3928g.m57273i(byteBuffer);
    }

    /* renamed from: c */
    public double m45597c() {
        return this.f24464b;
    }

    /* renamed from: a */
    public void m45599a(double d) {
        this.f24464b = d;
    }

    /* renamed from: i */
    public double m45596i() {
        return this.f24465c;
    }

    /* renamed from: b */
    public void m45598b(double d) {
        this.f24465c = d;
    }
}
