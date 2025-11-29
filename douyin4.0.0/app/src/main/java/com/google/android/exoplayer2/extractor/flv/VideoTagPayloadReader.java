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
    private static final int f16095b = 7;

    /* renamed from: c */
    private static final int f16096c = 1;

    /* renamed from: d */
    private static final int f16097d = 5;

    /* renamed from: e */
    private static final int f16098e = 0;

    /* renamed from: f */
    private static final int f16099f = 1;

    /* renamed from: g */
    private final ParsableByteArray f16100g = new ParsableByteArray(NalUnitUtil.f20482a);

    /* renamed from: h */
    private final ParsableByteArray f16101h = new ParsableByteArray(4);

    /* renamed from: i */
    private int f16102i;

    /* renamed from: j */
    private boolean f16103j;

    /* renamed from: k */
    private int f16104k;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo25692a() {
    }

    public VideoTagPayloadReader(TrackOutput oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo25691a(ParsableByteArray qVar) throws TagPayloadReader.UnsupportedFormatException {
        int h = qVar.m22767h();
        int i = (h >> 4) & 15;
        int i2 = h & 15;
        if (i2 == 7) {
            this.f16104k = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo25690a(ParsableByteArray qVar, long j) throws ParserException {
        int h = qVar.m22767h();
        long n = j + (qVar.m22761n() * 1000);
        if (h == 0 && !this.f16103j) {
            ParsableByteArray qVar2 = new ParsableByteArray(new byte[qVar.m22778b()]);
            qVar.m22779a(qVar2.f20508a, 0, qVar.m22778b());
            AvcConfig a = AvcConfig.m22682a(qVar2);
            this.f16102i = a.f20564b;
            this.f16047a.mo23968a(Format.m26371a((String) null, MimeTypes.f20460h, (String) null, -1, -1, a.f20565c, a.f20566d, -1.0f, a.f20563a, -1, a.f20567e, (DrmInitData) null));
            this.f16103j = true;
        } else if (h == 1 && this.f16103j) {
            byte[] bArr = this.f16101h.f20508a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.f16102i;
            int i2 = 0;
            while (qVar.m22778b() > 0) {
                qVar.m22779a(this.f16101h.f20508a, i, this.f16102i);
                this.f16101h.m22775c(0);
                int y = this.f16101h.m22750y();
                this.f16100g.m22775c(0);
                this.f16047a.mo23961a(this.f16100g, 4);
                this.f16047a.mo23961a(qVar, y);
                i2 = i2 + 4 + y;
            }
            this.f16047a.mo23972a(n, this.f16104k == 1 ? 1 : 0, i2, 0, null);
        }
    }
}
