package com.p117c.p118a.p119a.p126g;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.g.c */
/* loaded from: classes2.dex */
public class C3900c extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11515a = "cvru";

    /* renamed from: b */
    private String f11516b;

    public C3900c() {
        super(f11515a);
    }

    /* renamed from: c */
    public String m57360c() {
        return this.f11516b;
    }

    /* renamed from: a */
    public void m57361a(String str) {
        this.f11516b = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11516b) + 5;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11516b = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3933l.m57248a(this.f11516b));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "CoverUriBox[coverUri=" + m57360c() + "]";
    }
}
