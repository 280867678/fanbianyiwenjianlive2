package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.k */
/* loaded from: classes2.dex */
public class C3906k extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11530a = "cprt";

    /* renamed from: b */
    private String f11531b;

    /* renamed from: c */
    private String f11532c;

    public C3906k() {
        super(f11530a);
    }

    /* renamed from: a */
    public String m57340a() {
        return this.f11531b;
    }

    /* renamed from: b */
    public String m57338b() {
        return this.f11532c;
    }

    /* renamed from: a */
    public void m57339a(String str) {
        this.f11531b = str;
    }

    /* renamed from: b */
    public void m57337b(String str) {
        this.f11532c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11532c) + 7;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11531b = C3928g.m57270l(byteBuffer);
        this.f11532c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11531b);
        byteBuffer.put(C3933l.m57248a(this.f11532c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "CopyrightBox[language=" + m57340a() + ";copyright=" + m57338b() + "]";
    }
}
