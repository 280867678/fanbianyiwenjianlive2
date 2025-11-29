package com.googlecode.mp4parser.p235b.p245h;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7481o;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.C3858bk;
import com.umeng.commonsdk.proguard.C16075n;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.b.h.f */
/* loaded from: classes4.dex */
public class C7429f extends AbstractC7434c {

    /* renamed from: a */
    public static byte[] f24750a = {-48, -118, 79, 24, C16075n.f50007n, -13, 74, -126, -74, -56, 50, -40, -85, -95, -125, -45};

    /* renamed from: b */
    UUID f24751b;

    /* renamed from: c */
    AbstractC7425c f24752c;

    public C7429f() {
        super(C3858bk.f11338b, f24750a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f24752c.mo45233b().limit() + 24;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: w */
    public byte[] mo45268w() {
        return f24750a;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57264a(byteBuffer, this.f24751b.getMostSignificantBits());
        C3930i.m57264a(byteBuffer, this.f24751b.getLeastSignificantBits());
        ByteBuffer b = this.f24752c.mo45233b();
        b.rewind();
        C3930i.m57260b(byteBuffer, b.limit());
        byteBuffer.put(b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        byte[] bArr = new byte[16];
        byteBuffer.get(bArr);
        this.f24751b = C7481o.m45091a(bArr);
        C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f24752c = AbstractC7425c.m45281a(this.f24751b, byteBuffer);
    }

    /* renamed from: c */
    public UUID m45272c() {
        return this.f24751b;
    }

    /* renamed from: a */
    public void m45273a(UUID uuid) {
        this.f24751b = uuid;
    }

    /* renamed from: i */
    public String m45271i() {
        return this.f24751b.toString();
    }

    /* renamed from: j */
    public AbstractC7425c m45270j() {
        return this.f24752c;
    }

    /* renamed from: k */
    public String m45269k() {
        return this.f24752c.toString();
    }

    /* renamed from: a */
    public void m45274a(AbstractC7425c cVar) {
        this.f24752c = cVar;
    }

    public String toString() {
        return "UuidBasedProtectionSystemSpecificHeaderBox{systemId=" + this.f24751b.toString() + ", dataSize=" + this.f24752c.mo45233b().limit() + '}';
    }
}
