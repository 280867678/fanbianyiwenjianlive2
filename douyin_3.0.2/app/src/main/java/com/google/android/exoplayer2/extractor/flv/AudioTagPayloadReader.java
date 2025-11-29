package com.google.android.exoplayer2.extractor.flv;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.flv.a */
/* loaded from: classes.dex */
final class AudioTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    private static final int f14022b = 2;

    /* renamed from: c */
    private static final int f14023c = 7;

    /* renamed from: d */
    private static final int f14024d = 8;

    /* renamed from: e */
    private static final int f14025e = 10;

    /* renamed from: f */
    private static final int f14026f = 0;

    /* renamed from: g */
    private static final int f14027g = 1;

    /* renamed from: h */
    private static final int[] f14028h = {5512, 11025, 22050, 44100};

    /* renamed from: i */
    private boolean f14029i;

    /* renamed from: j */
    private boolean f14030j;

    /* renamed from: k */
    private int f14031k;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo23107a() {
    }

    public AudioTagPayloadReader(TrackOutput oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo23106a(ParsableByteArray qVar) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f14029i) {
            int h = qVar.m20182h();
            this.f14031k = (h >> 4) & 15;
            int i = this.f14031k;
            if (i == 2) {
                this.f14021a.mo21383a(Format.m23780a(null, MimeTypes.f18446t, null, -1, -1, 1, f14028h[(h >> 2) & 3], null, null, 0, null));
                this.f14030j = true;
            } else if (i == 7 || i == 8) {
                this.f14021a.mo21383a(Format.m23782a((String) null, this.f14031k == 7 ? MimeTypes.f18450x : MimeTypes.f18451y, (String) null, -1, -1, 1, 8000, (h & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f14030j = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f14031k);
            }
            this.f14029i = true;
        } else {
            qVar.m20188d(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo23105a(ParsableByteArray qVar, long j) throws ParserException {
        if (this.f14031k == 2) {
            int b = qVar.m20193b();
            this.f14021a.mo21376a(qVar, b);
            this.f14021a.mo21387a(j, 1, b, 0, null);
            return;
        }
        int h = qVar.m20182h();
        if (h == 0 && !this.f14030j) {
            byte[] bArr = new byte[qVar.m20193b()];
            qVar.m20194a(bArr, 0, bArr.length);
            Pair<Integer, Integer> a = CodecSpecificDataUtil.m20297a(bArr);
            this.f14021a.mo21383a(Format.m23780a(null, MimeTypes.f18444r, null, -1, -1, ((Integer) a.second).intValue(), ((Integer) a.first).intValue(), Collections.singletonList(bArr), null, 0, null));
            this.f14030j = true;
        } else if (this.f14031k != 10 || h == 1) {
            int b2 = qVar.m20193b();
            this.f14021a.mo21376a(qVar, b2);
            this.f14021a.mo21387a(j, 1, b2, 0, null);
        }
    }
}
