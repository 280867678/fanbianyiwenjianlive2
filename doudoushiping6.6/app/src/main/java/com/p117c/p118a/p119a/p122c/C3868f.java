package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.f */
/* loaded from: classes2.dex */
public class C3868f extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11356a = "mfro";

    /* renamed from: b */
    private long f11357b;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 8L;
    }

    public C3868f() {
        super(f11356a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11357b = C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11357b);
    }

    /* renamed from: c */
    public long m57597c() {
        return this.f11357b;
    }

    /* renamed from: a */
    public void m57598a(long j) {
        this.f11357b = j;
    }
}
