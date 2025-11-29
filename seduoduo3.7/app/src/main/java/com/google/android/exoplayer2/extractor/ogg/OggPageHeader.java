package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class OggPageHeader {

    /* renamed from: a */
    public int f15593a;

    /* renamed from: b */
    public int f15594b;

    /* renamed from: c */
    public long f15595c;

    /* renamed from: d */
    public long f15596d;

    /* renamed from: e */
    public long f15597e;

    /* renamed from: f */
    public long f15598f;

    /* renamed from: g */
    public int f15599g;

    /* renamed from: h */
    public int f15600h;

    /* renamed from: i */
    public int f15601i;

    /* renamed from: j */
    public final int[] f15602j = new int[255];

    /* renamed from: k */
    public final ParsableByteArray f15603k = new ParsableByteArray(255);

    /* renamed from: a */
    public void m28951a() {
        this.f15593a = 0;
        this.f15594b = 0;
        this.f15595c = 0L;
        this.f15596d = 0L;
        this.f15597e = 0L;
        this.f15598f = 0L;
        this.f15599g = 0;
        this.f15600h = 0;
        this.f15601i = 0;
    }

    /* renamed from: a */
    public boolean m28950a(ExtractorInput extractorInput) throws IOException {
        return m28949a(extractorInput, -1L);
    }

    /* renamed from: a */
    public boolean m28949a(ExtractorInput extractorInput, long j) throws IOException {
        int i;
        Assertions.m25714a(extractorInput.getPosition() == extractorInput.mo29237f());
        this.f15603k.m25503d(4);
        while (true) {
            i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if ((i == 0 || extractorInput.getPosition() + 4 < j) && ExtractorUtil.m29364a(extractorInput, this.f15603k.m25506c(), 0, 4, true)) {
                this.f15603k.m25499f(0);
                if (this.f15603k.m25479y() == 1332176723) {
                    extractorInput.mo29319e();
                    return true;
                }
                extractorInput.mo29320c(1);
            }
        }
        do {
            if (i != 0 && extractorInput.getPosition() >= j) {
                break;
            }
        } while (extractorInput.mo29323b(1) != -1);
        return false;
    }

    /* renamed from: a */
    public boolean m28948a(ExtractorInput extractorInput, boolean z) throws IOException {
        m28951a();
        this.f15603k.m25503d(27);
        if (!ExtractorUtil.m29364a(extractorInput, this.f15603k.m25506c(), 0, 27, z) || this.f15603k.m25479y() != 1332176723) {
            return false;
        }
        this.f15593a = this.f15603k.m25481w();
        if (this.f15593a == 0) {
            this.f15594b = this.f15603k.m25481w();
            this.f15595c = this.f15603k.m25490n();
            this.f15596d = this.f15603k.m25488p();
            this.f15597e = this.f15603k.m25488p();
            this.f15598f = this.f15603k.m25488p();
            this.f15599g = this.f15603k.m25481w();
            int i = this.f15599g;
            this.f15600h = i + 27;
            this.f15603k.m25503d(i);
            if (!ExtractorUtil.m29364a(extractorInput, this.f15603k.m25506c(), 0, this.f15599g, z)) {
                return false;
            }
            for (int i2 = 0; i2 < this.f15599g; i2++) {
                this.f15602j[i2] = this.f15603k.m25481w();
                this.f15601i += this.f15602j[i2];
            }
            return true;
        } else if (z) {
            return false;
        } else {
            throw new ParserException("unsupported bit stream revision");
        }
    }
}
