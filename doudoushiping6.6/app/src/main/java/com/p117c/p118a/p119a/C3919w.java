package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.w */
/* loaded from: classes2.dex */
public class C3919w extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11563a = "gnre";

    /* renamed from: b */
    private String f11564b;

    /* renamed from: c */
    private String f11565c;

    public C3919w() {
        super(f11563a);
    }

    /* renamed from: c */
    public String m57308c() {
        return this.f11564b;
    }

    /* renamed from: i */
    public String m57307i() {
        return this.f11565c;
    }

    /* renamed from: a */
    public void m57310a(String str) {
        this.f11564b = str;
    }

    /* renamed from: b */
    public void m57309b(String str) {
        this.f11565c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11565c) + 7;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11564b = C3928g.m57270l(byteBuffer);
        this.f11565c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11564b);
        byteBuffer.put(C3933l.m57248a(this.f11565c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "GenreBox[language=" + m57308c() + ";genre=" + m57307i() + "]";
    }
}
