package p067e.p170j.p171a.p172a.p179m0.p181s;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import io.agora.rtc.audio.AudioManagerAndroid;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.s.b */
/* loaded from: classes.dex */
public final class AudioTagPayloadReader extends TagPayloadReader {

    /* renamed from: e */
    public static final int[] f13907e = {5512, 11025, 22050, AudioManagerAndroid.DEFAULT_SAMPLING_RATE};

    /* renamed from: b */
    public boolean f13908b;

    /* renamed from: c */
    public boolean f13909c;

    /* renamed from: d */
    public int f13910d;

    public AudioTagPayloadReader(TrackOutput qVar) {
        super(qVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public boolean mo8250a(ParsableByteArray vVar) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f13908b) {
            int u = vVar.m6098u();
            this.f13910d = (u >> 4) & 15;
            int i = this.f13910d;
            if (i == 2) {
                this.f3358a.mo7242a(Format.m19261a((String) null, "audio/mpeg", (String) null, -1, -1, 1, f13907e[(u >> 2) & 3], (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f13909c = true;
            } else if (i == 7 || i == 8) {
                this.f3358a.mo7242a(Format.m19262a((String) null, this.f13910d == 7 ? "audio/g711-alaw" : "audio/g711-mlaw", (String) null, -1, -1, 1, 8000, (u & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f13909c = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f13910d);
            }
            this.f13908b = true;
        } else {
            vVar.m6113f(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public void mo8249b(ParsableByteArray vVar, long j) throws ParserException {
        if (this.f13910d == 2) {
            int a = vVar.m6129a();
            this.f3358a.mo7421a(vVar, a);
            this.f3358a.mo7426a(j, 1, a, 0, null);
            return;
        }
        int u = vVar.m6098u();
        if (u == 0 && !this.f13909c) {
            byte[] bArr = new byte[vVar.m6129a()];
            vVar.m6123a(bArr, 0, bArr.length);
            Pair<Integer, Integer> a2 = CodecSpecificDataUtil.m6303a(bArr);
            this.f3358a.mo7242a(Format.m19261a((String) null, "audio/mp4a-latm", (String) null, -1, -1, ((Integer) a2.second).intValue(), ((Integer) a2.first).intValue(), Collections.singletonList(bArr), (DrmInitData) null, 0, (String) null));
            this.f13909c = true;
        } else if (this.f13910d != 10 || u == 1) {
            int a3 = vVar.m6129a();
            this.f3358a.mo7421a(vVar, a3);
            this.f3358a.mo7426a(j, 1, a3, 0, null);
        }
    }
}
