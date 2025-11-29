package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class DefaultEbmlReader implements EbmlReader {

    /* renamed from: a */
    public final byte[] f15219a = new byte[8];

    /* renamed from: b */
    public final ArrayDeque<MasterElement> f15220b = new ArrayDeque<>();

    /* renamed from: c */
    public final VarintReader f15221c = new VarintReader();

    /* renamed from: d */
    public EbmlProcessor f15222d;

    /* renamed from: e */
    public int f15223e;

    /* renamed from: f */
    public int f15224f;

    /* renamed from: g */
    public long f15225g;

    /* loaded from: classes.dex */
    private static final class MasterElement {

        /* renamed from: a */
        public final int f15226a;

        /* renamed from: b */
        public final long f15227b;

        public MasterElement(int i, long j) {
            this.f15226a = i;
            this.f15227b = j;
        }
    }

    /* renamed from: c */
    public static String m29226c(ExtractorInput extractorInput, int i) throws IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        extractorInput.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public void mo29222a(EbmlProcessor ebmlProcessor) {
        this.f15222d = ebmlProcessor;
    }

    /* renamed from: b */
    public final long m29228b(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29319e();
        while (true) {
            extractorInput.mo29322b(this.f15219a, 0, 4);
            int a = VarintReader.m29160a(this.f15219a[0]);
            if (a != -1 && a <= 4) {
                int a2 = (int) VarintReader.m29158a(this.f15219a, a, false);
                if (this.f15222d.mo29181c(a2)) {
                    extractorInput.mo29320c(a);
                    return a2;
                }
            }
            extractorInput.mo29320c(1);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    public void reset() {
        this.f15223e = 0;
        this.f15220b.clear();
        this.f15221c.m29157b();
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* renamed from: a */
    public boolean mo29223a(ExtractorInput extractorInput) throws IOException {
        Assertions.m25712b(this.f15222d);
        while (true) {
            MasterElement peek = this.f15220b.peek();
            if (peek == null || extractorInput.getPosition() < peek.f15227b) {
                if (this.f15223e == 0) {
                    long a = this.f15221c.m29159a(extractorInput, true, false, 4);
                    if (a == -2) {
                        a = m29228b(extractorInput);
                    }
                    if (a == -1) {
                        return false;
                    }
                    this.f15224f = (int) a;
                    this.f15223e = 1;
                }
                if (this.f15223e == 1) {
                    this.f15225g = this.f15221c.m29159a(extractorInput, false, true, 8);
                    this.f15223e = 2;
                }
                int b = this.f15222d.mo29182b(this.f15224f);
                if (b == 0) {
                    extractorInput.mo29320c((int) this.f15225g);
                    this.f15223e = 0;
                } else if (b == 1) {
                    long position = extractorInput.getPosition();
                    this.f15220b.push(new MasterElement(this.f15224f, this.f15225g + position));
                    this.f15222d.mo29184a(this.f15224f, position, this.f15225g);
                    this.f15223e = 0;
                    return true;
                } else if (b == 2) {
                    long j = this.f15225g;
                    if (j <= 8) {
                        this.f15222d.mo29185a(this.f15224f, m29227b(extractorInput, (int) j));
                        this.f15223e = 0;
                        return true;
                    }
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j);
                    throw new ParserException(sb.toString());
                } else if (b == 3) {
                    long j2 = this.f15225g;
                    if (j2 <= 2147483647L) {
                        this.f15222d.mo29183a(this.f15224f, m29226c(extractorInput, (int) j2));
                        this.f15223e = 0;
                        return true;
                    }
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j2);
                    throw new ParserException(sb2.toString());
                } else if (b == 4) {
                    this.f15222d.mo29186a(this.f15224f, (int) this.f15225g, extractorInput);
                    this.f15223e = 0;
                    return true;
                } else if (b == 5) {
                    long j3 = this.f15225g;
                    if (j3 == 4 || j3 == 8) {
                        this.f15222d.mo29187a(this.f15224f, m29229a(extractorInput, (int) this.f15225g));
                        this.f15223e = 0;
                        return true;
                    }
                    StringBuilder sb3 = new StringBuilder(40);
                    sb3.append("Invalid float size: ");
                    sb3.append(j3);
                    throw new ParserException(sb3.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder(32);
                    sb4.append("Invalid element type ");
                    sb4.append(b);
                    throw new ParserException(sb4.toString());
                }
            } else {
                this.f15222d.mo29188a(this.f15220b.pop().f15226a);
                return true;
            }
        }
    }

    /* renamed from: b */
    public final long m29227b(ExtractorInput extractorInput, int i) throws IOException {
        extractorInput.readFully(this.f15219a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f15219a[i2] & 255);
        }
        return j;
    }

    /* renamed from: a */
    public final double m29229a(ExtractorInput extractorInput, int i) throws IOException {
        long b = m29227b(extractorInput, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) b);
        }
        return Double.longBitsToDouble(b);
    }
}
