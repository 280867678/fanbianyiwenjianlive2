package com.p117c.p118a.p119a.p124e;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.c.a.a.e.e */
/* loaded from: classes2.dex */
public class C3888e extends AbstractC3883a {

    /* renamed from: b */
    public static final String f11455b = "ovc1";

    /* renamed from: c */
    private byte[] f11456c = new byte[0];

    public C3888e() {
        super(f11455b);
    }

    /* renamed from: b */
    public byte[] m57438b() {
        return this.f11456c;
    }

    /* renamed from: a */
    public void m57439a(byte[] bArr) {
        this.f11456c = bArr;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(C7466c.m45137a(j));
        eVar.mo45078a(allocate);
        allocate.position(6);
        this.f11418a = C3928g.m57278d(allocate);
        this.f11456c = new byte[allocate.remaining()];
        allocate.get(this.f11456c);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f11418a);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        writableByteChannel.write(ByteBuffer.wrap(this.f11456c));
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        return ((this.f24386q || ((long) (this.f11456c.length + 16)) >= 4294967296L) ? 16L : 8L) + this.f11456c.length + 8;
    }
}
