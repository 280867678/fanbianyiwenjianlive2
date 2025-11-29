package com.p117c.p118a.p119a.p126g;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.g.b */
/* loaded from: classes2.dex */
public class C3899b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11512a = "cdis";

    /* renamed from: b */
    private String f11513b;

    /* renamed from: c */
    private String f11514c;

    public C3899b() {
        super(f11512a);
    }

    /* renamed from: c */
    public String m57363c() {
        return this.f11513b;
    }

    /* renamed from: i */
    public String m57362i() {
        return this.f11514c;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11514c) + 2 + 5;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11513b = C3928g.m57270l(byteBuffer);
        this.f11514c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11513b);
        byteBuffer.put(C3933l.m57248a(this.f11514c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "ContentDistributorIdBox[language=" + m57363c() + ";contentDistributorId=" + m57362i() + "]";
    }
}
