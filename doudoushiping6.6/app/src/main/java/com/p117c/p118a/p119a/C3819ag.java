package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.c.a.a.ag */
/* loaded from: classes2.dex */
public class C3819ag extends C7315b {

    /* renamed from: a */
    public static final String f11223a = "meta";

    /* renamed from: b */
    private int f11224b;

    /* renamed from: c */
    private int f11225c;

    /* renamed from: a */
    public int m57801a() {
        return this.f11224b;
    }

    /* renamed from: a */
    public void m57800a(int i) {
        this.f11224b = i;
    }

    /* renamed from: b */
    public int m57798b() {
        return this.f11225c;
    }

    /* renamed from: b */
    public void m57797b(int i) {
        this.f11225c = i;
    }

    /* renamed from: a */
    protected final long m57799a(ByteBuffer byteBuffer) {
        this.f11224b = C3928g.m57276f(byteBuffer);
        this.f11225c = C3928g.m57279c(byteBuffer);
        return 4L;
    }

    /* renamed from: b */
    protected final void m57796b(ByteBuffer byteBuffer) {
        C3930i.m57254d(byteBuffer, this.f11224b);
        C3930i.m57265a(byteBuffer, this.f11225c);
    }

    public C3819ag() {
        super(f11223a);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        eVar.mo45078a(allocate);
        m57799a((ByteBuffer) allocate.rewind());
        mo45224a(eVar, j - 4, cVar);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(4);
        m57796b(allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 4;
        return u + ((this.f24386q || u >= 4294967296L) ? 16 : 8);
    }
}
