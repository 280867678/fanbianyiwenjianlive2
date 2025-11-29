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
    private static final int f16385a = 0;

    /* renamed from: b */
    private static final int f16386b = 1;

    /* renamed from: c */
    private static final int f16387c = 2;

    /* renamed from: d */
    private static final int f16388d = 4;

    /* renamed from: e */
    private static final int f16389e = 8;

    /* renamed from: f */
    private static final int f16390f = 8;

    /* renamed from: g */
    private static final int f16391g = 4;

    /* renamed from: h */
    private static final int f16392h = 8;

    /* renamed from: i */
    private final byte[] f16393i = new byte[8];

    /* renamed from: j */
    private final ArrayDeque<C2527a> f16394j = new ArrayDeque<>();

    /* renamed from: k */
    private final VarintReader f16395k = new VarintReader();

    /* renamed from: l */
    private EbmlReaderOutput f16396l;

    /* renamed from: m */
    private int f16397m;

    /* renamed from: n */
    private int f16398n;

    /* renamed from: o */
    private long f16399o;

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public void mo25631a(EbmlReaderOutput ebmlReaderOutput) {
        this.f16396l = ebmlReaderOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public void mo25633a() {
        this.f16397m = 0;
        this.f16394j.clear();
        this.f16395k.m25628a();
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public boolean mo25632a(ExtractorInput fVar) throws IOException, InterruptedException {
        Assertions.m22985b(this.f16396l != null);
        while (true) {
            if (this.f16394j.isEmpty() || fVar.mo25713c() < this.f16394j.peek().f16401b) {
                if (this.f16397m == 0) {
                    long a = this.f16395k.m25626a(fVar, true, false, 4);
                    if (a == -2) {
                        a = m25638b(fVar);
                    }
                    if (a == -1) {
                        return false;
                    }
                    this.f16398n = (int) a;
                    this.f16397m = 1;
                }
                if (this.f16397m == 1) {
                    this.f16399o = this.f16395k.m25626a(fVar, false, true, 8);
                    this.f16397m = 2;
                }
                int a2 = this.f16396l.mo25659a(this.f16398n);
                switch (a2) {
                    case 0:
                        fVar.mo25717b((int) this.f16399o);
                        this.f16397m = 0;
                    case 1:
                        long c = fVar.mo25713c();
                        this.f16394j.push(new C2527a(this.f16398n, this.f16399o + c));
                        this.f16396l.mo25655a(this.f16398n, c, this.f16399o);
                        this.f16397m = 0;
                        return true;
                    case 2:
                        long j = this.f16399o;
                        if (j <= 8) {
                            this.f16396l.mo25656a(this.f16398n, m25639a(fVar, (int) j));
                            this.f16397m = 0;
                            return true;
                        }
                        throw new ParserException("Invalid integer size: " + this.f16399o);
                    case 3:
                        long j2 = this.f16399o;
                        if (j2 <= 2147483647L) {
                            this.f16396l.mo25654a(this.f16398n, m25636c(fVar, (int) j2));
                            this.f16397m = 0;
                            return true;
                        }
                        throw new ParserException("String element size: " + this.f16399o);
                    case 4:
                        this.f16396l.mo25657a(this.f16398n, (int) this.f16399o, fVar);
                        this.f16397m = 0;
                        return true;
                    case 5:
                        long j3 = this.f16399o;
                        if (j3 == 4 || j3 == 8) {
                            this.f16396l.mo25658a(this.f16398n, m25637b(fVar, (int) this.f16399o));
                            this.f16397m = 0;
                            return true;
                        }
                        throw new ParserException("Invalid float size: " + this.f16399o);
                    default:
                        throw new ParserException("Invalid element type " + a2);
                }
            } else {
                this.f16396l.mo25652c(this.f16394j.pop().f16400a);
                return true;
            }
        }
    }

    /* renamed from: b */
    private long m25638b(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo25724a();
        while (true) {
            fVar.mo25711c(this.f16393i, 0, 4);
            int a = VarintReader.m25627a(this.f16393i[0]);
            if (a != -1 && a <= 4) {
                int a2 = (int) VarintReader.m25625a(this.f16393i, a, false);
                if (this.f16396l.mo25653b(a2)) {
                    fVar.mo25717b(a);
                    return a2;
                }
            }
            fVar.mo25717b(1);
        }
    }

    /* renamed from: a */
    private long m25639a(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        fVar.mo25715b(this.f16393i, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f16393i[i2] & 255);
        }
        return j;
    }

    /* renamed from: b */
    private double m25637b(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        long a = m25639a(fVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) a);
        }
        return Double.longBitsToDouble(a);
    }

    /* renamed from: c */
    private String m25636c(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        fVar.mo25715b(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mkv.a$a */
    /* loaded from: classes.dex */
    private static final class C2527a {

        /* renamed from: a */
        private final int f16400a;

        /* renamed from: b */
        private final long f16401b;

        private C2527a(int i, long j) {
            this.f16400a = i;
            this.f16401b = j;
        }
    }
}
