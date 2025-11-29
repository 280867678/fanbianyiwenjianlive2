package com.p117c.p118a.p119a.p126g;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.g.d */
/* loaded from: classes2.dex */
public class C3901d extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11517a = "lrcu";

    /* renamed from: b */
    private String f11518b;

    public C3901d() {
        super(f11517a);
    }

    /* renamed from: c */
    public String m57358c() {
        return this.f11518b;
    }

    /* renamed from: a */
    public void m57359a(String str) {
        this.f11518b = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11518b) + 5;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11518b = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3933l.m57248a(this.f11518b));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "LyricsUriBox[lyricsUri=" + m57358c() + "]";
    }
}
