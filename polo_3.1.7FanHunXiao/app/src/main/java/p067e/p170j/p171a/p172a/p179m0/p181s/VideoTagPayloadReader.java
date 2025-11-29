package p067e.p170j.p171a.p172a.p179m0.p181s;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p220x0.AvcConfig;

/* renamed from: e.j.a.a.m0.s.e */
/* loaded from: classes.dex */
public final class VideoTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public final ParsableByteArray f13928b = new ParsableByteArray(NalUnitUtil.f16450a);

    /* renamed from: c */
    public final ParsableByteArray f13929c = new ParsableByteArray(4);

    /* renamed from: d */
    public int f13930d;

    /* renamed from: e */
    public boolean f13931e;

    /* renamed from: f */
    public int f13932f;

    public VideoTagPayloadReader(TrackOutput qVar) {
        super(qVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public boolean mo8250a(ParsableByteArray vVar) throws TagPayloadReader.UnsupportedFormatException {
        int u = vVar.m6098u();
        int i = (u >> 4) & 15;
        int i2 = u & 15;
        if (i2 == 7) {
            this.f13932f = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public void mo8249b(ParsableByteArray vVar, long j) throws ParserException {
        int u = vVar.m6098u();
        long j2 = j + (vVar.m6109j() * 1000);
        if (u == 0 && !this.f13931e) {
            ParsableByteArray vVar2 = new ParsableByteArray(new byte[vVar.m6129a()]);
            vVar.m6123a(vVar2.f16474a, 0, vVar.m6129a());
            AvcConfig b = AvcConfig.m6067b(vVar2);
            this.f13930d = b.f16503b;
            this.f3358a.mo7242a(Format.m19265a((String) null, "video/avc", (String) null, -1, -1, b.f16504c, b.f16505d, -1.0f, b.f16502a, -1, b.f16506e, (DrmInitData) null));
            this.f13931e = true;
        } else if (u == 1 && this.f13931e) {
            byte[] bArr = this.f13929c.f16474a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.f13930d;
            int i2 = 0;
            while (vVar.m6129a() > 0) {
                vVar.m6123a(this.f13929c.f16474a, i, this.f13930d);
                this.f13929c.m6115e(0);
                int y = this.f13929c.m6094y();
                this.f13928b.m6115e(0);
                this.f3358a.mo7421a(this.f13928b, 4);
                this.f3358a.mo7421a(vVar, y);
                i2 = i2 + 4 + y;
            }
            this.f3358a.mo7426a(j2, this.f13932f == 1 ? 1 : 0, i2, 0, null);
        }
    }
}
