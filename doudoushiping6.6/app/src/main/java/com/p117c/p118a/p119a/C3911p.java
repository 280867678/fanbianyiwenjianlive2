package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.p */
/* loaded from: classes2.dex */
public class C3911p extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11541a = "dscp";

    /* renamed from: b */
    private String f11542b;

    /* renamed from: c */
    private String f11543c;

    public C3911p() {
        super(f11541a);
    }

    /* renamed from: c */
    public String m57332c() {
        return this.f11542b;
    }

    /* renamed from: i */
    public String m57331i() {
        return this.f11543c;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11543c) + 7;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11542b = C3928g.m57270l(byteBuffer);
        this.f11543c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11542b);
        byteBuffer.put(C3933l.m57248a(this.f11543c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "DescriptionBox[language=" + m57332c() + ";description=" + m57331i() + "]";
    }

    /* renamed from: a */
    public void m57334a(String str) {
        this.f11542b = str;
    }

    /* renamed from: b */
    public void m57333b(String str) {
        this.f11543c = str;
    }
}
