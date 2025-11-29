package com.p117c.p118a.p119a.p126g;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.g.a */
/* loaded from: classes2.dex */
public class C3898a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11509a = "albr";

    /* renamed from: b */
    private String f11510b;

    /* renamed from: c */
    private String f11511c;

    public C3898a() {
        super(f11509a);
    }

    /* renamed from: c */
    public String m57365c() {
        return this.f11510b;
    }

    /* renamed from: i */
    public String m57364i() {
        return this.f11511c;
    }

    /* renamed from: a */
    public void m57367a(String str) {
        this.f11510b = str;
    }

    /* renamed from: b */
    public void m57366b(String str) {
        this.f11511c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11511c) + 6 + 1;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11510b = C3928g.m57270l(byteBuffer);
        this.f11511c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11510b);
        byteBuffer.put(C3933l.m57248a(this.f11511c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "AlbumArtistBox[language=" + m57365c() + ";albumArtist=" + m57364i() + "]";
    }
}
