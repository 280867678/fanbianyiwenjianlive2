package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.b */
/* loaded from: classes2.dex */
public class C3864b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11350a = "mehd";

    /* renamed from: b */
    private long f11351b;

    public C3864b() {
        super(f11350a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return mo45085n_() == 1 ? 12L : 8L;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11351b = mo45085n_() == 1 ? C3928g.m57274h(byteBuffer) : C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 1) {
            C3930i.m57264a(byteBuffer, this.f11351b);
        } else {
            C3930i.m57260b(byteBuffer, this.f11351b);
        }
    }

    /* renamed from: c */
    public long m57607c() {
        return this.f11351b;
    }

    /* renamed from: a */
    public void m57608a(long j) {
        this.f11351b = j;
    }
}
