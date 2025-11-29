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
    private static final int f16048b = 2;

    /* renamed from: c */
    private static final int f16049c = 7;

    /* renamed from: d */
    private static final int f16050d = 8;

    /* renamed from: e */
    private static final int f16051e = 10;

    /* renamed from: f */
    private static final int f16052f = 0;

    /* renamed from: g */
    private static final int f16053g = 1;

    /* renamed from: h */
    private static final int[] f16054h = {5512, 11025, 22050, 44100};

    /* renamed from: i */
    private boolean f16055i;

    /* renamed from: j */
    private boolean f16056j;

    /* renamed from: k */
    private int f16057k;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo25692a() {
    }

    public AudioTagPayloadReader(TrackOutput oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo25691a(ParsableByteArray qVar) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f16055i) {
            int h = qVar.m22767h();
            this.f16057k = (h >> 4) & 15;
            int i = this.f16057k;
            if (i == 2) {
                this.f16047a.mo23968a(Format.m26365a(null, MimeTypes.f20472t, null, -1, -1, 1, f16054h[(h >> 2) & 3], null, null, 0, null));
                this.f16056j = true;
            } else if (i == 7 || i == 8) {
                this.f16047a.mo23968a(Format.m26367a((String) null, this.f16057k == 7 ? MimeTypes.f20476x : MimeTypes.f20477y, (String) null, -1, -1, 1, 8000, (h & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f16056j = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f16057k);
            }
            this.f16055i = true;
        } else {
            qVar.m22773d(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo25690a(ParsableByteArray qVar, long j) throws ParserException {
        if (this.f16057k == 2) {
            int b = qVar.m22778b();
            this.f16047a.mo23961a(qVar, b);
            this.f16047a.mo23972a(j, 1, b, 0, null);
            return;
        }
        int h = qVar.m22767h();
        if (h == 0 && !this.f16056j) {
            byte[] bArr = new byte[qVar.m22778b()];
            qVar.m22779a(bArr, 0, bArr.length);
            Pair<Integer, Integer> a = CodecSpecificDataUtil.m22882a(bArr);
            this.f16047a.mo23968a(Format.m26365a(null, MimeTypes.f20470r, null, -1, -1, ((Integer) a.second).intValue(), ((Integer) a.first).intValue(), Collections.singletonList(bArr), null, 0, null));
            this.f16056j = true;
        } else if (this.f16057k != 10 || h == 1) {
            int b2 = qVar.m22778b();
            this.f16047a.mo23961a(qVar, b2);
            this.f16047a.mo23972a(j, 1, b2, 0, null);
        }
    }
}
