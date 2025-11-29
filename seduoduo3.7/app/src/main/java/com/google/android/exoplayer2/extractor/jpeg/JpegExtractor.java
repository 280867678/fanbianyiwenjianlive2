package com.google.android.exoplayer2.extractor.jpeg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class JpegExtractor implements Extractor {

    /* renamed from: b */
    public ExtractorOutput f15197b;

    /* renamed from: c */
    public int f15198c;

    /* renamed from: d */
    public int f15199d;

    /* renamed from: e */
    public int f15200e;
    @Nullable

    /* renamed from: g */
    public MotionPhotoMetadata f15202g;

    /* renamed from: h */
    public ExtractorInput f15203h;

    /* renamed from: i */
    public StartOffsetExtractorInput f15204i;
    @Nullable

    /* renamed from: j */
    public Mp4Extractor f15205j;

    /* renamed from: a */
    public final ParsableByteArray f15196a = new ParsableByteArray(6);

    /* renamed from: f */
    public long f15201f = -1;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        if (m29243c(extractorInput) != 65496) {
            return false;
        }
        this.f15199d = m29243c(extractorInput);
        if (this.f15199d == 65504) {
            m29244b(extractorInput);
            this.f15199d = m29243c(extractorInput);
        }
        if (this.f15199d != 65505) {
            return false;
        }
        extractorInput.mo29327a(2);
        this.f15196a.m25503d(6);
        extractorInput.mo29322b(this.f15196a.m25506c(), 0, 6);
        return this.f15196a.m25479y() == 1165519206 && this.f15196a.m25518C() == 0;
    }

    /* renamed from: b */
    public final void m29244b(ExtractorInput extractorInput) throws IOException {
        this.f15196a.m25503d(2);
        extractorInput.mo29322b(this.f15196a.m25506c(), 0, 2);
        extractorInput.mo29327a(this.f15196a.m25518C() - 2);
    }

    /* renamed from: c */
    public final int m29243c(ExtractorInput extractorInput) throws IOException {
        this.f15196a.m25503d(2);
        extractorInput.mo29322b(this.f15196a.m25506c(), 0, 2);
        return this.f15196a.m25518C();
    }

    /* renamed from: d */
    public final void m29242d(ExtractorInput extractorInput) throws IOException {
        this.f15196a.m25503d(2);
        extractorInput.readFully(this.f15196a.m25506c(), 0, 2);
        this.f15199d = this.f15196a.m25518C();
        int i = this.f15199d;
        if (i == 65498) {
            if (this.f15201f != -1) {
                this.f15198c = 4;
            } else {
                m29248a();
            }
        } else if ((i < 65488 || i > 65497) && this.f15199d != 65281) {
            this.f15198c = 1;
        }
    }

    /* renamed from: e */
    public final void m29241e(ExtractorInput extractorInput) throws IOException {
        String t;
        if (this.f15199d == 65505) {
            ParsableByteArray parsableByteArray = new ParsableByteArray(this.f15200e);
            extractorInput.readFully(parsableByteArray.m25506c(), 0, this.f15200e);
            if (this.f15202g == null && "http://ns.adobe.com/xap/1.0/".equals(parsableByteArray.m25484t()) && (t = parsableByteArray.m25484t()) != null) {
                this.f15202g = m29247a(t, extractorInput.getLength());
                MotionPhotoMetadata motionPhotoMetadata = this.f15202g;
                if (motionPhotoMetadata != null) {
                    this.f15201f = motionPhotoMetadata.f16294d;
                }
            }
        } else {
            extractorInput.mo29320c(this.f15200e);
        }
        this.f15198c = 0;
    }

    /* renamed from: f */
    public final void m29240f(ExtractorInput extractorInput) throws IOException {
        this.f15196a.m25503d(2);
        extractorInput.readFully(this.f15196a.m25506c(), 0, 2);
        this.f15200e = this.f15196a.m25518C() - 2;
        this.f15198c = 2;
    }

    /* renamed from: g */
    public final void m29239g(ExtractorInput extractorInput) throws IOException {
        if (!extractorInput.mo29324a(this.f15196a.m25506c(), 0, 1, true)) {
            m29248a();
            return;
        }
        extractorInput.mo29319e();
        if (this.f15205j == null) {
            this.f15205j = new Mp4Extractor();
        }
        this.f15204i = new StartOffsetExtractorInput(extractorInput, this.f15201f);
        if (this.f15205j.mo27316a(this.f15204i)) {
            Mp4Extractor mp4Extractor = this.f15205j;
            long j = this.f15201f;
            ExtractorOutput extractorOutput = this.f15197b;
            Assertions.m25717a(extractorOutput);
            mp4Extractor.mo27314a(new StartOffsetExtractorOutput(j, extractorOutput));
            m29245b();
            return;
        }
        m29248a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
        Mp4Extractor mp4Extractor = this.f15205j;
        if (mp4Extractor != null) {
            mp4Extractor.release();
        }
    }

    /* renamed from: b */
    public final void m29245b() {
        MotionPhotoMetadata motionPhotoMetadata = this.f15202g;
        Assertions.m25717a(motionPhotoMetadata);
        m29246a(motionPhotoMetadata);
        this.f15198c = 5;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15197b = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i = this.f15198c;
        if (i == 0) {
            m29242d(extractorInput);
            return 0;
        } else if (i == 1) {
            m29240f(extractorInput);
            return 0;
        } else if (i == 2) {
            m29241e(extractorInput);
            return 0;
        } else if (i == 4) {
            long position = extractorInput.getPosition();
            long j = this.f15201f;
            if (position != j) {
                positionHolder.f15088a = j;
                return 1;
            }
            m29239g(extractorInput);
            return 0;
        } else if (i == 5) {
            if (this.f15204i == null || extractorInput != this.f15203h) {
                this.f15203h = extractorInput;
                this.f15204i = new StartOffsetExtractorInput(extractorInput, this.f15201f);
            }
            Mp4Extractor mp4Extractor = this.f15205j;
            Assertions.m25717a(mp4Extractor);
            int a = mp4Extractor.mo27315a(this.f15204i, positionHolder);
            if (a == 1) {
                positionHolder.f15088a += this.f15201f;
            }
            return a;
        } else if (i == 6) {
            return -1;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        if (j == 0) {
            this.f15198c = 0;
            this.f15205j = null;
        } else if (this.f15198c == 5) {
            Mp4Extractor mp4Extractor = this.f15205j;
            Assertions.m25717a(mp4Extractor);
            mp4Extractor.mo27317a(j, j2);
        }
    }

    /* renamed from: a */
    public final void m29248a() {
        m29246a(new Metadata.Entry[0]);
        ExtractorOutput extractorOutput = this.f15197b;
        Assertions.m25717a(extractorOutput);
        extractorOutput.mo27186a();
        this.f15197b.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
        this.f15198c = 6;
    }

    /* renamed from: a */
    public final void m29246a(Metadata.Entry... entryArr) {
        ExtractorOutput extractorOutput = this.f15197b;
        Assertions.m25717a(extractorOutput);
        extractorOutput.mo27185a(1024, 4).mo27492a(new Format.Builder().m30525a(new Metadata(entryArr)).m30531a());
    }

    @Nullable
    /* renamed from: a */
    public static MotionPhotoMetadata m29247a(String str, long j) throws IOException {
        MotionPhotoDescription a;
        if (j == -1 || (a = XmpMotionPhotoDescriptionParser.m29235a(str)) == null) {
            return null;
        }
        return a.m29238a(j);
    }
}
