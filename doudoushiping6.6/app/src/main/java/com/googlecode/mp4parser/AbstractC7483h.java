package com.googlecode.mp4parser;

import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3918v;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.h */
/* loaded from: classes4.dex */
public abstract class AbstractC7483h extends C7315b implements AbstractC3918v {

    /* renamed from: a */
    private static Logger f24970a = Logger.getLogger(AbstractC7483h.class.getName());

    /* renamed from: b */
    private int f24971b;

    /* renamed from: c */
    private int f24972c;

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: n_ */
    public int mo45085n_() {
        return this.f24971b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b_ */
    public void mo45086b_(int i) {
        this.f24971b = i;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: o_ */
    public int mo45084o_() {
        return this.f24972c;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b */
    public void mo45088b(int i) {
        this.f24972c = i;
    }

    @Override // com.googlecode.mp4parser.C7441d, com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public <T extends AbstractC3879d> List<T> mo45090a(Class<T> cls) {
        return mo45223a((Class) cls, false);
    }

    public AbstractC7483h(String str) {
        super(str);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        eVar.mo45078a(allocate);
        m45089a((ByteBuffer) allocate.rewind());
        super.mo44142a(eVar, byteBuffer, j, cVar);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        super.mo44141a(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7441d
    public String toString() {
        return getClass().getSimpleName() + "[childBoxes]";
    }

    /* renamed from: a */
    protected final long m45089a(ByteBuffer byteBuffer) {
        this.f24971b = C3928g.m57276f(byteBuffer);
        this.f24972c = C3928g.m57279c(byteBuffer);
        return 4L;
    }

    /* renamed from: b */
    protected final void m45087b(ByteBuffer byteBuffer) {
        C3930i.m57254d(byteBuffer, this.f24971b);
        C3930i.m57265a(byteBuffer, this.f24972c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.C7315b
    /* renamed from: t */
    public ByteBuffer mo45083t() {
        ByteBuffer byteBuffer;
        if (this.f24386q || mo44137f() >= 4294967296L) {
            byteBuffer = ByteBuffer.wrap(new byte[]{0, 0, 0, 1, this.f24385p.getBytes()[0], this.f24385p.getBytes()[1], this.f24385p.getBytes()[2], this.f24385p.getBytes()[3], 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
            byteBuffer.position(8);
            C3930i.m57264a(byteBuffer, mo44137f());
            m45087b(byteBuffer);
        } else {
            byteBuffer = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, this.f24385p.getBytes()[0], this.f24385p.getBytes()[1], this.f24385p.getBytes()[2], this.f24385p.getBytes()[3], 0, 0, 0, 0});
            C3930i.m57260b(byteBuffer, mo44137f());
            byteBuffer.position(8);
            m45087b(byteBuffer);
        }
        byteBuffer.rewind();
        return byteBuffer;
    }
}
