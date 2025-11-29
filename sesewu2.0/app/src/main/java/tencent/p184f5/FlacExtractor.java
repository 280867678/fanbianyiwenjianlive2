package tencent.p184f5;

import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import tencent.p060b9.C1048c;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.FlacFrameReader;
import tencent.p120d5.FlacSeekTableSeekMap;
import tencent.p120d5.FlacStreamMetadata;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p525q5.Metadata;
import tencent.p618t5.PictureFrame;
import tencent.p676v1.C5708a;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.f5.d */
/* loaded from: classes.dex */
public final class FlacExtractor implements Extractor {

    /* renamed from: a */
    public final byte[] f8777a = new byte[42];

    /* renamed from: b */
    public final ParsableByteArray f8778b = new ParsableByteArray(new byte[32768], 0);

    /* renamed from: c */
    public final boolean f8779c;

    /* renamed from: d */
    public final FlacFrameReader.C1488a f8780d;

    /* renamed from: e */
    public ExtractorOutput f8781e;

    /* renamed from: f */
    public TrackOutput f8782f;

    /* renamed from: g */
    public int f8783g;

    /* renamed from: h */
    public Metadata f8784h;

    /* renamed from: i */
    public FlacStreamMetadata f8785i;

    /* renamed from: j */
    public int f8786j;

    /* renamed from: k */
    public int f8787k;

    /* renamed from: l */
    public FlacBinarySearchSeeker f8788l;

    /* renamed from: m */
    public int f8789m;

    /* renamed from: n */
    public long f8790n;

    static {
        C1840a aVar = C1840a.f8772a;
    }

    public FlacExtractor(int i) {
        this.f8779c = (i & 1) == 0 ? false : true;
        this.f8780d = new FlacFrameReader.C1488a();
        this.f8783g = 0;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.f8783g = 0;
        } else {
            FlacBinarySearchSeeker cVar = this.f8788l;
            if (cVar != null) {
                cVar.m9242e(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.f8790n = j3;
        this.f8789m = 0;
        this.f8778b.m736A(0);
    }

    /* renamed from: b */
    public final void m8724b() {
        FlacStreamMetadata mVar = this.f8785i;
        int i = C6958m0.f26345a;
        this.f8782f.mo298c((this.f8790n * 1000000) / mVar.f7271e, 1, this.f8789m, 0, null);
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f8781e = iVar;
        this.f8782f = iVar.mo328q(0, 1);
        iVar.mo332g();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        C5708a.m2874q0(hVar, false);
        byte[] bArr = new byte[4];
        hVar.mo8335r(bArr, 0, 4);
        return (((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8)) | (255 & ((long) bArr[3]))) == 1716281667;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean, int] */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        byte[] bArr;
        boolean z;
        FlacStreamMetadata mVar;
        SeekMap rVar;
        long j;
        boolean z2;
        int i = this.f8783g;
        boolean z3 = true;
        ?? r4 = 0;
        if (i == 0) {
            hVar.mo8339j();
            long p = hVar.mo8336p();
            Metadata q0 = C5708a.m2874q0(hVar, !this.f8779c);
            hVar.mo8338k((int) (hVar.mo8336p() - p));
            this.f8784h = q0;
            this.f8783g = 1;
            return 0;
        } else if (i != 1) {
            int i2 = 24;
            int i3 = 4;
            int i4 = 3;
            if (i != 2) {
                int i5 = 7;
                if (i != 3) {
                    long j2 = 0;
                    if (i == 4) {
                        hVar.mo8339j();
                        byte[] bArr2 = new byte[2];
                        hVar.mo8335r(bArr2, 0, 2);
                        int i6 = (bArr2[1] & 255) | ((bArr2[0] & 255) << 8);
                        if ((i6 >> 2) == 16382) {
                            hVar.mo8339j();
                            this.f8787k = i6;
                            ExtractorOutput iVar = this.f8781e;
                            int i7 = C6958m0.f26345a;
                            long t = hVar.mo8333t();
                            long b = hVar.mo8343b();
                            Objects.requireNonNull(this.f8785i);
                            FlacStreamMetadata mVar2 = this.f8785i;
                            if (mVar2.f7277k != null) {
                                rVar = new FlacSeekTableSeekMap(mVar2, t);
                            } else if (b == -1 || mVar2.f7276j <= 0) {
                                rVar = new SeekMap.C1491b(mVar2.m9220d(), 0L);
                            } else {
                                FlacBinarySearchSeeker cVar = new FlacBinarySearchSeeker(mVar2, this.f8787k, t, b);
                                this.f8788l = cVar;
                                rVar = cVar.f7218a;
                            }
                            iVar.mo333a(rVar);
                            this.f8783g = 5;
                            return 0;
                        }
                        hVar.mo8339j();
                        throw new ParserException("First frame does not start with sync code.");
                    } else if (i == 5) {
                        Objects.requireNonNull(this.f8782f);
                        Objects.requireNonNull(this.f8785i);
                        FlacBinarySearchSeeker cVar2 = this.f8788l;
                        if (cVar2 != null && cVar2.m9245b()) {
                            return this.f8788l.m9246a(hVar, qVar);
                        }
                        if (this.f8790n == -1) {
                            FlacStreamMetadata mVar3 = this.f8785i;
                            hVar.mo8339j();
                            hVar.mo8334s(1);
                            byte[] bArr3 = new byte[1];
                            hVar.mo8335r(bArr3, 0, 1);
                            Object[] objArr = (bArr3[0] & 1) == 1 ? 1 : null;
                            hVar.mo8334s(2);
                            if (objArr == null) {
                                i5 = 6;
                            }
                            ParsableByteArray b0Var = new ParsableByteArray(i5);
                            b0Var.m733D(C5708a.m2872r0(hVar, b0Var.f26283a, 0, i5));
                            hVar.mo8339j();
                            try {
                                long z4 = b0Var.m705z();
                                if (objArr == null) {
                                    z4 *= mVar3.f7268b;
                                }
                                j2 = z4;
                            } catch (NumberFormatException unused) {
                                z3 = false;
                            }
                            if (z3) {
                                this.f8790n = j2;
                                return 0;
                            }
                            throw new ParserException();
                        }
                        ParsableByteArray b0Var2 = this.f8778b;
                        int i8 = b0Var2.f26285c;
                        if (i8 < 32768) {
                            int c = hVar.mo225c(b0Var2.f26283a, i8, 32768 - i8);
                            if (c != -1) {
                                z3 = false;
                            }
                            if (!z3) {
                                this.f8778b.m733D(i8 + c);
                            } else if (this.f8778b.m730a() == 0) {
                                m8724b();
                                return -1;
                            }
                        } else {
                            z3 = false;
                        }
                        ParsableByteArray b0Var3 = this.f8778b;
                        int i9 = b0Var3.f26284b;
                        int i10 = this.f8789m;
                        int i11 = this.f8786j;
                        if (i10 < i11) {
                            b0Var3.m731F(Math.min(i11 - i10, b0Var3.m730a()));
                        }
                        ParsableByteArray b0Var4 = this.f8778b;
                        Objects.requireNonNull(this.f8785i);
                        int i12 = b0Var4.f26284b;
                        while (true) {
                            if (i12 <= b0Var4.f26285c - 16) {
                                b0Var4.m732E(i12);
                                if (FlacFrameReader.m9226b(b0Var4, this.f8785i, this.f8787k, this.f8780d)) {
                                    b0Var4.m732E(i12);
                                    j = this.f8780d.f7264a;
                                    break;
                                }
                                i12++;
                            } else {
                                if (z3) {
                                    while (true) {
                                        int i13 = b0Var4.f26285c;
                                        if (i12 > i13 - this.f8786j) {
                                            b0Var4.m732E(i13);
                                            break;
                                        }
                                        b0Var4.m732E(i12);
                                        try {
                                            z2 = FlacFrameReader.m9226b(b0Var4, this.f8785i, this.f8787k, this.f8780d);
                                        } catch (IndexOutOfBoundsException unused2) {
                                            z2 = false;
                                        }
                                        if (b0Var4.f26284b > b0Var4.f26285c) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            b0Var4.m732E(i12);
                                            j = this.f8780d.f7264a;
                                            break;
                                        }
                                        i12++;
                                    }
                                } else {
                                    b0Var4.m732E(i12);
                                }
                                j = -1;
                            }
                        }
                        ParsableByteArray b0Var5 = this.f8778b;
                        int i14 = b0Var5.f26284b - i9;
                        b0Var5.m732E(i9);
                        this.f8782f.m9212a(this.f8778b, i14);
                        this.f8789m += i14;
                        if (j != -1) {
                            m8724b();
                            this.f8789m = 0;
                            this.f8790n = j;
                        }
                        if (this.f8778b.m730a() >= 16) {
                            return 0;
                        }
                        int a = this.f8778b.m730a();
                        ParsableByteArray b0Var6 = this.f8778b;
                        byte[] bArr4 = b0Var6.f26283a;
                        System.arraycopy(bArr4, b0Var6.f26284b, bArr4, 0, a);
                        this.f8778b.m732E(0);
                        this.f8778b.m733D(a);
                        return 0;
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    FlacStreamMetadata mVar4 = this.f8785i;
                    boolean z5 = false;
                    while (!z5) {
                        hVar.mo8339j();
                        ParsableBitArray a0Var = new ParsableBitArray(new byte[i3]);
                        byte[] bArr5 = a0Var.f26278a;
                        int i15 = r4 == true ? 1 : 0;
                        int i16 = r4 == true ? 1 : 0;
                        hVar.mo8335r(bArr5, i15, i3);
                        boolean f = a0Var.m746f();
                        int g = a0Var.m745g(i5);
                        int g2 = a0Var.m745g(i2) + i3;
                        if (g == 0) {
                            byte[] bArr6 = new byte[38];
                            hVar.readFully(bArr6, r4, 38);
                            mVar4 = new FlacStreamMetadata(bArr6, i3);
                        } else if (mVar4 == null) {
                            throw new IllegalArgumentException();
                        } else if (g == i4) {
                            ParsableByteArray b0Var7 = new ParsableByteArray(g2);
                            hVar.readFully(b0Var7.f26283a, r4, g2);
                            mVar4 = mVar4.m9222b(C5708a.m2866u0(b0Var7));
                        } else {
                            if (g == i3) {
                                ParsableByteArray b0Var8 = new ParsableByteArray(g2);
                                hVar.readFully(b0Var8.f26283a, r4, g2);
                                b0Var8.m731F(i3);
                                mVar = new FlacStreamMetadata(mVar4.f7267a, mVar4.f7268b, mVar4.f7269c, mVar4.f7270d, mVar4.f7271e, mVar4.f7273g, mVar4.f7274h, mVar4.f7276j, mVar4.f7277k, mVar4.m9218f(FlacStreamMetadata.m9223a(Arrays.asList(C5708a.m2864v0(b0Var8, r4, r4).f7305a), Collections.emptyList())));
                                z = f;
                            } else if (g == 6) {
                                ParsableByteArray b0Var9 = new ParsableByteArray(g2);
                                hVar.readFully(b0Var9.f26283a, r4, g2);
                                b0Var9.m731F(4);
                                int f2 = b0Var9.m725f();
                                String r = b0Var9.m713r(b0Var9.m725f(), C1048c.f5974a);
                                String q = b0Var9.m714q(b0Var9.m725f());
                                int f3 = b0Var9.m725f();
                                int f4 = b0Var9.m725f();
                                int f5 = b0Var9.m725f();
                                int f6 = b0Var9.m725f();
                                int f7 = b0Var9.m725f();
                                byte[] bArr7 = new byte[f7];
                                System.arraycopy(b0Var9.f26283a, b0Var9.f26284b, bArr7, r4, f7);
                                b0Var9.f26284b += f7;
                                z = f;
                                mVar = new FlacStreamMetadata(mVar4.f7267a, mVar4.f7268b, mVar4.f7269c, mVar4.f7270d, mVar4.f7271e, mVar4.f7273g, mVar4.f7274h, mVar4.f7276j, mVar4.f7277k, mVar4.m9218f(FlacStreamMetadata.m9223a(Collections.emptyList(), Collections.singletonList(new PictureFrame(f2, r, q, f3, f4, f5, f6, bArr7)))));
                            } else {
                                z = f;
                                hVar.mo8338k(g2);
                                int i17 = C6958m0.f26345a;
                                this.f8785i = mVar4;
                                z5 = z;
                                r4 = 0;
                                i2 = 24;
                                i3 = 4;
                                i4 = 3;
                                i5 = 7;
                            }
                            mVar4 = mVar;
                            int i172 = C6958m0.f26345a;
                            this.f8785i = mVar4;
                            z5 = z;
                            r4 = 0;
                            i2 = 24;
                            i3 = 4;
                            i4 = 3;
                            i5 = 7;
                        }
                        z = f;
                        int i1722 = C6958m0.f26345a;
                        this.f8785i = mVar4;
                        z5 = z;
                        r4 = 0;
                        i2 = 24;
                        i3 = 4;
                        i4 = 3;
                        i5 = 7;
                    }
                    Objects.requireNonNull(this.f8785i);
                    this.f8786j = Math.max(this.f8785i.f7269c, 6);
                    TrackOutput tVar = this.f8782f;
                    int i18 = C6958m0.f26345a;
                    tVar.mo297d(this.f8785i.m9219e(this.f8777a, this.f8784h));
                    this.f8783g = 4;
                    return 0;
                }
            } else {
                hVar.readFully(new byte[4], 0, 4);
                if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) == 1716281667) {
                    this.f8783g = 3;
                    return 0;
                }
                throw new ParserException("Failed to read FLAC stream marker.");
            }
        } else {
            byte[] bArr8 = this.f8777a;
            hVar.mo8335r(bArr8, 0, bArr8.length);
            hVar.mo8339j();
            this.f8783g = 2;
            return 0;
        }
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
