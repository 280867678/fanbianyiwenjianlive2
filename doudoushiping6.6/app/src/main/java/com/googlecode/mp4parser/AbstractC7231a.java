package com.googlecode.mp4parser;

import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.googlecode.mp4parser.p254f.AbstractC7475j;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3926e;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3858bk;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7231a implements AbstractC3879d {

    /* renamed from: b */
    private byte[] f23857b;

    /* renamed from: c */
    private AbstractC3905j f23858c;

    /* renamed from: d */
    private ByteBuffer f23859d;

    /* renamed from: g */
    protected String f23861g;

    /* renamed from: j */
    long f23864j;

    /* renamed from: k */
    long f23865k;

    /* renamed from: m */
    AbstractC7461e f23867m;

    /* renamed from: n */
    static final /* synthetic */ boolean f23856n = !AbstractC7231a.class.desiredAssertionStatus();

    /* renamed from: a */
    private static AbstractC7475j f23855a = AbstractC7475j.m45117a(AbstractC7231a.class);

    /* renamed from: l */
    long f23866l = -1;

    /* renamed from: e */
    private ByteBuffer f23860e = null;

    /* renamed from: i */
    boolean f23863i = true;

    /* renamed from: h */
    boolean f23862h = true;

    /* renamed from: a */
    protected abstract void mo45217a(ByteBuffer byteBuffer);

    /* renamed from: b */
    protected abstract void mo45216b(ByteBuffer byteBuffer);

    /* renamed from: d */
    protected abstract long mo45215d();

    /* renamed from: c */
    private synchronized void m45977c() {
        if (!this.f23863i) {
            try {
                AbstractC7475j jVar = f23855a;
                jVar.mo45116a("mem mapping " + mo44135h());
                this.f23859d = this.f23867m.mo45080a(this.f23864j, this.f23866l);
                this.f23863i = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: g */
    public long mo44136g() {
        return this.f23865k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7231a(String str) {
        this.f23861g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7231a(String str, byte[] bArr) {
        this.f23861g = str;
        this.f23857b = bArr;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    @AbstractC7232a
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        this.f23864j = eVar.mo45077b();
        this.f23865k = this.f23864j - byteBuffer.remaining();
        this.f23866l = j;
        this.f23867m = eVar;
        eVar.mo45081a(eVar.mo45077b() + j);
        this.f23863i = false;
        this.f23862h = false;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        int i = 8;
        int i2 = 0;
        int i3 = 16;
        if (!this.f23863i) {
            if (!m45973i()) {
                i = 16;
            }
            if (C3858bk.f11338b.equals(mo44135h())) {
                i2 = 16;
            }
            ByteBuffer allocate = ByteBuffer.allocate(i + i2);
            m45975d(allocate);
            writableByteChannel.write((ByteBuffer) allocate.rewind());
            this.f23867m.mo45079a(this.f23864j, this.f23866l, writableByteChannel);
        } else if (this.f23862h) {
            ByteBuffer allocate2 = ByteBuffer.allocate(C7466c.m45137a(mo44137f()));
            m45975d(allocate2);
            mo45216b(allocate2);
            ByteBuffer byteBuffer = this.f23860e;
            if (byteBuffer != null) {
                byteBuffer.rewind();
                while (this.f23860e.remaining() > 0) {
                    allocate2.put(this.f23860e);
                }
            }
            writableByteChannel.write((ByteBuffer) allocate2.rewind());
        } else {
            if (!m45973i()) {
                i = 16;
            }
            if (!C3858bk.f11338b.equals(mo44135h())) {
                i3 = 0;
            }
            ByteBuffer allocate3 = ByteBuffer.allocate(i + i3);
            m45975d(allocate3);
            writableByteChannel.write((ByteBuffer) allocate3.rewind());
            writableByteChannel.write((ByteBuffer) this.f23859d.position(0));
        }
    }

    /* renamed from: v */
    public final synchronized void m45972v() {
        m45977c();
        AbstractC7475j jVar = f23855a;
        jVar.mo45116a("parsing details of " + mo44135h());
        if (this.f23859d != null) {
            ByteBuffer byteBuffer = this.f23859d;
            this.f23862h = true;
            byteBuffer.rewind();
            mo45217a(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                this.f23860e = byteBuffer.slice();
            }
            this.f23859d = null;
            if (!f23856n && !m45976c(byteBuffer)) {
                throw new AssertionError();
            }
        }
    }

    /* renamed from: e */
    protected void m45974e(ByteBuffer byteBuffer) {
        this.f23860e = byteBuffer;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long j;
        int i = 0;
        if (!this.f23863i) {
            j = this.f23866l;
        } else if (this.f23862h) {
            j = mo45215d();
        } else {
            ByteBuffer byteBuffer = this.f23859d;
            j = byteBuffer != null ? byteBuffer.limit() : 0;
        }
        long j2 = j + (j >= 4294967288L ? 8 : 0) + 8 + (C3858bk.f11338b.equals(mo44135h()) ? 16 : 0);
        ByteBuffer byteBuffer2 = this.f23860e;
        if (byteBuffer2 != null) {
            i = byteBuffer2.limit();
        }
        return j2 + i;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    @AbstractC7232a
    /* renamed from: h */
    public String mo44135h() {
        return this.f23861g;
    }

    @AbstractC7232a
    /* renamed from: w */
    public byte[] mo45268w() {
        return this.f23857b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    @AbstractC7232a
    /* renamed from: e */
    public AbstractC3905j mo44138e() {
        return this.f23858c;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    @AbstractC7232a
    /* renamed from: a */
    public void mo44143a(AbstractC3905j jVar) {
        this.f23858c = jVar;
    }

    /* renamed from: x */
    public boolean m45971x() {
        return this.f23862h;
    }

    /* renamed from: c */
    private boolean m45976c(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        ByteBuffer allocate = ByteBuffer.allocate(C7466c.m45137a(mo45215d() + (this.f23860e != null ? byteBuffer2.limit() : 0)));
        mo45216b(allocate);
        ByteBuffer byteBuffer3 = this.f23860e;
        if (byteBuffer3 != null) {
            byteBuffer3.rewind();
            while (this.f23860e.remaining() > 0) {
                allocate.put(this.f23860e);
            }
        }
        byteBuffer.rewind();
        allocate.rewind();
        if (byteBuffer.remaining() != allocate.remaining()) {
            System.err.print(mo44135h() + ": remaining differs " + byteBuffer.remaining() + " vs. " + allocate.remaining());
            f23855a.mo45114c(mo44135h() + ": remaining differs " + byteBuffer.remaining() + " vs. " + allocate.remaining());
            return false;
        }
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 1;
        int limit2 = allocate.limit() - 1;
        while (limit >= position) {
            byte b = byteBuffer.get(limit);
            byte b2 = allocate.get(limit2);
            if (b != b2) {
                f23855a.mo45114c(String.format("%s: buffers differ at %d: %2X/%2X", mo44135h(), Integer.valueOf(limit), Byte.valueOf(b), Byte.valueOf(b2)));
                byte[] bArr = new byte[byteBuffer.remaining()];
                byte[] bArr2 = new byte[allocate.remaining()];
                byteBuffer.get(bArr);
                allocate.get(bArr2);
                System.err.println("original      : " + C3926e.m57289a(bArr, 4));
                System.err.println("reconstructed : " + C3926e.m57289a(bArr2, 4));
                return false;
            }
            limit--;
            limit2--;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m45973i() {
        int i = C3858bk.f11338b.equals(mo44135h()) ? 24 : 8;
        if (!this.f23863i) {
            return this.f23866l + ((long) i) < 4294967296L;
        }
        if (!this.f23862h) {
            return ((long) (this.f23859d.limit() + i)) < 4294967296L;
        }
        long d = mo45215d();
        ByteBuffer byteBuffer = this.f23860e;
        return (d + ((long) (byteBuffer != null ? byteBuffer.limit() : 0))) + ((long) i) < 4294967296L;
    }

    /* renamed from: d */
    private void m45975d(ByteBuffer byteBuffer) {
        if (m45973i()) {
            C3930i.m57260b(byteBuffer, mo44137f());
            byteBuffer.put(C3927f.m57287a(mo44135h()));
        } else {
            C3930i.m57260b(byteBuffer, 1L);
            byteBuffer.put(C3927f.m57287a(mo44135h()));
            C3930i.m57264a(byteBuffer, mo44137f());
        }
        if (C3858bk.f11338b.equals(mo44135h())) {
            byteBuffer.put(mo45268w());
        }
    }

    @AbstractC7232a
    /* renamed from: y */
    public String m45970y() {
        return C7478m.m45106a(this);
    }
}
