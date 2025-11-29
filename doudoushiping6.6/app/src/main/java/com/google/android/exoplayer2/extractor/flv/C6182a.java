package com.google.android.exoplayer2.extractor.flv;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.C6818d;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import com.tencent.ugc.TXRecordCommon;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.flv.a */
/* loaded from: classes4.dex */
final class C6182a extends TagPayloadReader {

    /* renamed from: b */
    private static final int f18863b = 2;

    /* renamed from: c */
    private static final int f18864c = 7;

    /* renamed from: d */
    private static final int f18865d = 8;

    /* renamed from: e */
    private static final int f18866e = 10;

    /* renamed from: f */
    private static final int f18867f = 0;

    /* renamed from: g */
    private static final int f18868g = 1;

    /* renamed from: h */
    private static final int[] f18869h = {5512, 11025, 22050, TXRecordCommon.AUDIO_SAMPLERATE_44100};

    /* renamed from: i */
    private boolean f18870i;

    /* renamed from: j */
    private boolean f18871j;

    /* renamed from: k */
    private int f18872k;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo50305a() {
    }

    public C6182a(AbstractC6234o oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo50304a(C6836r rVar) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f18870i) {
            int h = rVar.m47588h();
            this.f18872k = (h >> 4) & 15;
            int i = this.f18872k;
            if (i == 2) {
                this.f18862a.mo48808a(Format.m51130a(null, "audio/mpeg", null, -1, -1, 1, f18869h[(h >> 2) & 3], null, null, 0, null));
                this.f18871j = true;
            } else if (i == 7 || i == 8) {
                this.f18862a.mo48808a(Format.m51132a((String) null, this.f18872k == 7 ? C6828n.f22595x : C6828n.f22596y, (String) null, -1, -1, 1, 8000, (h & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f18871j = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f18872k);
            }
            this.f18870i = true;
        } else {
            rVar.m47594d(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo50303a(C6836r rVar, long j) throws ParserException {
        if (this.f18872k == 2) {
            int b = rVar.m47599b();
            this.f18862a.mo48801a(rVar, b);
            this.f18862a.mo48812a(j, 1, b, 0, null);
            return;
        }
        int h = rVar.m47588h();
        if (h == 0 && !this.f18871j) {
            byte[] bArr = new byte[rVar.m47599b()];
            rVar.m47600a(bArr, 0, bArr.length);
            Pair<Integer, Integer> a = C6818d.m47705a(bArr);
            this.f18862a.mo48808a(Format.m51130a(null, C6828n.f22589r, null, -1, -1, ((Integer) a.second).intValue(), ((Integer) a.first).intValue(), Collections.singletonList(bArr), null, 0, null));
            this.f18871j = true;
        } else if (this.f18872k != 10 || h == 1) {
            int b2 = rVar.m47599b();
            this.f18862a.mo48801a(rVar, b2);
            this.f18862a.mo48812a(j, 1, b2, 0, null);
        }
    }
}
