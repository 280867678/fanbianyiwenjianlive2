package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bn */
/* loaded from: classes2.dex */
public class C3861bn extends AbstractC7434c {

    /* renamed from: b */
    public static final String f11344b = "xml ";

    /* renamed from: a */
    String f11345a = "";

    public C3861bn() {
        super(f11344b);
    }

    /* renamed from: c */
    public String m57613c() {
        return this.f11345a;
    }

    /* renamed from: a */
    public void m57614a(String str) {
        this.f11345a = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11345a) + 4;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11345a = C3928g.m57281a(byteBuffer, byteBuffer.remaining());
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3933l.m57248a(this.f11345a));
    }

    public String toString() {
        return "XmlBox{xml='" + this.f11345a + "'}";
    }
}
