package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.c.a.a.t */
/* loaded from: classes2.dex */
public class C3916t implements AbstractC3879d {

    /* renamed from: a */
    public static final String f11555a = "free";

    /* renamed from: d */
    static final /* synthetic */ boolean f11556d = !C3916t.class.desiredAssertionStatus();

    /* renamed from: b */
    ByteBuffer f11557b;

    /* renamed from: c */
    List<AbstractC3879d> f11558c;

    /* renamed from: e */
    private AbstractC3905j f11559e;

    /* renamed from: f */
    private long f11560f;

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: h */
    public String mo44135h() {
        return f11555a;
    }

    public C3916t() {
        this.f11558c = new LinkedList();
        this.f11557b = ByteBuffer.wrap(new byte[0]);
    }

    public C3916t(int i) {
        this.f11558c = new LinkedList();
        this.f11557b = ByteBuffer.allocate(i);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: g */
    public long mo44136g() {
        return this.f11560f;
    }

    /* renamed from: a */
    public ByteBuffer m57315a() {
        ByteBuffer byteBuffer = this.f11557b;
        if (byteBuffer != null) {
            return (ByteBuffer) byteBuffer.duplicate().rewind();
        }
        return null;
    }

    /* renamed from: a */
    public void m57313a(ByteBuffer byteBuffer) {
        this.f11557b = byteBuffer;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        for (AbstractC3879d dVar : this.f11558c) {
            dVar.mo44141a(writableByteChannel);
        }
        ByteBuffer allocate = ByteBuffer.allocate(8);
        C3930i.m57260b(allocate, this.f11557b.limit() + 8);
        allocate.put(f11555a.getBytes());
        allocate.rewind();
        writableByteChannel.write(allocate);
        allocate.rewind();
        this.f11557b.rewind();
        writableByteChannel.write(this.f11557b);
        this.f11557b.rewind();
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: e */
    public AbstractC3905j mo44138e() {
        return this.f11559e;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44143a(AbstractC3905j jVar) {
        this.f11559e = jVar;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long j = 8;
        for (AbstractC3879d dVar : this.f11558c) {
            j += dVar.mo44137f();
        }
        return j + this.f11557b.limit();
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        this.f11560f = eVar.mo45077b() - byteBuffer.remaining();
        if (j > 1048576) {
            this.f11557b = eVar.mo45080a(eVar.mo45077b(), j);
            eVar.mo45081a(eVar.mo45077b() + j);
        } else if (f11556d || j < 2147483647L) {
            this.f11557b = ByteBuffer.allocate(C7466c.m45137a(j));
            eVar.mo45078a(this.f11557b);
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public void m57314a(AbstractC3879d dVar) {
        this.f11557b.position(C7466c.m45137a(dVar.mo44137f()));
        this.f11557b = this.f11557b.slice();
        this.f11558c.add(dVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3916t tVar = (C3916t) obj;
        return m57315a() == null ? tVar.m57315a() == null : m57315a().equals(tVar.m57315a());
    }

    public int hashCode() {
        ByteBuffer byteBuffer = this.f11557b;
        if (byteBuffer != null) {
            return byteBuffer.hashCode();
        }
        return 0;
    }
}
