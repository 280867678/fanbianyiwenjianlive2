package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.aw */
/* loaded from: classes4.dex */
public class C7342aw extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24455a = "enof";

    /* renamed from: b */
    double f24456b;

    /* renamed from: c */
    double f24457c;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 12L;
    }

    public C7342aw() {
        super(f24455a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57266a(byteBuffer, this.f24456b);
        C3930i.m57266a(byteBuffer, this.f24457c);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24456b = C3928g.m57273i(byteBuffer);
        this.f24457c = C3928g.m57273i(byteBuffer);
    }

    /* renamed from: c */
    public double m45609c() {
        return this.f24456b;
    }

    /* renamed from: a */
    public void m45611a(double d) {
        this.f24456b = d;
    }

    /* renamed from: i */
    public double m45608i() {
        return this.f24457c;
    }

    /* renamed from: b */
    public void m45610b(double d) {
        this.f24457c = d;
    }
}
