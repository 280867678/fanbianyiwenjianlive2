package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.n */
/* loaded from: classes4.dex */
public class C7358n extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24476a = "©xyz";

    /* renamed from: d */
    private static final int f24477d = 5575;

    /* renamed from: b */
    String f24478b;

    /* renamed from: c */
    int f24479c = f24477d;

    public C7358n() {
        super(f24476a);
    }

    /* renamed from: a */
    public String m45577a() {
        return this.f24478b;
    }

    /* renamed from: a */
    public void m45576a(String str) {
        this.f24479c = f24477d;
        this.f24478b = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f24478b) + 4;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.putShort((short) this.f24478b.length());
        byteBuffer.putShort((short) this.f24479c);
        byteBuffer.put(C3933l.m57248a(this.f24478b));
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        int i = byteBuffer.getShort();
        this.f24479c = byteBuffer.getShort();
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        this.f24478b = C3933l.m57247a(bArr);
    }

    public String toString() {
        return "AppleGPSCoordinatesBox[" + this.f24478b + "]";
    }
}
