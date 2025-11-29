package com.googlecode.mp4parser;

import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.b */
/* loaded from: classes4.dex */
public class C7315b extends C7441d implements AbstractC3879d {

    /* renamed from: a */
    private long f24383a;

    /* renamed from: o */
    AbstractC3905j f24384o;

    /* renamed from: p */
    protected String f24385p;

    /* renamed from: q */
    protected boolean f24386q;

    public C7315b(String str) {
        this.f24385p = str;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: e */
    public AbstractC3905j mo44138e() {
        return this.f24384o;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: g */
    public long mo44136g() {
        return this.f24383a;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44143a(AbstractC3905j jVar) {
        this.f24384o = jVar;
    }

    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u();
        return u + ((this.f24386q || 8 + u >= 4294967296L) ? 16 : 8);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: h */
    public String mo44135h() {
        return this.f24385p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public ByteBuffer mo45083t() {
        ByteBuffer byteBuffer;
        if (this.f24386q || mo44137f() >= 4294967296L) {
            byteBuffer = ByteBuffer.wrap(new byte[]{0, 0, 0, 1, this.f24385p.getBytes()[0], this.f24385p.getBytes()[1], this.f24385p.getBytes()[2], this.f24385p.getBytes()[3], 0, 0, 0, 0, 0, 0, 0, 0});
            byteBuffer.position(8);
            C3930i.m57264a(byteBuffer, mo44137f());
        } else {
            byteBuffer = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, this.f24385p.getBytes()[0], this.f24385p.getBytes()[1], this.f24385p.getBytes()[2], this.f24385p.getBytes()[3]});
            C3930i.m57260b(byteBuffer, mo44137f());
        }
        byteBuffer.rewind();
        return byteBuffer;
    }

    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        this.f24383a = eVar.mo45077b() - byteBuffer.remaining();
        this.f24386q = byteBuffer.remaining() == 16;
        mo45224a(eVar, j, cVar);
    }

    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7441d
    /* renamed from: a */
    public void mo45224a(AbstractC7461e eVar, long j, AbstractC3924c cVar) throws IOException {
        this.f24785s = eVar;
        this.f24787u = eVar.mo45077b();
        this.f24788v = this.f24787u - ((this.f24386q || 8 + j >= 4294967296L) ? 16 : 8);
        eVar.mo45081a(eVar.mo45077b() + j);
        this.f24789w = eVar.mo45077b();
        this.f24784r = cVar;
    }
}
