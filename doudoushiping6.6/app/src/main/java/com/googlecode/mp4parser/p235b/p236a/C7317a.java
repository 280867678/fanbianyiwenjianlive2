package com.googlecode.mp4parser.p235b.p236a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.p124e.AbstractC3883a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.b.a.a */
/* loaded from: classes4.dex */
public class C7317a extends AbstractC3883a {

    /* renamed from: b */
    public static final String f24395b = "amf0";

    public C7317a() {
        super(f24395b);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        eVar.mo45078a(allocate);
        allocate.position(6);
        this.f11418a = C3928g.m57278d(allocate);
        mo45224a(eVar, j - 8, cVar);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f11418a);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 8;
        return u + ((this.f24386q || u >= 4294967296L) ? 16 : 8);
    }
}
