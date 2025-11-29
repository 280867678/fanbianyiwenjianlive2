package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c */
/* loaded from: classes2.dex */
public class C3862c extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11346a = "auth";

    /* renamed from: b */
    private String f11347b;

    /* renamed from: c */
    private String f11348c;

    public C3862c() {
        super("auth");
    }

    /* renamed from: a */
    public String m57612a() {
        return this.f11347b;
    }

    /* renamed from: b */
    public String m57610b() {
        return this.f11348c;
    }

    /* renamed from: a */
    public void m57611a(String str) {
        this.f11347b = str;
    }

    /* renamed from: b */
    public void m57609b(String str) {
        this.f11348c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11348c) + 7;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11347b = C3928g.m57270l(byteBuffer);
        this.f11348c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11347b);
        byteBuffer.put(C3933l.m57248a(this.f11348c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "AuthorBox[language=" + m57612a() + ";author=" + m57610b() + "]";
    }
}
