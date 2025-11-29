package com.google.android.exoplayer2.extractor.p185b;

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
    public static final int f15880a = 72000;

    /* renamed from: b */
    public static final int f15881b = 100000;

    /* renamed from: c */
    private static final int f15882c = 30000;

    /* renamed from: d */
    private static final int f15883d = 0;

    /* renamed from: e */
    private static final int f15884e = 1;

    /* renamed from: f */
    private static final int f15885f = 2;

    /* renamed from: g */
    private static final int f15886g = 3;

    /* renamed from: h */
    private final OggPageHeader f15887h = new OggPageHeader();

    /* renamed from: i */
    private final long f15888i;

    /* renamed from: j */
    private final long f15889j;

    /* renamed from: k */
    private final StreamReader f15890k;

    /* renamed from: l */
    private int f15891l;

    /* renamed from: m */
    private long f15892m;

    /* renamed from: n */
    private long f15893n;

    /* renamed from: o */
    private long f15894o;

    /* renamed from: p */
    private long f15895p;

    /* renamed from: q */
    private long f15896q;

    /* renamed from: r */
    private long f15897r;

    /* renamed from: s */
    private long f15898s;

    public DefaultOggSeeker(long j, long j2, StreamReader hVar, int i, long j3) {
        Assertions.m22987a(j >= 0 && j2 > j);
        this.f15890k = hVar;
        this.f15888i = j;
        this.f15889j = j2;
        if (i == j2 - j) {
            this.f15892m = j3;
            this.f15891l = 3;
            return;
        }
        this.f15891l = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
    /* renamed from: a */
    public long mo25775a(ExtractorInput fVar) throws IOException, InterruptedException {
        switch (this.f15891l) {
            case 0:
                this.f15893n = fVar.mo25713c();
                this.f15891l = 1;
                long j = this.f15889j - 65307;
                if (j > this.f15893n) {
                    return j;
                }
                break;
            case 1:
                break;
            case 2:
                long j2 = this.f15894o;
                long j3 = 0;
                if (j2 != 0) {
                    long a = m25812a(j2, fVar);
                    if (a >= 0) {
                        return a;
                    }
                    j3 = m25808a(fVar, this.f15894o, -(a + 2));
                }
                this.f15891l = 3;
                return -(j3 + 2);
            case 3:
                return -1L;
            default:
                throw new IllegalStateException();
        }
        this.f15892m = m25803c(fVar);
        this.f15891l = 3;
        return this.f15893n;
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
    /* renamed from: a */
    public long mo25776a(long j) {
        int i = this.f15891l;
        Assertions.m22987a(i == 3 || i == 2);
        long j2 = 0;
        if (j != 0) {
            j2 = this.f15890k.m25778b(j);
        }
        this.f15894o = j2;
        this.f15891l = 2;
        m25807b();
        return this.f15894o;
    }

    /* renamed from: a */
    public C2505a mo25774c() {
        if (this.f15892m != 0) {
            return new C2505a();
        }
        return null;
    }

    /* renamed from: b */
    public void m25807b() {
        this.f15895p = this.f15888i;
        this.f15896q = this.f15889j;
        this.f15897r = 0L;
        this.f15898s = this.f15892m;
    }

    /* renamed from: a */
    public long m25812a(long j, ExtractorInput fVar) throws IOException, InterruptedException {
        long j2 = 2;
        if (this.f15895p == this.f15896q) {
            return -(this.f15897r + 2);
        }
        long c = fVar.mo25713c();
        if (!m25809a(fVar, this.f15896q)) {
            long j3 = this.f15895p;
            if (j3 != c) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f15887h.m25787a(fVar, false);
        fVar.mo25724a();
        long j4 = j - this.f15887h.f15929g;
        int i = this.f15887h.f15934l + this.f15887h.f15935m;
        int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        if (i2 < 0 || j4 > 72000) {
            if (i2 < 0) {
                this.f15896q = c;
                this.f15898s = this.f15887h.f15929g;
            } else {
                long j5 = i;
                this.f15895p = fVar.mo25713c() + j5;
                this.f15897r = this.f15887h.f15929g;
                if ((this.f15896q - this.f15895p) + j5 < 100000) {
                    fVar.mo25717b(i);
                    return -(this.f15897r + 2);
                }
            }
            long j6 = this.f15896q;
            long j7 = this.f15895p;
            if (j6 - j7 < 100000) {
                this.f15896q = j7;
                return j7;
            }
            long j8 = i;
            if (i2 > 0) {
                j2 = 1;
            }
            long c2 = fVar.mo25713c() - (j8 * j2);
            long j9 = this.f15896q;
            long j10 = this.f15895p;
            return Math.min(Math.max(c2 + ((j4 * (j9 - j10)) / (this.f15898s - this.f15897r)), j10), this.f15896q - 1);
        }
        fVar.mo25717b(i);
        return -(this.f15887h.f15929g + 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m25813a(long j, long j2, long j3) {
        long j4 = this.f15889j;
        long j5 = this.f15888i;
        long j6 = j + (((j2 * (j4 - j5)) / this.f15892m) - j3);
        if (j6 < j5) {
            j6 = j5;
        }
        long j7 = this.f15889j;
        return j6 >= j7 ? j7 - 1 : j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.a$a */
    /* loaded from: classes.dex */
    public class C2505a implements SeekMap {
        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: a */
        public boolean mo25540a() {
            return true;
        }

        private C2505a() {
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.C2520a mo25529b(long j) {
            if (j == 0) {
                return new SeekMap.C2520a(new SeekPoint(0L, DefaultOggSeeker.this.f15888i));
            }
            long b = DefaultOggSeeker.this.f15890k.m25778b(j);
            DefaultOggSeeker aVar = DefaultOggSeeker.this;
            return new SeekMap.C2520a(new SeekPoint(j, aVar.m25813a(aVar.f15888i, b, 30000L)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public long mo25531b() {
            return DefaultOggSeeker.this.f15890k.m25783a(DefaultOggSeeker.this.f15892m);
        }
    }

    /* renamed from: b */
    void m25805b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (!m25809a(fVar, this.f15889j)) {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    boolean m25809a(ExtractorInput fVar, long j) throws IOException, InterruptedException {
        int i;
        long min = Math.min(j + 3, this.f15889j);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int i2 = 0;
            if (fVar.mo25713c() + length > min) {
                int c = (int) (min - fVar.mo25713c());
                if (c < 4) {
                    return false;
                }
                length = c;
            }
            fVar.mo25714b(bArr, 0, length, false);
            while (true) {
                i = length - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        fVar.mo25717b(i2);
                        return true;
                    }
                    i2++;
                }
            }
            fVar.mo25717b(i);
        }
    }

    /* renamed from: c */
    long m25803c(ExtractorInput fVar) throws IOException, InterruptedException {
        m25805b(fVar);
        this.f15887h.m25788a();
        while ((this.f15887h.f15928f & 4) != 4 && fVar.mo25713c() < this.f15889j) {
            this.f15887h.m25787a(fVar, false);
            fVar.mo25717b(this.f15887h.f15934l + this.f15887h.f15935m);
        }
        return this.f15887h.f15929g;
    }

    /* renamed from: a */
    long m25808a(ExtractorInput fVar, long j, long j2) throws IOException, InterruptedException {
        this.f15887h.m25787a(fVar, false);
        while (this.f15887h.f15929g < j) {
            fVar.mo25717b(this.f15887h.f15934l + this.f15887h.f15935m);
            j2 = this.f15887h.f15929g;
            this.f15887h.m25787a(fVar, false);
        }
        fVar.mo25724a();
        return j2;
    }
}
