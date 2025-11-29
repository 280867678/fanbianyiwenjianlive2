package com.google.android.exoplayer2.extractor.rawcc;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class RawCcExtractor implements Extractor {

    /* renamed from: a */
    public final Format f15631a;

    /* renamed from: c */
    public TrackOutput f15633c;

    /* renamed from: e */
    public int f15635e;

    /* renamed from: f */
    public long f15636f;

    /* renamed from: g */
    public int f15637g;

    /* renamed from: h */
    public int f15638h;

    /* renamed from: b */
    public final ParsableByteArray f15632b = new ParsableByteArray(9);

    /* renamed from: d */
    public int f15634d = 0;

    public RawCcExtractor(Format format) {
        this.f15631a = format;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        extractorOutput.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
        this.f15633c = extractorOutput.mo27185a(0, 3);
        this.f15633c.mo27492a(this.f15631a);
        extractorOutput.mo27186a();
    }

    /* renamed from: b */
    public final boolean m28924b(ExtractorInput extractorInput) throws IOException {
        this.f15632b.m25503d(8);
        if (!extractorInput.mo29321b(this.f15632b.m25506c(), 0, 8, true)) {
            return false;
        }
        if (this.f15632b.m25494j() == 1380139777) {
            this.f15635e = this.f15632b.m25481w();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    /* renamed from: c */
    public final void m28923c(ExtractorInput extractorInput) throws IOException {
        while (this.f15637g > 0) {
            this.f15632b.m25503d(3);
            extractorInput.readFully(this.f15632b.m25506c(), 0, 3);
            this.f15633c.mo27488a(this.f15632b, 3);
            this.f15638h += 3;
            this.f15637g--;
        }
        int i = this.f15638h;
        if (i > 0) {
            this.f15633c.mo27486a(this.f15636f, 1, i, 0, null);
        }
    }

    /* renamed from: d */
    public final boolean m28922d(ExtractorInput extractorInput) throws IOException {
        int i = this.f15635e;
        if (i == 0) {
            this.f15632b.m25503d(5);
            if (!extractorInput.mo29321b(this.f15632b.m25506c(), 0, 5, true)) {
                return false;
            }
            this.f15636f = (this.f15632b.m25479y() * 1000) / 45;
        } else if (i == 1) {
            this.f15632b.m25503d(9);
            if (!extractorInput.mo29321b(this.f15632b.m25506c(), 0, 9, true)) {
                return false;
            }
            this.f15636f = this.f15632b.m25485s();
        } else {
            StringBuilder sb = new StringBuilder(39);
            sb.append("Unsupported version number: ");
            sb.append(i);
            throw new ParserException(sb.toString());
        }
        this.f15637g = this.f15632b.m25481w();
        this.f15638h = 0;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        this.f15632b.m25503d(8);
        extractorInput.mo29322b(this.f15632b.m25506c(), 0, 8);
        return this.f15632b.m25494j() == 1380139777;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25712b(this.f15633c);
        while (true) {
            int i = this.f15634d;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        m28923c(extractorInput);
                        this.f15634d = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                } else if (m28922d(extractorInput)) {
                    this.f15634d = 2;
                } else {
                    this.f15634d = 0;
                    return -1;
                }
            } else if (!m28924b(extractorInput)) {
                return -1;
            } else {
                this.f15634d = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15634d = 0;
    }
}
