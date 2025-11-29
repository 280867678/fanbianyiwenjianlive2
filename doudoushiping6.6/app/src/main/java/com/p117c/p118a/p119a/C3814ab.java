package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.c.a.a.ab */
/* loaded from: classes2.dex */
public class C3814ab extends C7315b implements AbstractC3918v {

    /* renamed from: a */
    public static final String f11209a = "ipro";

    /* renamed from: b */
    private int f11210b;

    /* renamed from: c */
    private int f11211c;

    public C3814ab() {
        super(f11209a);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: n_ */
    public int mo45085n_() {
        return this.f11210b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b_ */
    public void mo45086b_(int i) {
        this.f11210b = i;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: o_ */
    public int mo45084o_() {
        return this.f11211c;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b */
    public void mo45088b(int i) {
        this.f11211c = i;
    }

    /* renamed from: d */
    public C3838aw m57821d() {
        if (!mo45090a(C3838aw.class).isEmpty()) {
            return (C3838aw) mo45090a(C3838aw.class).get(0);
        }
        return null;
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        eVar.mo45078a(allocate);
        allocate.rewind();
        this.f11210b = C3928g.m57276f(allocate);
        this.f11211c = C3928g.m57279c(allocate);
        mo45224a(eVar, j - 6, cVar);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(6);
        C3930i.m57254d(allocate, this.f11210b);
        C3930i.m57265a(allocate, this.f11211c);
        C3930i.m57261b(allocate, mo45220c().size());
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 6;
        return u + ((this.f24386q || u >= 4294967296L) ? 16 : 8);
    }
}
