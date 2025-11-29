package p067e.p170j.p171a.p172a.p179m0.p188z;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.m0.z.b */
/* loaded from: classes.dex */
public final class WavExtractor implements Extractor {

    /* renamed from: a */
    public ExtractorOutput f14791a;

    /* renamed from: b */
    public TrackOutput f14792b;

    /* renamed from: c */
    public WavHeader f14793c;

    /* renamed from: d */
    public int f14794d;

    /* renamed from: e */
    public int f14795e;

    static {
        C4472a aVar = C4472a.f14790a;
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m7805a() {
        return new Extractor[]{new WavExtractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        return WavHeaderReader.m7792a(hVar) != null;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14791a = iVar;
        this.f14792b = iVar.mo7098a(0, 1);
        this.f14793c = null;
        iVar.mo7100a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14795e = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        if (this.f14793c == null) {
            this.f14793c = WavHeaderReader.m7792a(hVar);
            WavHeader cVar = this.f14793c;
            if (cVar != null) {
                this.f14792b.mo7242a(Format.m19262a((String) null, "audio/raw", (String) null, cVar.m7799d(), 32768, this.f14793c.m7795h(), this.f14793c.m7794i(), this.f14793c.m7796g(), (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f14794d = this.f14793c.m7798e();
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (!this.f14793c.m7793j()) {
            WavHeaderReader.m7791a(hVar, this.f14793c);
            this.f14791a.mo7091a(this.f14793c);
        }
        long f = this.f14793c.m7797f();
        Assertions.m6341b(f != -1);
        long position = f - hVar.getPosition();
        if (position <= 0) {
            return -1;
        }
        int a = this.f14792b.mo7423a(hVar, (int) Math.min(32768 - this.f14795e, position), true);
        if (a != -1) {
            this.f14795e += a;
        }
        int i = this.f14795e / this.f14794d;
        if (i > 0) {
            long a2 = this.f14793c.m7804a(hVar.getPosition() - this.f14795e);
            int i2 = i * this.f14794d;
            this.f14795e -= i2;
            this.f14792b.mo7426a(a2, 1, i2, this.f14795e, null);
        }
        return a == -1 ? -1 : 0;
    }
}
