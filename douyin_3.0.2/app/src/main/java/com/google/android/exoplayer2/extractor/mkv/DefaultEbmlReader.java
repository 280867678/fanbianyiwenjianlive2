package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayDeque;

/* renamed from: com.google.android.exoplayer2.extractor.mkv.a */
/* loaded from: classes.dex */
final class DefaultEbmlReader implements EbmlReader {

    /* renamed from: a */
    private static final int f14359a = 0;

    /* renamed from: b */
    private static final int f14360b = 1;

    /* renamed from: c */
    private static final int f14361c = 2;

    /* renamed from: d */
    private static final int f14362d = 4;

    /* renamed from: e */
    private static final int f14363e = 8;

    /* renamed from: f */
    private static final int f14364f = 8;

    /* renamed from: g */
    private static final int f14365g = 4;

    /* renamed from: h */
    private static final int f14366h = 8;

    /* renamed from: i */
    private final byte[] f14367i = new byte[8];

    /* renamed from: j */
    private final ArrayDeque<C2165a> f14368j = new ArrayDeque<>();

    /* renamed from: k */
    private final VarintReader f14369k = new VarintReader();

    /* renamed from: l */
    private EbmlReaderOutput f14370l;

    /* renamed from: m */
    private int f14371m;

    /* renamed from: n */
    private int f14372n;

    /* renamed from: o */
    private long f14373o;

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public void mo23046a(EbmlReaderOutput ebmlReaderOutput) {
        this.f14370l = ebmlReaderOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public void mo23048a() {
        this.f14371m = 0;
        this.f14368j.clear();
        this.f14369k.m23043a();
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public boolean mo23047a(ExtractorInput fVar) throws IOException, InterruptedException {
        Assertions.m20400b(this.f14370l != null);
        while (true) {
            if (this.f14368j.isEmpty() || fVar.mo23128c() < this.f14368j.peek().f14375b) {
                if (this.f14371m == 0) {
                    long a = this.f14369k.m23041a(fVar, true, false, 4);
                    if (a == -2) {
                        a = m23053b(fVar);
                    }
                    if (a == -1) {
                        return false;
                    }
                    this.f14372n = (int) a;
                    this.f14371m = 1;
                }
                if (this.f14371m == 1) {
                    this.f14373o = this.f14369k.m23041a(fVar, false, true, 8);
                    this.f14371m = 2;
                }
                int a2 = this.f14370l.mo23074a(this.f14372n);
                switch (a2) {
                    case 0:
                        fVar.mo23132b((int) this.f14373o);
                        this.f14371m = 0;
                    case 1:
                        long c = fVar.mo23128c();
                        this.f14368j.push(new C2165a(this.f14372n, this.f14373o + c));
                        this.f14370l.mo23070a(this.f14372n, c, this.f14373o);
                        this.f14371m = 0;
                        return true;
                    case 2:
                        long j = this.f14373o;
                        if (j <= 8) {
                            this.f14370l.mo23071a(this.f14372n, m23054a(fVar, (int) j));
                            this.f14371m = 0;
                            return true;
                        }
                        throw new ParserException("Invalid integer size: " + this.f14373o);
                    case 3:
                        long j2 = this.f14373o;
                        if (j2 <= 2147483647L) {
                            this.f14370l.mo23069a(this.f14372n, m23051c(fVar, (int) j2));
                            this.f14371m = 0;
                            return true;
                        }
                        throw new ParserException("String element size: " + this.f14373o);
                    case 4:
                        this.f14370l.mo23072a(this.f14372n, (int) this.f14373o, fVar);
                        this.f14371m = 0;
                        return true;
                    case 5:
                        long j3 = this.f14373o;
                        if (j3 == 4 || j3 == 8) {
                            this.f14370l.mo23073a(this.f14372n, m23052b(fVar, (int) this.f14373o));
                            this.f14371m = 0;
                            return true;
                        }
                        throw new ParserException("Invalid float size: " + this.f14373o);
                    default:
                        throw new ParserException("Invalid element type " + a2);
                }
            } else {
                this.f14370l.mo23067c(this.f14368j.pop().f14374a);
                return true;
            }
        }
    }

    /* renamed from: b */
    private long m23053b(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo23139a();
        while (true) {
            fVar.mo23126c(this.f14367i, 0, 4);
            int a = VarintReader.m23042a(this.f14367i[0]);
            if (a != -1 && a <= 4) {
                int a2 = (int) VarintReader.m23040a(this.f14367i, a, false);
                if (this.f14370l.mo23068b(a2)) {
                    fVar.mo23132b(a);
                    return a2;
                }
            }
            fVar.mo23132b(1);
        }
    }

    /* renamed from: a */
    private long m23054a(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        fVar.mo23130b(this.f14367i, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f14367i[i2] & 255);
        }
        return j;
    }

    /* renamed from: b */
    private double m23052b(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        long a = m23054a(fVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) a);
        }
        return Double.longBitsToDouble(a);
    }

    /* renamed from: c */
    private String m23051c(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        fVar.mo23130b(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mkv.a$a */
    /* loaded from: classes.dex */
    private static final class C2165a {

        /* renamed from: a */
        private final int f14374a;

        /* renamed from: b */
        private final long f14375b;

        private C2165a(int i, long j) {
            this.f14374a = i;
            this.f14375b = j;
        }
    }
}
