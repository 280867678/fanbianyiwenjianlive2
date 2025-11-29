package p067e.p170j.p171a.p172a.p179m0.p186x;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.x.a */
/* loaded from: classes.dex */
public final class RawCcExtractor implements Extractor {

    /* renamed from: i */
    public static final int f14460i = C4643i0.m6238b("RCC\u0001");

    /* renamed from: a */
    public final Format f14461a;

    /* renamed from: c */
    public TrackOutput f14463c;

    /* renamed from: e */
    public int f14465e;

    /* renamed from: f */
    public long f14466f;

    /* renamed from: g */
    public int f14467g;

    /* renamed from: h */
    public int f14468h;

    /* renamed from: b */
    public final ParsableByteArray f14462b = new ParsableByteArray(9);

    /* renamed from: d */
    public int f14464d = 0;

    public RawCcExtractor(Format format) {
        this.f14461a = format;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        iVar.mo7091a(new SeekMap.C4410b(-9223372036854775807L));
        this.f14463c = iVar.mo7098a(0, 3);
        iVar.mo7100a();
        this.f14463c.mo7242a(this.f14461a);
    }

    /* renamed from: b */
    public final boolean m7979b(ExtractorInput hVar) throws IOException, InterruptedException {
        this.f14462b.m6130C();
        if (!hVar.mo8294a(this.f14462b.f16474a, 0, 8, true)) {
            return false;
        }
        if (this.f14462b.m6110i() == f14460i) {
            this.f14465e = this.f14462b.m6098u();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    /* renamed from: c */
    public final void m7978c(ExtractorInput hVar) throws IOException, InterruptedException {
        while (this.f14467g > 0) {
            this.f14462b.m6130C();
            hVar.readFully(this.f14462b.f16474a, 0, 3);
            this.f14463c.mo7421a(this.f14462b, 3);
            this.f14468h += 3;
            this.f14467g--;
        }
        int i = this.f14468h;
        if (i > 0) {
            this.f14463c.mo7426a(this.f14466f, 1, i, 0, null);
        }
    }

    /* renamed from: d */
    public final boolean m7977d(ExtractorInput hVar) throws IOException, InterruptedException {
        this.f14462b.m6130C();
        int i = this.f14465e;
        if (i == 0) {
            if (!hVar.mo8294a(this.f14462b.f16474a, 0, 5, true)) {
                return false;
            }
            this.f14466f = (this.f14462b.m6096w() * 1000) / 45;
        } else if (i != 1) {
            throw new ParserException("Unsupported version number: " + this.f14465e);
        } else if (!hVar.mo8294a(this.f14462b.f16474a, 0, 9, true)) {
            return false;
        } else {
            this.f14466f = this.f14462b.m6102q();
        }
        this.f14467g = this.f14462b.m6098u();
        this.f14468h = 0;
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        this.f14462b.m6130C();
        hVar.mo8295a(this.f14462b.f16474a, 0, 8);
        return this.f14462b.m6110i() == f14460i;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f14464d;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        m7978c(hVar);
                        this.f14464d = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                } else if (m7977d(hVar)) {
                    this.f14464d = 2;
                } else {
                    this.f14464d = 0;
                    return -1;
                }
            } else if (!m7979b(hVar)) {
                return -1;
            } else {
                this.f14464d = 1;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14464d = 0;
    }
}
