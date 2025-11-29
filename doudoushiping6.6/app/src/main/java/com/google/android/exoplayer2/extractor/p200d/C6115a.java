package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.util.C6808a;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.d.a */
/* loaded from: classes4.dex */
public final class C6115a implements AbstractC6124f {

    /* renamed from: a */
    public static final int f18326a = 72000;

    /* renamed from: b */
    public static final int f18327b = 100000;

    /* renamed from: c */
    private static final int f18328c = 30000;

    /* renamed from: d */
    private static final int f18329d = 0;

    /* renamed from: e */
    private static final int f18330e = 1;

    /* renamed from: f */
    private static final int f18331f = 2;

    /* renamed from: g */
    private static final int f18332g = 3;

    /* renamed from: h */
    private final C6123e f18333h = new C6123e();

    /* renamed from: i */
    private final long f18334i;

    /* renamed from: j */
    private final long f18335j;

    /* renamed from: k */
    private final AbstractC6126h f18336k;

    /* renamed from: l */
    private int f18337l;

    /* renamed from: m */
    private long f18338m;

    /* renamed from: n */
    private long f18339n;

    /* renamed from: o */
    private long f18340o;

    /* renamed from: p */
    private long f18341p;

    /* renamed from: q */
    private long f18342q;

    /* renamed from: r */
    private long f18343r;

    /* renamed from: s */
    private long f18344s;

    public C6115a(long j, long j2, AbstractC6126h hVar, int i, long j3) {
        C6808a.m47824a(j >= 0 && j2 > j);
        this.f18336k = hVar;
        this.f18334i = j;
        this.f18335j = j2;
        if (i == j2 - j) {
            this.f18338m = j3;
            this.f18337l = 3;
            return;
        }
        this.f18337l = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
    /* renamed from: a */
    public long mo50481a(AbstractC6140f fVar) throws IOException, InterruptedException {
        int i = this.f18337l;
        if (i == 0) {
            this.f18339n = fVar.mo50436c();
            this.f18337l = 1;
            long j = this.f18335j - 65307;
            if (j > this.f18339n) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j2 = this.f18340o;
                long j3 = 0;
                if (j2 != 0) {
                    long a = m50518a(j2, fVar);
                    if (a >= 0) {
                        return a;
                    }
                    j3 = m50514a(fVar, this.f18340o, -(a + 2));
                }
                this.f18337l = 3;
                return -(j3 + 2);
            } else if (i == 3) {
                return -1L;
            } else {
                throw new IllegalStateException();
            }
        }
        this.f18338m = m50509c(fVar);
        this.f18337l = 3;
        return this.f18339n;
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
    /* renamed from: a */
    public long mo50482a(long j) {
        int i = this.f18337l;
        C6808a.m47824a(i == 3 || i == 2);
        long j2 = 0;
        if (j != 0) {
            j2 = this.f18336k.m50484b(j);
        }
        this.f18340o = j2;
        this.f18337l = 2;
        m50513b();
        return this.f18340o;
    }

    /* renamed from: a */
    public C6117a mo50480c() {
        if (this.f18338m != 0) {
            return new C6117a();
        }
        return null;
    }

    /* renamed from: b */
    public void m50513b() {
        this.f18341p = this.f18334i;
        this.f18342q = this.f18335j;
        this.f18343r = 0L;
        this.f18344s = this.f18338m;
    }

    /* renamed from: a */
    public long m50518a(long j, AbstractC6140f fVar) throws IOException, InterruptedException {
        long j2 = 2;
        if (this.f18341p == this.f18342q) {
            return -(this.f18343r + 2);
        }
        long c = fVar.mo50436c();
        if (!m50515a(fVar, this.f18342q)) {
            long j3 = this.f18341p;
            if (j3 != c) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f18333h.m50493a(fVar, false);
        fVar.mo50447a();
        long j4 = j - this.f18333h.f18375g;
        int i = this.f18333h.f18380l + this.f18333h.f18381m;
        if (j4 < 0 || j4 > 72000) {
            if (j4 < 0) {
                this.f18342q = c;
                this.f18344s = this.f18333h.f18375g;
            } else {
                long j5 = i;
                this.f18341p = fVar.mo50436c() + j5;
                this.f18343r = this.f18333h.f18375g;
                if ((this.f18342q - this.f18341p) + j5 < 100000) {
                    fVar.mo50440b(i);
                    return -(this.f18343r + 2);
                }
            }
            long j6 = this.f18342q;
            long j7 = this.f18341p;
            if (j6 - j7 < 100000) {
                this.f18342q = j7;
                return j7;
            }
            long j8 = i;
            if (j4 > 0) {
                j2 = 1;
            }
            long j9 = j8 * j2;
            long j10 = this.f18342q;
            long j11 = this.f18341p;
            return Math.min(Math.max((fVar.mo50436c() - j9) + ((j4 * (j10 - j11)) / (this.f18344s - this.f18343r)), j11), this.f18342q - 1);
        }
        fVar.mo50440b(i);
        return -(this.f18333h.f18375g + 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m50519a(long j, long j2, long j3) {
        long j4 = this.f18335j;
        long j5 = this.f18334i;
        long j6 = j + (((j2 * (j4 - j5)) / this.f18338m) - j3);
        if (j6 < j5) {
            j6 = j5;
        }
        long j7 = this.f18335j;
        return j6 >= j7 ? j7 - 1 : j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.d.a$a */
    /* loaded from: classes4.dex */
    public class C6117a implements AbstractC6199m {
        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: a */
        public boolean mo50192a() {
            return true;
        }

        private C6117a() {
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: b */
        public AbstractC6199m.C6200a mo50181b(long j) {
            if (j == 0) {
                return new AbstractC6199m.C6200a(new C6233n(0L, C6115a.this.f18334i));
            }
            long b = C6115a.this.f18336k.m50484b(j);
            C6115a aVar = C6115a.this;
            return new AbstractC6199m.C6200a(new C6233n(j, aVar.m50519a(aVar.f18334i, b, 30000L)));
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: b */
        public long mo50183b() {
            return C6115a.this.f18336k.m50489a(C6115a.this.f18338m);
        }
    }

    /* renamed from: b */
    void m50511b(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (!m50515a(fVar, this.f18335j)) {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    boolean m50515a(AbstractC6140f fVar, long j) throws IOException, InterruptedException {
        int i;
        long min = Math.min(j + 3, this.f18335j);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int i2 = 0;
            if (fVar.mo50436c() + length > min) {
                int c = (int) (min - fVar.mo50436c());
                if (c < 4) {
                    return false;
                }
                length = c;
            }
            fVar.mo50437b(bArr, 0, length, false);
            while (true) {
                i = length - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        fVar.mo50440b(i2);
                        return true;
                    }
                    i2++;
                }
            }
            fVar.mo50440b(i);
        }
    }

    /* renamed from: c */
    long m50509c(AbstractC6140f fVar) throws IOException, InterruptedException {
        m50511b(fVar);
        this.f18333h.m50494a();
        while ((this.f18333h.f18374f & 4) != 4 && fVar.mo50436c() < this.f18335j) {
            this.f18333h.m50493a(fVar, false);
            fVar.mo50440b(this.f18333h.f18380l + this.f18333h.f18381m);
        }
        return this.f18333h.f18375g;
    }

    /* renamed from: a */
    long m50514a(AbstractC6140f fVar, long j, long j2) throws IOException, InterruptedException {
        this.f18333h.m50493a(fVar, false);
        while (this.f18333h.f18375g < j) {
            fVar.mo50440b(this.f18333h.f18380l + this.f18333h.f18381m);
            j2 = this.f18333h.f18375g;
            this.f18333h.m50493a(fVar, false);
        }
        fVar.mo50447a();
        return j2;
    }
}
