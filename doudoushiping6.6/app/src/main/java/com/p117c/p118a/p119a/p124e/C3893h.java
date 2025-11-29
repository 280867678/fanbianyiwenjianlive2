package com.p117c.p118a.p119a.p124e;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.c.a.a.e.h */
/* loaded from: classes2.dex */
public final class C3893h extends AbstractC3883a implements AbstractC3905j {

    /* renamed from: b */
    public static final String f11475b = "mp4v";

    /* renamed from: c */
    public static final String f11476c = "s263";

    /* renamed from: d */
    public static final String f11477d = "avc1";

    /* renamed from: e */
    public static final String f11478e = "avc3";

    /* renamed from: f */
    public static final String f11479f = "drmi";

    /* renamed from: g */
    public static final String f11480g = "hvc1";

    /* renamed from: h */
    public static final String f11481h = "hev1";

    /* renamed from: i */
    public static final String f11482i = "encv";

    /* renamed from: j */
    static final /* synthetic */ boolean f11483j = !C3893h.class.desiredAssertionStatus();

    /* renamed from: A */
    private long[] f11484A;

    /* renamed from: k */
    private int f11485k;

    /* renamed from: l */
    private int f11486l;

    /* renamed from: m */
    private double f11487m;

    /* renamed from: n */
    private double f11488n;

    /* renamed from: x */
    private int f11489x;

    /* renamed from: y */
    private String f11490y;

    /* renamed from: z */
    private int f11491z;

    public C3893h() {
        super(f11477d);
        this.f11487m = 72.0d;
        this.f11488n = 72.0d;
        this.f11489x = 1;
        this.f11490y = "";
        this.f11491z = 24;
        this.f11484A = new long[3];
    }

    public C3893h(String str) {
        super(str);
        this.f11487m = 72.0d;
        this.f11488n = 72.0d;
        this.f11489x = 1;
        this.f11490y = "";
        this.f11491z = 24;
        this.f11484A = new long[3];
    }

    /* renamed from: a */
    public void m57407a(String str) {
        this.f24385p = str;
    }

    /* renamed from: b */
    public int m57406b() {
        return this.f11485k;
    }

    /* renamed from: b */
    public void m57404b(int i) {
        this.f11485k = i;
    }

    /* renamed from: d */
    public int m57401d() {
        return this.f11486l;
    }

    /* renamed from: c */
    public void m57402c(int i) {
        this.f11486l = i;
    }

    /* renamed from: i */
    public double m57398i() {
        return this.f11487m;
    }

    /* renamed from: a */
    public void m57408a(double d) {
        this.f11487m = d;
    }

    /* renamed from: j */
    public double m57397j() {
        return this.f11488n;
    }

    /* renamed from: b */
    public void m57405b(double d) {
        this.f11488n = d;
    }

    /* renamed from: k */
    public int m57396k() {
        return this.f11489x;
    }

    /* renamed from: d */
    public void m57400d(int i) {
        this.f11489x = i;
    }

    /* renamed from: l */
    public String m57395l() {
        return this.f11490y;
    }

    /* renamed from: b */
    public void m57403b(String str) {
        this.f11490y = str;
    }

    /* renamed from: m */
    public int m57394m() {
        return this.f11491z;
    }

    /* renamed from: e */
    public void m57399e(int i) {
        this.f11491z = i;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(final AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        final long b = eVar.mo45077b() + j;
        ByteBuffer allocate = ByteBuffer.allocate(78);
        eVar.mo45078a(allocate);
        allocate.position(6);
        this.f11418a = C3928g.m57278d(allocate);
        long d = C3928g.m57278d(allocate);
        if (f11483j || 0 == d) {
            long d2 = C3928g.m57278d(allocate);
            if (f11483j || 0 == d2) {
                this.f11484A[0] = C3928g.m57280b(allocate);
                this.f11484A[1] = C3928g.m57280b(allocate);
                this.f11484A[2] = C3928g.m57280b(allocate);
                this.f11485k = C3928g.m57278d(allocate);
                this.f11486l = C3928g.m57278d(allocate);
                this.f11487m = C3928g.m57273i(allocate);
                this.f11488n = C3928g.m57273i(allocate);
                long b2 = C3928g.m57280b(allocate);
                if (f11483j || 0 == b2) {
                    this.f11489x = C3928g.m57278d(allocate);
                    int f = C3928g.m57276f(allocate);
                    if (f > 31) {
                        f = 31;
                    }
                    byte[] bArr = new byte[f];
                    allocate.get(bArr);
                    this.f11490y = C3933l.m57247a(bArr);
                    if (f < 31) {
                        allocate.get(new byte[31 - f]);
                    }
                    this.f11491z = C3928g.m57278d(allocate);
                    long d3 = C3928g.m57278d(allocate);
                    if (f11483j || 65535 == d3) {
                        mo45224a(new AbstractC7461e() { // from class: com.c.a.a.e.h.1
                            @Override // com.googlecode.mp4parser.AbstractC7461e
                            /* renamed from: a */
                            public int mo45078a(ByteBuffer byteBuffer2) throws IOException {
                                if (b == eVar.mo45077b()) {
                                    return -1;
                                }
                                if (byteBuffer2.remaining() <= b - eVar.mo45077b()) {
                                    return eVar.mo45078a(byteBuffer2);
                                }
                                ByteBuffer allocate2 = ByteBuffer.allocate(C7466c.m45137a(b - eVar.mo45077b()));
                                eVar.mo45078a(allocate2);
                                byteBuffer2.put((ByteBuffer) allocate2.rewind());
                                return allocate2.capacity();
                            }

                            @Override // com.googlecode.mp4parser.AbstractC7461e
                            /* renamed from: a */
                            public long mo45082a() throws IOException {
                                return b;
                            }

                            @Override // com.googlecode.mp4parser.AbstractC7461e
                            /* renamed from: b */
                            public long mo45077b() throws IOException {
                                return eVar.mo45077b();
                            }

                            @Override // com.googlecode.mp4parser.AbstractC7461e
                            /* renamed from: a */
                            public void mo45081a(long j2) throws IOException {
                                eVar.mo45081a(j2);
                            }

                            @Override // com.googlecode.mp4parser.AbstractC7461e
                            /* renamed from: a */
                            public long mo45079a(long j2, long j3, WritableByteChannel writableByteChannel) throws IOException {
                                return eVar.mo45079a(j2, j3, writableByteChannel);
                            }

                            @Override // com.googlecode.mp4parser.AbstractC7461e
                            /* renamed from: a */
                            public ByteBuffer mo45080a(long j2, long j3) throws IOException {
                                return eVar.mo45080a(j2, j3);
                            }

                            @Override // com.googlecode.mp4parser.AbstractC7461e, java.io.Closeable, java.lang.AutoCloseable
                            public void close() throws IOException {
                                eVar.close();
                            }
                        }, j - 78, cVar);
                        return;
                    }
                    throw new AssertionError();
                }
                throw new AssertionError("reserved byte not 0");
            }
            throw new AssertionError("reserved byte not 0");
        }
        throw new AssertionError("reserved byte not 0");
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f11418a);
        C3930i.m57261b(allocate, 0);
        C3930i.m57261b(allocate, 0);
        C3930i.m57260b(allocate, this.f11484A[0]);
        C3930i.m57260b(allocate, this.f11484A[1]);
        C3930i.m57260b(allocate, this.f11484A[2]);
        C3930i.m57261b(allocate, m57406b());
        C3930i.m57261b(allocate, m57401d());
        C3930i.m57266a(allocate, m57398i());
        C3930i.m57266a(allocate, m57397j());
        C3930i.m57260b(allocate, 0L);
        C3930i.m57261b(allocate, m57396k());
        C3930i.m57254d(allocate, C3933l.m57246b(m57395l()));
        allocate.put(C3933l.m57248a(m57395l()));
        int b = C3933l.m57246b(m57395l());
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        C3930i.m57261b(allocate, m57394m());
        C3930i.m57261b(allocate, 65535);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 78;
        return u + ((this.f24386q || 8 + u >= 4294967296L) ? 16 : 8);
    }
}
