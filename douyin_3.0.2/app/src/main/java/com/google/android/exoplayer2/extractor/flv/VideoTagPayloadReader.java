package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.video.AvcConfig;

/* renamed from: com.google.android.exoplayer2.extractor.flv.d */
/* loaded from: classes.dex */
final class VideoTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    private static final int f14069b = 7;

    /* renamed from: c */
    private static final int f14070c = 1;

    /* renamed from: d */
    private static final int f14071d = 5;

    /* renamed from: e */
    private static final int f14072e = 0;

    /* renamed from: f */
    private static final int f14073f = 1;

    /* renamed from: g */
    private final ParsableByteArray f14074g = new ParsableByteArray(NalUnitUtil.f18456a);

    /* renamed from: h */
    private final ParsableByteArray f14075h = new ParsableByteArray(4);

    /* renamed from: i */
    private int f14076i;

    /* renamed from: j */
    private boolean f14077j;

    /* renamed from: k */
    private int f14078k;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo23107a() {
    }

    public VideoTagPayloadReader(TrackOutput oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo23106a(ParsableByteArray qVar) throws TagPayloadReader.UnsupportedFormatException {
        int h = qVar.m20182h();
        int i = (h >> 4) & 15;
        int i2 = h & 15;
        if (i2 == 7) {
            this.f14078k = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo23105a(ParsableByteArray qVar, long j) throws ParserException {
        int h = qVar.m20182h();
        long n = j + (qVar.m20176n() * 1000);
        if (h == 0 && !this.f14077j) {
            ParsableByteArray qVar2 = new ParsableByteArray(new byte[qVar.m20193b()]);
            qVar.m20194a(qVar2.f18482a, 0, qVar.m20193b());
            AvcConfig a = AvcConfig.m20097a(qVar2);
            this.f14076i = a.f18538b;
            this.f14021a.mo21383a(Format.m23786a((String) null, MimeTypes.f18434h, (String) null, -1, -1, a.f18539c, a.f18540d, -1.0f, a.f18537a, -1, a.f18541e, (DrmInitData) null));
            this.f14077j = true;
        } else if (h == 1 && this.f14077j) {
            byte[] bArr = this.f14075h.f18482a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.f14076i;
            int i2 = 0;
            while (qVar.m20193b() > 0) {
                qVar.m20194a(this.f14075h.f18482a, i, this.f14076i);
                this.f14075h.m20190c(0);
                int y = this.f14075h.m20165y();
                this.f14074g.m20190c(0);
                this.f14021a.mo21376a(this.f14074g, 4);
                this.f14021a.mo21376a(qVar, y);
                i2 = i2 + 4 + y;
            }
            this.f14021a.mo21387a(n, this.f14078k == 1 ? 1 : 0, i2, 0, null);
        }
    }
}
