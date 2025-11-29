package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.p031g.C0884a;

/* loaded from: classes.dex */
public class OggExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15584a = C0884a.f6767a;

    /* renamed from: b */
    public ExtractorOutput f15585b;

    /* renamed from: c */
    public StreamReader f15586c;

    /* renamed from: d */
    public boolean f15587d;

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m28960a() {
        return new Extractor[]{new OggExtractor()};
    }

    /* renamed from: b */
    public final boolean m28958b(ExtractorInput extractorInput) throws IOException {
        OggPageHeader oggPageHeader = new OggPageHeader();
        if (oggPageHeader.m28948a(extractorInput, true) && (oggPageHeader.f15594b & 2) == 2) {
            int min = Math.min(oggPageHeader.f15601i, 8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(min);
            extractorInput.mo29322b(parsableByteArray.m25506c(), 0, min);
            m28959a(parsableByteArray);
            if (FlacReader.m28962c(parsableByteArray)) {
                this.f15586c = new FlacReader();
            } else {
                m28959a(parsableByteArray);
                if (VorbisReader.m28925c(parsableByteArray)) {
                    this.f15586c = new VorbisReader();
                } else {
                    m28959a(parsableByteArray);
                    if (OpusReader.m28946b(parsableByteArray)) {
                        this.f15586c = new OpusReader();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        try {
            return m28958b(extractorInput);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15585b = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        StreamReader streamReader = this.f15586c;
        if (streamReader != null) {
            streamReader.m28943a(j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25712b(this.f15585b);
        if (this.f15586c == null) {
            if (m28958b(extractorInput)) {
                extractorInput.mo29319e();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f15587d) {
            TrackOutput a = this.f15585b.mo27185a(0, 1);
            this.f15585b.mo27186a();
            this.f15586c.m28940a(this.f15585b, a);
            this.f15587d = true;
        }
        return this.f15586c.m28941a(extractorInput, positionHolder);
    }

    /* renamed from: a */
    public static ParsableByteArray m28959a(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25499f(0);
        return parsableByteArray;
    }
}
