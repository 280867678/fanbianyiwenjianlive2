package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.b.a */
/* loaded from: classes.dex */
final class DefaultOggSeeker implements OggSeeker {

    /* renamed from: a */
    public static final int f13854a = 72000;

    /* renamed from: b */
    public static final int f13855b = 100000;

    /* renamed from: c */
    private static final int f13856c = 30000;

    /* renamed from: d */
    private static final int f13857d = 0;

    /* renamed from: e */
    private static final int f13858e = 1;

    /* renamed from: f */
    private static final int f13859f = 2;

    /* renamed from: g */
    private static final int f13860g = 3;

    /* renamed from: h */
    private final OggPageHeader f13861h = new OggPageHeader();

    /* renamed from: i */
    private final long f13862i;

    /* renamed from: j */
    private final long f13863j;

    /* renamed from: k */
    private final StreamReader f13864k;

    /* renamed from: l */
    private int f13865l;

    /* renamed from: m */
    private long f13866m;

    /* renamed from: n */
    private long f13867n;

    /* renamed from: o */
    private long f13868o;

    /* renamed from: p */
    private long f13869p;

    /* renamed from: q */
    private long f13870q;

    /* renamed from: r */
    private long f13871r;

    /* renamed from: s */
    private long f13872s;

    public DefaultOggSeeker(long j, long j2, StreamReader hVar, int i, long j3) {
        Assertions.m20402a(j >= 0 && j2 > j);
        this.f13864k = hVar;
        this.f13862i = j;
        this.f13863j = j2;
        if (i == j2 - j) {
            this.f13866m = j3;
            this.f13865l = 3;
            return;
        }
        this.f13865l = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
    /* renamed from: a */
    public long mo23190a(ExtractorInput fVar) throws IOException, InterruptedException {
        switch (this.f13865l) {
            case 0:
                this.f13867n = fVar.mo23128c();
                this.f13865l = 1;
                long j = this.f13863j - 65307;
                if (j > this.f13867n) {
                    return j;
                }
                break;
            case 1:
                break;
            case 2:
                long j2 = this.f13868o;
                long j3 = 0;
                if (j2 != 0) {
                    long a = m23227a(j2, fVar);
                    if (a >= 0) {
                        return a;
                    }
                    j3 = m23223a(fVar, this.f13868o, -(a + 2));
                }
                this.f13865l = 3;
                return -(j3 + 2);
            case 3:
                return -1L;
            default:
                throw new IllegalStateException();
        }
        this.f13866m = m23218c(fVar);
        this.f13865l = 3;
        return this.f13867n;
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
    /* renamed from: a */
    public long mo23191a(long j) {
        int i = this.f13865l;
        Assertions.m20402a(i == 3 || i == 2);
        long j2 = 0;
        if (j != 0) {
            j2 = this.f13864k.m23193b(j);
        }
        this.f13868o = j2;
        this.f13865l = 2;
        m23222b();
        return this.f13868o;
    }

    /* renamed from: a */
    public C2143a mo23189c() {
        if (this.f13866m != 0) {
            return new C2143a();
        }
        return null;
    }

    /* renamed from: b */
    public void m23222b() {
        this.f13869p = this.f13862i;
        this.f13870q = this.f13863j;
        this.f13871r = 0L;
        this.f13872s = this.f13866m;
    }

    /* renamed from: a */
    public long m23227a(long j, ExtractorInput fVar) throws IOException, InterruptedException {
        long j2 = 2;
        if (this.f13869p == this.f13870q) {
            return -(this.f13871r + 2);
        }
        long c = fVar.mo23128c();
        if (!m23224a(fVar, this.f13870q)) {
            long j3 = this.f13869p;
            if (j3 != c) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f13861h.m23202a(fVar, false);
        fVar.mo23139a();
        long j4 = j - this.f13861h.f13903g;
        int i = this.f13861h.f13908l + this.f13861h.f13909m;
        int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        if (i2 < 0 || j4 > 72000) {
            if (i2 < 0) {
                this.f13870q = c;
                this.f13872s = this.f13861h.f13903g;
            } else {
                long j5 = i;
                this.f13869p = fVar.mo23128c() + j5;
                this.f13871r = this.f13861h.f13903g;
                if ((this.f13870q - this.f13869p) + j5 < 100000) {
                    fVar.mo23132b(i);
                    return -(this.f13871r + 2);
                }
            }
            long j6 = this.f13870q;
            long j7 = this.f13869p;
            if (j6 - j7 < 100000) {
                this.f13870q = j7;
                return j7;
            }
            long j8 = i;
            if (i2 > 0) {
                j2 = 1;
            }
            long c2 = fVar.mo23128c() - (j8 * j2);
            long j9 = this.f13870q;
            long j10 = this.f13869p;
            return Math.min(Math.max(c2 + ((j4 * (j9 - j10)) / (this.f13872s - this.f13871r)), j10), this.f13870q - 1);
        }
        fVar.mo23132b(i);
        return -(this.f13861h.f13903g + 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m23228a(long j, long j2, long j3) {
        long j4 = this.f13863j;
        long j5 = this.f13862i;
        long j6 = j + (((j2 * (j4 - j5)) / this.f13866m) - j3);
        if (j6 < j5) {
            j6 = j5;
        }
        long j7 = this.f13863j;
        return j6 >= j7 ? j7 - 1 : j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.a$a */
    /* loaded from: classes.dex */
    public class C2143a implements SeekMap {
        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: a */
        public boolean mo22955a() {
            return true;
        }

        private C2143a() {
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.C2158a mo22944b(long j) {
            if (j == 0) {
                return new SeekMap.C2158a(new SeekPoint(0L, DefaultOggSeeker.this.f13862i));
            }
            long b = DefaultOggSeeker.this.f13864k.m23193b(j);
            DefaultOggSeeker aVar = DefaultOggSeeker.this;
            return new SeekMap.C2158a(new SeekPoint(j, aVar.m23228a(aVar.f13862i, b, 30000L)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public long mo22946b() {
            return DefaultOggSeeker.this.f13864k.m23198a(DefaultOggSeeker.this.f13866m);
        }
    }

    /* renamed from: b */
    void m23220b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (!m23224a(fVar, this.f13863j)) {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    boolean m23224a(ExtractorInput fVar, long j) throws IOException, InterruptedException {
        int i;
        long min = Math.min(j + 3, this.f13863j);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int i2 = 0;
            if (fVar.mo23128c() + length > min) {
                int c = (int) (min - fVar.mo23128c());
                if (c < 4) {
                    return false;
                }
                length = c;
            }
            fVar.mo23129b(bArr, 0, length, false);
            while (true) {
                i = length - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        fVar.mo23132b(i2);
                        return true;
                    }
                    i2++;
                }
            }
            fVar.mo23132b(i);
        }
    }

    /* renamed from: c */
    long m23218c(ExtractorInput fVar) throws IOException, InterruptedException {
        m23220b(fVar);
        this.f13861h.m23203a();
        while ((this.f13861h.f13902f & 4) != 4 && fVar.mo23128c() < this.f13863j) {
            this.f13861h.m23202a(fVar, false);
            fVar.mo23132b(this.f13861h.f13908l + this.f13861h.f13909m);
        }
        return this.f13861h.f13903g;
    }

    /* renamed from: a */
    long m23223a(ExtractorInput fVar, long j, long j2) throws IOException, InterruptedException {
        this.f13861h.m23202a(fVar, false);
        while (this.f13861h.f13903g < j) {
            fVar.mo23132b(this.f13861h.f13908l + this.f13861h.f13909m);
            j2 = this.f13861h.f13903g;
            this.f13861h.m23202a(fVar, false);
        }
        fVar.mo23139a();
        return j2;
    }
}
