package e.j.a.a.m0.s;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import e.j.a.a.m0.q;
import e.j.a.a.w0.h;
import e.j.a.a.w0.v;
import io.agora.rtc.audio.AudioManagerAndroid;
import java.util.Collections;
import java.util.List;

/* compiled from: AudioTagPayloadReader.java */
/* loaded from: classes.dex */
public final class b extends TagPayloadReader {

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f9262e = {5512, 11025, 22050, AudioManagerAndroid.DEFAULT_SAMPLING_RATE};

    /* renamed from: b  reason: collision with root package name */
    public boolean f9263b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9264c;

    /* renamed from: d  reason: collision with root package name */
    public int f9265d;

    public b(q qVar) {
        super(qVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean a(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f9263b) {
            int u = vVar.u();
            this.f9265d = (u >> 4) & 15;
            int i2 = this.f9265d;
            if (i2 == 2) {
                this.f2421a.a(Format.a((String) null, "audio/mpeg", (String) null, -1, -1, 1, f9262e[(u >> 2) & 3], (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f9264c = true;
            } else if (i2 == 7 || i2 == 8) {
                this.f2421a.a(Format.a((String) null, this.f9265d == 7 ? "audio/g711-alaw" : "audio/g711-mlaw", (String) null, -1, -1, 1, 8000, (u & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f9264c = true;
            } else if (i2 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f9265d);
            }
            this.f9263b = true;
        } else {
            vVar.f(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void b(v vVar, long j) throws ParserException {
        if (this.f9265d == 2) {
            int a2 = vVar.a();
            this.f2421a.a(vVar, a2);
            this.f2421a.a(j, 1, a2, 0, null);
            return;
        }
        int u = vVar.u();
        if (u == 0 && !this.f9264c) {
            byte[] bArr = new byte[vVar.a()];
            vVar.a(bArr, 0, bArr.length);
            Pair<Integer, Integer> a3 = h.a(bArr);
            this.f2421a.a(Format.a((String) null, "audio/mp4a-latm", (String) null, -1, -1, ((Integer) a3.second).intValue(), ((Integer) a3.first).intValue(), Collections.singletonList(bArr), (DrmInitData) null, 0, (String) null));
            this.f9264c = true;
        } else if (this.f9265d != 10 || u == 1) {
            int a4 = vVar.a();
            this.f2421a.a(vVar, a4);
            this.f2421a.a(j, 1, a4, 0, null);
        }
    }
}
