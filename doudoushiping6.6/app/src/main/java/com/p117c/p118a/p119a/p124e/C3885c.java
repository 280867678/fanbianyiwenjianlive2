package com.p117c.p118a.p119a.p124e;

import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.c.a.a.e.c */
/* loaded from: classes2.dex */
public final class C3885c extends AbstractC3883a {

    /* renamed from: b */
    public static final String f11425b = "samr";

    /* renamed from: c */
    public static final String f11426c = "sawb";

    /* renamed from: d */
    public static final String f11427d = "mp4a";

    /* renamed from: e */
    public static final String f11428e = "drms";

    /* renamed from: f */
    public static final String f11429f = "alac";

    /* renamed from: g */
    public static final String f11430g = "owma";

    /* renamed from: h */
    public static final String f11431h = "ac-3";

    /* renamed from: i */
    public static final String f11432i = "ec-3";

    /* renamed from: j */
    public static final String f11433j = "mlpa";

    /* renamed from: k */
    public static final String f11434k = "dtsl";

    /* renamed from: l */
    public static final String f11435l = "dtsh";

    /* renamed from: m */
    public static final String f11436m = "dtse";

    /* renamed from: n */
    public static final String f11437n = "enca";

    /* renamed from: A */
    private int f11438A;

    /* renamed from: B */
    private int f11439B;

    /* renamed from: C */
    private int f11440C;

    /* renamed from: D */
    private long f11441D;

    /* renamed from: E */
    private long f11442E;

    /* renamed from: F */
    private long f11443F;

    /* renamed from: G */
    private long f11444G;

    /* renamed from: H */
    private int f11445H;

    /* renamed from: I */
    private long f11446I;

    /* renamed from: J */
    private byte[] f11447J;

    /* renamed from: x */
    private int f11448x;

    /* renamed from: y */
    private int f11449y;

    /* renamed from: z */
    private long f11450z;

    public C3885c(String str) {
        super(str);
    }

    /* renamed from: a */
    public void m57465a(String str) {
        this.f24385p = str;
    }

    /* renamed from: b */
    public int m57463b() {
        return this.f11448x;
    }

    /* renamed from: d */
    public int m57458d() {
        return this.f11449y;
    }

    /* renamed from: i */
    public long m57450i() {
        return this.f11450z;
    }

    /* renamed from: j */
    public int m57449j() {
        return this.f11438A;
    }

    /* renamed from: k */
    public int m57448k() {
        return this.f11439B;
    }

    /* renamed from: l */
    public int m57447l() {
        return this.f11440C;
    }

    /* renamed from: m */
    public long m57446m() {
        return this.f11441D;
    }

    /* renamed from: n */
    public long m57445n() {
        return this.f11442E;
    }

    /* renamed from: o */
    public long m57444o() {
        return this.f11443F;
    }

    /* renamed from: p */
    public long m57443p() {
        return this.f11444G;
    }

    /* renamed from: q */
    public byte[] m57442q() {
        return this.f11447J;
    }

    /* renamed from: r */
    public int m57441r() {
        return this.f11445H;
    }

    /* renamed from: s */
    public long m57440s() {
        return this.f11446I;
    }

    /* renamed from: b */
    public void m57462b(int i) {
        this.f11448x = i;
    }

    /* renamed from: c */
    public void m57460c(int i) {
        this.f11449y = i;
    }

    /* renamed from: a */
    public void m57466a(long j) {
        this.f11450z = j;
    }

    /* renamed from: d */
    public void m57457d(int i) {
        this.f11438A = i;
    }

    /* renamed from: e */
    public void m57455e(int i) {
        this.f11439B = i;
    }

    /* renamed from: f */
    public void m57453f(int i) {
        this.f11440C = i;
    }

    /* renamed from: b */
    public void m57461b(long j) {
        this.f11441D = j;
    }

    /* renamed from: c */
    public void m57459c(long j) {
        this.f11442E = j;
    }

    /* renamed from: d */
    public void m57456d(long j) {
        this.f11443F = j;
    }

    /* renamed from: e */
    public void m57454e(long j) {
        this.f11444G = j;
    }

    /* renamed from: g */
    public void m57451g(int i) {
        this.f11445H = i;
    }

    /* renamed from: f */
    public void m57452f(long j) {
        this.f11446I = j;
    }

    /* renamed from: a */
    public void m57464a(byte[] bArr) {
        this.f11447J = bArr;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(28);
        eVar.mo45078a(allocate);
        allocate.position(6);
        this.f11418a = C3928g.m57278d(allocate);
        this.f11438A = C3928g.m57278d(allocate);
        this.f11445H = C3928g.m57278d(allocate);
        this.f11446I = C3928g.m57280b(allocate);
        this.f11448x = C3928g.m57278d(allocate);
        this.f11449y = C3928g.m57278d(allocate);
        this.f11439B = C3928g.m57278d(allocate);
        this.f11440C = C3928g.m57278d(allocate);
        this.f11450z = C3928g.m57280b(allocate);
        int i = 16;
        if (!this.f24385p.equals(f11433j)) {
            this.f11450z >>>= 16;
        }
        if (this.f11438A == 1) {
            ByteBuffer allocate2 = ByteBuffer.allocate(16);
            eVar.mo45078a(allocate2);
            allocate2.rewind();
            this.f11441D = C3928g.m57280b(allocate2);
            this.f11442E = C3928g.m57280b(allocate2);
            this.f11443F = C3928g.m57280b(allocate2);
            this.f11444G = C3928g.m57280b(allocate2);
        }
        int i2 = 36;
        if (this.f11438A == 2) {
            ByteBuffer allocate3 = ByteBuffer.allocate(36);
            eVar.mo45078a(allocate3);
            allocate3.rewind();
            this.f11441D = C3928g.m57280b(allocate3);
            this.f11442E = C3928g.m57280b(allocate3);
            this.f11443F = C3928g.m57280b(allocate3);
            this.f11444G = C3928g.m57280b(allocate3);
            this.f11447J = new byte[20];
            allocate3.get(this.f11447J);
        }
        if (f11430g.equals(this.f24385p)) {
            System.err.println(f11430g);
            long j2 = j - 28;
            if (this.f11438A != 1) {
                i = 0;
            }
            long j3 = j2 - i;
            if (this.f11438A != 2) {
                i2 = 0;
            }
            final long j4 = j3 - i2;
            final ByteBuffer allocate4 = ByteBuffer.allocate(C7466c.m45137a(j4));
            eVar.mo45078a(allocate4);
            mo45225a(new AbstractC3879d() { // from class: com.c.a.a.e.c.1

                /* renamed from: a */
                static final /* synthetic */ boolean f11451a = !C3885c.class.desiredAssertionStatus();

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: g */
                public long mo44136g() {
                    return 0L;
                }

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: h */
                public String mo44135h() {
                    return InternalFrame.f19601a;
                }

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: e */
                public AbstractC3905j mo44138e() {
                    return C3885c.this;
                }

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: a */
                public void mo44143a(AbstractC3905j jVar) {
                    if (!f11451a && jVar != C3885c.this) {
                        throw new AssertionError("you cannot diswown this special box");
                    }
                }

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: f */
                public long mo44137f() {
                    return j4;
                }

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: a */
                public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
                    allocate4.rewind();
                    writableByteChannel.write(allocate4);
                }

                @Override // com.p117c.p118a.p119a.AbstractC3879d
                /* renamed from: a */
                public void mo44142a(AbstractC7461e eVar2, ByteBuffer byteBuffer2, long j5, AbstractC3924c cVar2) throws IOException {
                    throw new RuntimeException("NotImplemented");
                }
            });
            return;
        }
        long j5 = j - 28;
        if (this.f11438A != 1) {
            i = 0;
        }
        long j6 = j5 - i;
        if (this.f11438A != 2) {
            i2 = 0;
        }
        mo45224a(eVar, j6 - i2, cVar);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        int i = 0;
        int i2 = (this.f11438A == 1 ? 16 : 0) + 28;
        if (this.f11438A == 2) {
            i = 36;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i2 + i);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f11418a);
        C3930i.m57261b(allocate, this.f11438A);
        C3930i.m57261b(allocate, this.f11445H);
        C3930i.m57260b(allocate, this.f11446I);
        C3930i.m57261b(allocate, this.f11448x);
        C3930i.m57261b(allocate, this.f11449y);
        C3930i.m57261b(allocate, this.f11439B);
        C3930i.m57261b(allocate, this.f11440C);
        if (this.f24385p.equals(f11433j)) {
            C3930i.m57260b(allocate, m57450i());
        } else {
            C3930i.m57260b(allocate, m57450i() << 16);
        }
        if (this.f11438A == 1) {
            C3930i.m57260b(allocate, this.f11441D);
            C3930i.m57260b(allocate, this.f11442E);
            C3930i.m57260b(allocate, this.f11443F);
            C3930i.m57260b(allocate, this.f11444G);
        }
        if (this.f11438A == 2) {
            C3930i.m57260b(allocate, this.f11441D);
            C3930i.m57260b(allocate, this.f11442E);
            C3930i.m57260b(allocate, this.f11443F);
            C3930i.m57260b(allocate, this.f11444G);
            allocate.put(this.f11447J);
        }
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        int i = 16;
        int i2 = 0;
        int i3 = (this.f11438A == 1 ? 16 : 0) + 28;
        if (this.f11438A == 2) {
            i2 = 36;
        }
        long u = i3 + i2 + m45219u();
        if (!this.f24386q && 8 + u < 4294967296L) {
            i = 8;
        }
        return u + i;
    }

    @Override // com.googlecode.mp4parser.C7441d
    public String toString() {
        return "AudioSampleEntry{bytesPerSample=" + this.f11444G + ", bytesPerFrame=" + this.f11443F + ", bytesPerPacket=" + this.f11442E + ", samplesPerPacket=" + this.f11441D + ", packetSize=" + this.f11440C + ", compressionId=" + this.f11439B + ", soundVersion=" + this.f11438A + ", sampleRate=" + this.f11450z + ", sampleSize=" + this.f11449y + ", channelCount=" + this.f11448x + ", boxes=" + mo45220c() + '}';
    }
}
