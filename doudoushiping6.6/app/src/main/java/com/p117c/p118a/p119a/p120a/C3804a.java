package com.p117c.p118a.p119a.p120a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.a.a */
/* loaded from: classes2.dex */
public class C3804a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11171a = "rmdr";

    /* renamed from: b */
    private long f11172b;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 8L;
    }

    public C3804a() {
        super(f11171a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11172b = C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11172b);
    }

    /* renamed from: c */
    public long m57866c() {
        return this.f11172b;
    }
}
