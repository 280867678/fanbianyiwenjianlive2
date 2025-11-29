package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.MpegAudioHeader;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.r */
/* loaded from: classes.dex */
public final class MpegAudioReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableByteArray f14724a;

    /* renamed from: b */
    public final MpegAudioHeader f14725b;

    /* renamed from: c */
    public final String f14726c;

    /* renamed from: d */
    public String f14727d;

    /* renamed from: e */
    public TrackOutput f14728e;

    /* renamed from: f */
    public int f14729f;

    /* renamed from: g */
    public int f14730g;

    /* renamed from: h */
    public boolean f14731h;

    /* renamed from: i */
    public boolean f14732i;

    /* renamed from: j */
    public long f14733j;

    /* renamed from: k */
    public int f14734k;

    /* renamed from: l */
    public long f14735l;

    public MpegAudioReader() {
        this(null);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        this.f14729f = 0;
        this.f14730g = 0;
        this.f14732i = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    /* renamed from: b */
    public final void m7850b(ParsableByteArray vVar) {
        byte[] bArr = vVar.f16474a;
        int d = vVar.m6118d();
        for (int c = vVar.m6120c(); c < d; c++) {
            boolean z = (bArr[c] & Constants.UNKNOWN) == 255;
            boolean z2 = this.f14732i && (bArr[c] & 224) == 224;
            this.f14732i = z;
            if (z2) {
                vVar.m6115e(c + 1);
                this.f14732i = false;
                this.f14724a.f16474a[1] = bArr[c];
                this.f14730g = 2;
                this.f14729f = 1;
                return;
            }
        }
        vVar.m6115e(d);
    }

    /* renamed from: c */
    public final void m7849c(ParsableByteArray vVar) {
        int min = Math.min(vVar.m6129a(), this.f14734k - this.f14730g);
        this.f14728e.mo7421a(vVar, min);
        this.f14730g += min;
        int i = this.f14730g;
        int i2 = this.f14734k;
        if (i >= i2) {
            this.f14728e.mo7426a(this.f14735l, 1, i2, 0, null);
            this.f14735l += this.f14733j;
            this.f14730g = 0;
            this.f14729f = 0;
        }
    }

    /* renamed from: d */
    public final void m7848d(ParsableByteArray vVar) {
        int min = Math.min(vVar.m6129a(), 4 - this.f14730g);
        vVar.m6123a(this.f14724a.f16474a, this.f14730g, min);
        this.f14730g += min;
        if (this.f14730g >= 4) {
            this.f14724a.m6115e(0);
            if (!MpegAudioHeader.m8282a(this.f14724a.m6110i(), this.f14725b)) {
                this.f14730g = 0;
                this.f14729f = 1;
                return;
            }
            MpegAudioHeader mVar = this.f14725b;
            this.f14734k = mVar.f13868c;
            if (!this.f14731h) {
                int i = mVar.f13869d;
                this.f14733j = (mVar.f13872g * 1000000) / i;
                this.f14728e.mo7242a(Format.m19261a(this.f14727d, mVar.f13867b, (String) null, -1, 4096, mVar.f13870e, i, (List<byte[]>) null, (DrmInitData) null, 0, this.f14726c));
                this.f14731h = true;
            }
            this.f14724a.m6115e(0);
            this.f14728e.mo7421a(this.f14724a, 4);
            this.f14729f = 2;
        }
    }

    public MpegAudioReader(String str) {
        this.f14729f = 0;
        this.f14724a = new ParsableByteArray(4);
        this.f14724a.f16474a[0] = -1;
        this.f14725b = new MpegAudioHeader();
        this.f14726c = str;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14727d = dVar.m7939b();
        this.f14728e = iVar.mo7098a(dVar.m7938c(), 1);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14735l = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        while (vVar.m6129a() > 0) {
            int i = this.f14729f;
            if (i == 0) {
                m7850b(vVar);
            } else if (i == 1) {
                m7848d(vVar);
            } else if (i == 2) {
                m7849c(vVar);
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
