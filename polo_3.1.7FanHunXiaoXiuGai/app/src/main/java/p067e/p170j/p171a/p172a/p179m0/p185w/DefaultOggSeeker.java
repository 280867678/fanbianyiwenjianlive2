package p067e.p170j.p171a.p172a.p179m0.p185w;

import java.io.EOFException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.m0.w.b */
/* loaded from: classes.dex */
public final class DefaultOggSeeker implements OggSeeker {

    /* renamed from: a */
    public final OggPageHeader f14385a = new OggPageHeader();

    /* renamed from: b */
    public final long f14386b;

    /* renamed from: c */
    public final long f14387c;

    /* renamed from: d */
    public final StreamReader f14388d;

    /* renamed from: e */
    public int f14389e;

    /* renamed from: f */
    public long f14390f;

    /* renamed from: g */
    public long f14391g;

    /* renamed from: h */
    public long f14392h;

    /* renamed from: i */
    public long f14393i;

    /* renamed from: j */
    public long f14394j;

    /* renamed from: k */
    public long f14395k;

    /* renamed from: l */
    public long f14396l;

    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: e.j.a.a.m0.w.b$b */
    /* loaded from: classes.dex */
    public class C4443b implements SeekMap {
        public C4443b() {
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public SeekMap.C4409a mo7801b(long j) {
            if (j == 0) {
                return new SeekMap.C4409a(new SeekPoint(0L, DefaultOggSeeker.this.f14386b));
            }
            long b = DefaultOggSeeker.this.f14388d.m8009b(j);
            DefaultOggSeeker bVar = DefaultOggSeeker.this;
            return new SeekMap.C4409a(new SeekPoint(j, bVar.m8044a(bVar.f14386b, b, 30000L)));
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public boolean mo7802b() {
            return true;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: c */
        public long mo7800c() {
            return DefaultOggSeeker.this.f14388d.m8014a(DefaultOggSeeker.this.f14390f);
        }
    }

    public DefaultOggSeeker(long j, long j2, StreamReader iVar, long j3, long j4, boolean z) {
        Assertions.m6343a(j >= 0 && j2 > j);
        this.f14388d = iVar;
        this.f14386b = j;
        this.f14387c = j2;
        if (j3 == j2 - j || z) {
            this.f14390f = j4;
            this.f14389e = 3;
            return;
        }
        this.f14389e = 0;
    }

    /* renamed from: b */
    public long m8038b(ExtractorInput hVar) throws IOException, InterruptedException {
        m8036c(hVar);
        this.f14385a.m8019a();
        while ((this.f14385a.f14415b & 4) != 4 && hVar.getPosition() < this.f14387c) {
            this.f14385a.m8018a(hVar, false);
            OggPageHeader fVar = this.f14385a;
            hVar.mo8289c(fVar.f14418e + fVar.f14419f);
        }
        return this.f14385a.f14416c;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
    /* renamed from: c */
    public long mo8006c(long j) {
        int i = this.f14389e;
        Assertions.m6343a(i == 3 || i == 2);
        long j2 = 0;
        if (j != 0) {
            j2 = this.f14388d.m8009b(j);
        }
        this.f14392h = j2;
        this.f14389e = 2;
        m8045a();
        return this.f14392h;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
    /* renamed from: d */
    public C4443b mo8005d() {
        if (this.f14390f != 0) {
            return new C4443b();
        }
        return null;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
    /* renamed from: a */
    public long mo8007a(ExtractorInput hVar) throws IOException, InterruptedException {
        int i = this.f14389e;
        if (i == 0) {
            this.f14391g = hVar.getPosition();
            this.f14389e = 1;
            long j = this.f14387c - 65307;
            if (j > this.f14391g) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j2 = this.f14392h;
                long j3 = 0;
                if (j2 != 0) {
                    long a = m8043a(j2, hVar);
                    if (a >= 0) {
                        return a;
                    }
                    j3 = m8041a(hVar, this.f14392h, -(a + 2));
                }
                this.f14389e = 3;
                return -(j3 + 2);
            } else if (i == 3) {
                return -1L;
            } else {
                throw new IllegalStateException();
            }
        }
        this.f14390f = m8038b(hVar);
        this.f14389e = 3;
        return this.f14391g;
    }

    /* renamed from: c */
    public void m8036c(ExtractorInput hVar) throws IOException, InterruptedException {
        if (!m8042a(hVar, this.f14387c)) {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    public void m8045a() {
        this.f14393i = this.f14386b;
        this.f14394j = this.f14387c;
        this.f14395k = 0L;
        this.f14396l = this.f14390f;
    }

    /* renamed from: a */
    public long m8043a(long j, ExtractorInput hVar) throws IOException, InterruptedException {
        long j2 = 2;
        if (this.f14393i == this.f14394j) {
            return -(this.f14395k + 2);
        }
        long position = hVar.getPosition();
        if (!m8042a(hVar, this.f14394j)) {
            long j3 = this.f14393i;
            if (j3 != position) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f14385a.m8018a(hVar, false);
        hVar.mo8290c();
        OggPageHeader fVar = this.f14385a;
        long j4 = j - fVar.f14416c;
        int i = fVar.f14418e + fVar.f14419f;
        if (j4 < 0 || j4 > 72000) {
            if (j4 < 0) {
                this.f14394j = position;
                this.f14396l = this.f14385a.f14416c;
            } else {
                long j5 = i;
                this.f14393i = hVar.getPosition() + j5;
                this.f14395k = this.f14385a.f14416c;
                if ((this.f14394j - this.f14393i) + j5 < 100000) {
                    hVar.mo8289c(i);
                    return -(this.f14395k + 2);
                }
            }
            long j6 = this.f14394j;
            long j7 = this.f14393i;
            if (j6 - j7 < 100000) {
                this.f14394j = j7;
                return j7;
            }
            long j8 = i;
            if (j4 > 0) {
                j2 = 1;
            }
            long j9 = j8 * j2;
            long j10 = this.f14394j;
            long j11 = this.f14393i;
            return Math.min(Math.max((hVar.getPosition() - j9) + ((j4 * (j10 - j11)) / (this.f14396l - this.f14395k)), j11), this.f14394j - 1);
        }
        hVar.mo8289c(i);
        return -(this.f14385a.f14416c + 2);
    }

    /* renamed from: a */
    public final long m8044a(long j, long j2, long j3) {
        long j4 = this.f14387c;
        long j5 = this.f14386b;
        long j6 = j + (((j2 * (j4 - j5)) / this.f14390f) - j3);
        if (j6 < j5) {
            j6 = j5;
        }
        long j7 = this.f14387c;
        return j6 >= j7 ? j7 - 1 : j6;
    }

    /* renamed from: a */
    public boolean m8042a(ExtractorInput hVar, long j) throws IOException, InterruptedException {
        int i;
        long min = Math.min(j + 3, this.f14387c);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int i2 = 0;
            if (hVar.getPosition() + length > min) {
                int position = (int) (min - hVar.getPosition());
                if (position < 4) {
                    return false;
                }
                length = position;
            }
            hVar.mo8291b(bArr, 0, length, false);
            while (true) {
                i = length - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        hVar.mo8289c(i2);
                        return true;
                    }
                    i2++;
                }
            }
            hVar.mo8289c(i);
        }
    }

    /* renamed from: a */
    public long m8041a(ExtractorInput hVar, long j, long j2) throws IOException, InterruptedException {
        this.f14385a.m8018a(hVar, false);
        while (true) {
            OggPageHeader fVar = this.f14385a;
            if (fVar.f14416c < j) {
                hVar.mo8289c(fVar.f14418e + fVar.f14419f);
                OggPageHeader fVar2 = this.f14385a;
                j2 = fVar2.f14416c;
                fVar2.m8018a(hVar, false);
            } else {
                hVar.mo8290c();
                return j2;
            }
        }
    }
}
