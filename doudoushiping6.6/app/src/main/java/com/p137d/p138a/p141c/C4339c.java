package com.p137d.p138a.p141c;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.c.c */
/* loaded from: classes2.dex */
public class C4339c extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12735a = "vlab";

    /* renamed from: b */
    String f12736b;

    public C4339c() {
        super(f12735a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f12736b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3933l.m57248a(this.f12736b));
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f12736b = C3928g.m57281a(byteBuffer, byteBuffer.remaining());
    }

    /* renamed from: a */
    public String m56041a() {
        return this.f12736b;
    }

    /* renamed from: a */
    public void m56040a(String str) {
        this.f12736b = str;
    }
}
