package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.LatmReader */
/* loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {
    @Nullable

    /* renamed from: a */
    public final String f15856a;

    /* renamed from: b */
    public final ParsableByteArray f15857b = new ParsableByteArray(1024);

    /* renamed from: c */
    public final ParsableBitArray f15858c = new ParsableBitArray(this.f15857b.m25506c());

    /* renamed from: d */
    public TrackOutput f15859d;

    /* renamed from: e */
    public String f15860e;

    /* renamed from: f */
    public Format f15861f;

    /* renamed from: g */
    public int f15862g;

    /* renamed from: h */
    public int f15863h;

    /* renamed from: i */
    public int f15864i;

    /* renamed from: j */
    public int f15865j;

    /* renamed from: k */
    public long f15866k;

    /* renamed from: l */
    public boolean f15867l;

    /* renamed from: m */
    public int f15868m;

    /* renamed from: n */
    public int f15869n;

    /* renamed from: o */
    public int f15870o;

    /* renamed from: p */
    public boolean f15871p;

    /* renamed from: q */
    public long f15872q;

    /* renamed from: r */
    public int f15873r;

    /* renamed from: s */
    public long f15874s;

    /* renamed from: t */
    public int f15875t;
    @Nullable

    /* renamed from: u */
    public String f15876u;

    public LatmReader(@Nullable String str) {
        this.f15856a = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15862g = 0;
        this.f15867l = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final void m28834b(ParsableBitArray parsableBitArray) throws ParserException {
        if (!parsableBitArray.m25522f()) {
            this.f15867l = true;
            m28830f(parsableBitArray);
        } else if (!this.f15867l) {
            return;
        }
        if (this.f15868m != 0) {
            throw new ParserException();
        } else if (this.f15869n == 0) {
            m28835a(parsableBitArray, m28831e(parsableBitArray));
            if (this.f15871p) {
                parsableBitArray.m25525d((int) this.f15872q);
            }
        } else {
            throw new ParserException();
        }
    }

    /* renamed from: c */
    public final int m28833c(ParsableBitArray parsableBitArray) throws ParserException {
        int b = parsableBitArray.m25531b();
        AacUtil.Config a = AacUtil.m29907a(parsableBitArray, true);
        this.f15876u = a.f14522c;
        this.f15873r = a.f14520a;
        this.f15875t = a.f14521b;
        return b - parsableBitArray.m25531b();
    }

    /* renamed from: d */
    public final void m28832d(ParsableBitArray parsableBitArray) {
        this.f15870o = parsableBitArray.m25538a(3);
        int i = this.f15870o;
        if (i == 0) {
            parsableBitArray.m25525d(8);
        } else if (i == 1) {
            parsableBitArray.m25525d(9);
        } else if (i == 3 || i == 4 || i == 5) {
            parsableBitArray.m25525d(6);
        } else if (i == 6 || i == 7) {
            parsableBitArray.m25525d(1);
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: e */
    public final int m28831e(ParsableBitArray parsableBitArray) throws ParserException {
        int a;
        if (this.f15870o == 0) {
            int i = 0;
            do {
                a = parsableBitArray.m25538a(8);
                i += a;
            } while (a == 255);
            return i;
        }
        throw new ParserException();
    }

    /* renamed from: f */
    public final void m28830f(ParsableBitArray parsableBitArray) throws ParserException {
        boolean f;
        int a = parsableBitArray.m25538a(1);
        this.f15868m = a == 1 ? parsableBitArray.m25538a(1) : 0;
        if (this.f15868m == 0) {
            if (a == 1) {
                m28836a(parsableBitArray);
            }
            if (parsableBitArray.m25522f()) {
                this.f15869n = parsableBitArray.m25538a(6);
                int a2 = parsableBitArray.m25538a(4);
                int a3 = parsableBitArray.m25538a(3);
                if (a2 == 0 && a3 == 0) {
                    if (a == 0) {
                        int e = parsableBitArray.m25524e();
                        int c = m28833c(parsableBitArray);
                        parsableBitArray.m25527c(e);
                        byte[] bArr = new byte[(c + 7) / 8];
                        parsableBitArray.m25532a(bArr, 0, c);
                        Format a4 = new Format.Builder().m30513c(this.f15860e).m30504f("audio/mp4a-latm").m30522a(this.f15876u).m30515c(this.f15875t).m30491m(this.f15873r).m30521a(Collections.singletonList(bArr)).m30507e(this.f15856a).m30531a();
                        if (!a4.equals(this.f15861f)) {
                            this.f15861f = a4;
                            this.f15874s = 1024000000 / a4.f13946z;
                            this.f15859d.mo27492a(a4);
                        }
                    } else {
                        parsableBitArray.m25525d(((int) m28836a(parsableBitArray)) - m28833c(parsableBitArray));
                    }
                    m28832d(parsableBitArray);
                    this.f15871p = parsableBitArray.m25522f();
                    this.f15872q = 0L;
                    if (this.f15871p) {
                        if (a == 1) {
                            this.f15872q = m28836a(parsableBitArray);
                        } else {
                            do {
                                f = parsableBitArray.m25522f();
                                this.f15872q = (this.f15872q << 8) + parsableBitArray.m25538a(8);
                            } while (f);
                        }
                    }
                    if (parsableBitArray.m25522f()) {
                        parsableBitArray.m25525d(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15859d = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 1);
        this.f15860e = trackIdGenerator.m28744b();
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15866k = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.m25712b(this.f15859d);
        while (parsableByteArray.m25516a() > 0) {
            int i = this.f15862g;
            if (i != 0) {
                if (i == 1) {
                    int w = parsableByteArray.m25481w();
                    if ((w & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 224) {
                        this.f15865j = w;
                        this.f15862g = 2;
                    } else if (w != 86) {
                        this.f15862g = 0;
                    }
                } else if (i == 2) {
                    this.f15864i = ((this.f15865j & (-225)) << 8) | parsableByteArray.m25481w();
                    if (this.f15864i > this.f15857b.m25506c().length) {
                        m28837a(this.f15864i);
                    }
                    this.f15863h = 0;
                    this.f15862g = 3;
                } else if (i == 3) {
                    int min = Math.min(parsableByteArray.m25516a(), this.f15864i - this.f15863h);
                    parsableByteArray.m25509a(this.f15858c.f19520a, this.f15863h, min);
                    this.f15863h += min;
                    if (this.f15863h == this.f15864i) {
                        this.f15858c.m25527c(0);
                        m28834b(this.f15858c);
                        this.f15862g = 0;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else if (parsableByteArray.m25481w() == 86) {
                this.f15862g = 1;
            }
        }
    }

    /* renamed from: a */
    public final void m28835a(ParsableBitArray parsableBitArray, int i) {
        int e = parsableBitArray.m25524e();
        if ((e & 7) == 0) {
            this.f15857b.m25499f(e >> 3);
        } else {
            parsableBitArray.m25532a(this.f15857b.m25506c(), 0, i * 8);
            this.f15857b.m25499f(0);
        }
        this.f15859d.mo27488a(this.f15857b, i);
        this.f15859d.mo27486a(this.f15866k, 1, i, 0, null);
        this.f15866k += this.f15874s;
    }

    /* renamed from: a */
    public final void m28837a(int i) {
        this.f15857b.m25503d(i);
        this.f15858c.m25534a(this.f15857b.m25506c());
    }

    /* renamed from: a */
    public static long m28836a(ParsableBitArray parsableBitArray) {
        return parsableBitArray.m25538a((parsableBitArray.m25538a(2) + 1) * 8);
    }
}
