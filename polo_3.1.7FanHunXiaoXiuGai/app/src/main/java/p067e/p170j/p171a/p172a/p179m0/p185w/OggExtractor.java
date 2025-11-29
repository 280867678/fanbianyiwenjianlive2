package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.d */
/* loaded from: classes.dex */
public class OggExtractor implements Extractor {

    /* renamed from: a */
    public ExtractorOutput f14405a;

    /* renamed from: b */
    public StreamReader f14406b;

    /* renamed from: c */
    public boolean f14407c;

    static {
        C4441a aVar = C4441a.f14384a;
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m8028a() {
        return new Extractor[]{new OggExtractor()};
    }

    /* renamed from: b */
    public final boolean m8026b(ExtractorInput hVar) throws IOException, InterruptedException {
        OggPageHeader fVar = new OggPageHeader();
        if (fVar.m8018a(hVar, true) && (fVar.f14415b & 2) == 2) {
            int min = Math.min(fVar.f14419f, 8);
            ParsableByteArray vVar = new ParsableByteArray(min);
            hVar.mo8295a(vVar.f16474a, 0, min);
            m8027a(vVar);
            if (FlacReader.m8031c(vVar)) {
                this.f14406b = new FlacReader();
            } else {
                m8027a(vVar);
                if (VorbisReader.m7991c(vVar)) {
                    this.f14406b = new VorbisReader();
                } else {
                    m8027a(vVar);
                    if (OpusReader.m8015b(vVar)) {
                        this.f14406b = new OpusReader();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        try {
            return m8026b(hVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14405a = iVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        StreamReader iVar = this.f14406b;
        if (iVar != null) {
            iVar.m8013a(j, j2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        if (this.f14406b == null) {
            if (m8026b(hVar)) {
                hVar.mo8290c();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f14407c) {
            TrackOutput a = this.f14405a.mo7098a(0, 1);
            this.f14405a.mo7100a();
            this.f14406b.m8010a(this.f14405a, a);
            this.f14407c = true;
        }
        return this.f14406b.m8011a(hVar, nVar);
    }

    /* renamed from: a */
    public static ParsableByteArray m8027a(ParsableByteArray vVar) {
        vVar.m6115e(0);
        return vVar;
    }
}
