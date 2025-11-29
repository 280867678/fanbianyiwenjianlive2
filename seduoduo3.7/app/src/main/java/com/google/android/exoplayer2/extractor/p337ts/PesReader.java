package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.PesReader */
/* loaded from: classes.dex */
public final class PesReader implements TsPayloadReader {

    /* renamed from: a */
    public final ElementaryStreamReader f15897a;

    /* renamed from: b */
    public final ParsableBitArray f15898b = new ParsableBitArray(new byte[10]);

    /* renamed from: c */
    public int f15899c = 0;

    /* renamed from: d */
    public int f15900d;

    /* renamed from: e */
    public TimestampAdjuster f15901e;

    /* renamed from: f */
    public boolean f15902f;

    /* renamed from: g */
    public boolean f15903g;

    /* renamed from: h */
    public boolean f15904h;

    /* renamed from: i */
    public int f15905i;

    /* renamed from: j */
    public int f15906j;

    /* renamed from: k */
    public boolean f15907k;

    /* renamed from: l */
    public long f15908l;

    public PesReader(ElementaryStreamReader elementaryStreamReader) {
        this.f15897a = elementaryStreamReader;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader
    /* renamed from: a */
    public void mo28748a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f15901e = timestampAdjuster;
        this.f15897a.mo28827a(extractorOutput, trackIdGenerator);
    }

    /* renamed from: b */
    public final boolean m28813b() {
        this.f15898b.m25527c(0);
        int a = this.f15898b.m25538a(24);
        if (a != 1) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unexpected start code prefix: ");
            sb.append(a);
            Log.m25592d("PesReader", sb.toString());
            this.f15906j = -1;
            return false;
        }
        this.f15898b.m25525d(8);
        int a2 = this.f15898b.m25538a(16);
        this.f15898b.m25525d(5);
        this.f15907k = this.f15898b.m25522f();
        this.f15898b.m25525d(2);
        this.f15902f = this.f15898b.m25522f();
        this.f15903g = this.f15898b.m25522f();
        this.f15898b.m25525d(6);
        this.f15905i = this.f15898b.m25538a(8);
        if (a2 == 0) {
            this.f15906j = -1;
        } else {
            this.f15906j = ((a2 + 6) - 9) - this.f15905i;
            int i = this.f15906j;
            if (i < 0) {
                StringBuilder sb2 = new StringBuilder(47);
                sb2.append("Found negative packet payload size: ");
                sb2.append(i);
                Log.m25592d("PesReader", sb2.toString());
                this.f15906j = -1;
            }
        }
        return true;
    }

    /* renamed from: c */
    public final void m28812c() {
        this.f15898b.m25527c(0);
        this.f15908l = -9223372036854775807L;
        if (this.f15902f) {
            this.f15898b.m25525d(4);
            this.f15898b.m25525d(1);
            this.f15898b.m25525d(1);
            long a = (this.f15898b.m25538a(3) << 30) | (this.f15898b.m25538a(15) << 15) | this.f15898b.m25538a(15);
            this.f15898b.m25525d(1);
            if (!this.f15904h && this.f15903g) {
                this.f15898b.m25525d(4);
                this.f15898b.m25525d(1);
                this.f15898b.m25525d(1);
                this.f15898b.m25525d(1);
                this.f15901e.m25379b((this.f15898b.m25538a(3) << 30) | (this.f15898b.m25538a(15) << 15) | this.f15898b.m25538a(15));
                this.f15904h = true;
            }
            this.f15908l = this.f15901e.m25379b(a);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader
    /* renamed from: a */
    public final void mo28750a() {
        this.f15899c = 0;
        this.f15900d = 0;
        this.f15904h = false;
        this.f15897a.mo28829a();
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader
    /* renamed from: a */
    public final void mo28749a(ParsableByteArray parsableByteArray, int i) throws ParserException {
        Assertions.m25712b(this.f15901e);
        if ((i & 1) != 0) {
            int i2 = this.f15899c;
            if (!(i2 == 0 || i2 == 1)) {
                if (i2 == 2) {
                    Log.m25592d("PesReader", "Unexpected start indicator reading extended header");
                } else if (i2 == 3) {
                    int i3 = this.f15906j;
                    if (i3 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i3);
                        sb.append(" more bytes");
                        Log.m25592d("PesReader", sb.toString());
                    }
                    this.f15897a.mo28825b();
                } else {
                    throw new IllegalStateException();
                }
            }
            m28815a(1);
        }
        while (parsableByteArray.m25516a() > 0) {
            int i4 = this.f15899c;
            if (i4 != 0) {
                int i5 = 0;
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (m28814a(parsableByteArray, this.f15898b.f19520a, Math.min(10, this.f15905i)) && m28814a(parsableByteArray, (byte[]) null, this.f15905i)) {
                            m28812c();
                            if (this.f15907k) {
                                i5 = 4;
                            }
                            i |= i5;
                            this.f15897a.mo28828a(this.f15908l, i);
                            m28815a(3);
                        }
                    } else if (i4 == 3) {
                        int a = parsableByteArray.m25516a();
                        int i6 = this.f15906j;
                        if (i6 != -1) {
                            i5 = a - i6;
                        }
                        if (i5 > 0) {
                            a -= i5;
                            parsableByteArray.m25501e(parsableByteArray.m25504d() + a);
                        }
                        this.f15897a.mo28826a(parsableByteArray);
                        int i7 = this.f15906j;
                        if (i7 != -1) {
                            this.f15906j = i7 - a;
                            if (this.f15906j == 0) {
                                this.f15897a.mo28825b();
                                m28815a(1);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m28814a(parsableByteArray, this.f15898b.f19520a, 9)) {
                    if (m28813b()) {
                        i5 = 2;
                    }
                    m28815a(i5);
                }
            } else {
                parsableByteArray.m25497g(parsableByteArray.m25516a());
            }
        }
    }

    /* renamed from: a */
    public final void m28815a(int i) {
        this.f15899c = i;
        this.f15900d = 0;
    }

    /* renamed from: a */
    public final boolean m28814a(ParsableByteArray parsableByteArray, @Nullable byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.m25516a(), i - this.f15900d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            parsableByteArray.m25497g(min);
        } else {
            parsableByteArray.m25509a(bArr, this.f15900d, min);
        }
        this.f15900d += min;
        return this.f15900d == i;
    }
}
