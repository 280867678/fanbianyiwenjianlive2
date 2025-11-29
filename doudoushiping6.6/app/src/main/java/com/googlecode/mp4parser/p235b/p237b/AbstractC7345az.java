package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.googlecode.mp4parser.b.b.az */
/* loaded from: classes4.dex */
public abstract class AbstractC7345az extends AbstractC7354j {

    /* renamed from: e */
    String f24466e;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7345az(String str) {
        super(str, 1);
    }

    /* renamed from: a */
    public String m45595a() {
        if (!m45971x()) {
            m45972v();
        }
        return this.f24466e;
    }

    /* renamed from: a */
    public void m45594a(String str) {
        this.f24466e = str;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    @AbstractC7232a
    /* renamed from: b */
    public byte[] mo45572b() {
        return C3933l.m57248a(this.f24466e);
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected int mo45570c() {
        return this.f24466e.getBytes(Charset.forName("UTF-8")).length;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected void mo45569c(ByteBuffer byteBuffer) {
        this.f24466e = C3928g.m57281a(byteBuffer, byteBuffer.remaining());
    }
}
