package com.p137d.p138a.p141c;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.c.a */
/* loaded from: classes2.dex */
public class C4337a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12732a = "vttC";

    /* renamed from: b */
    String f12733b;

    public C4337a() {
        super(f12732a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f12733b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3933l.m57248a(this.f12733b));
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f12733b = C3928g.m57281a(byteBuffer, byteBuffer.remaining());
    }

    /* renamed from: a */
    public String m56045a() {
        return this.f12733b;
    }

    /* renamed from: a */
    public void m56044a(String str) {
        this.f12733b = str;
    }
}
