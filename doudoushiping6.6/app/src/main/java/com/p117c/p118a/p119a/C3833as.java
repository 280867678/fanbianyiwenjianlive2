package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.p124e.AbstractC3883a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;

/* renamed from: com.c.a.a.as */
/* loaded from: classes2.dex */
public class C3833as extends C7315b implements AbstractC3918v {

    /* renamed from: a */
    public static final String f11269a = "stsd";

    /* renamed from: b */
    private int f11270b;

    /* renamed from: c */
    private int f11271c;

    public C3833as() {
        super(f11269a);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: n_ */
    public int mo45085n_() {
        return this.f11270b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b_ */
    public void mo45086b_(int i) {
        this.f11270b = i;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: o_ */
    public int mo45084o_() {
        return this.f11271c;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b */
    public void mo45088b(int i) {
        this.f11271c = i;
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        eVar.mo45078a(allocate);
        allocate.rewind();
        this.f11270b = C3928g.m57276f(allocate);
        this.f11271c = C3928g.m57279c(allocate);
        mo45224a(eVar, j - 8, cVar);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(8);
        C3930i.m57254d(allocate, this.f11270b);
        C3930i.m57265a(allocate, this.f11271c);
        C3930i.m57260b(allocate, mo45220c().size());
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    /* renamed from: d */
    public AbstractC3883a m57725d() {
        Iterator it2 = mo45090a(AbstractC3883a.class).iterator();
        if (it2.hasNext()) {
            return (AbstractC3883a) it2.next();
        }
        return null;
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 8;
        return u + ((this.f24386q || 8 + u >= 4294967296L) ? 16 : 8);
    }
}
