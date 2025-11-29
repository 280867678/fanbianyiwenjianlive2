package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.p */
/* loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableByteArray f14698a = new ParsableByteArray(10);

    /* renamed from: b */
    public TrackOutput f14699b;

    /* renamed from: c */
    public boolean f14700c;

    /* renamed from: d */
    public long f14701d;

    /* renamed from: e */
    public int f14702e;

    /* renamed from: f */
    public int f14703f;

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        this.f14700c = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
        int i;
        if (this.f14700c && (i = this.f14702e) != 0 && this.f14703f == i) {
            this.f14699b.mo7426a(this.f14701d, 1, i, 0, null);
            this.f14700c = false;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14699b = iVar.mo7098a(dVar.m7938c(), 4);
        this.f14699b.mo7242a(Format.m19257a(dVar.m7939b(), "application/id3", (String) null, -1, (DrmInitData) null));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        if ((i & 4) != 0) {
            this.f14700c = true;
            this.f14701d = j;
            this.f14702e = 0;
            this.f14703f = 0;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        if (this.f14700c) {
            int a = vVar.m6129a();
            int i = this.f14703f;
            if (i < 10) {
                int min = Math.min(a, 10 - i);
                System.arraycopy(vVar.f16474a, vVar.m6120c(), this.f14698a.f16474a, this.f14703f, min);
                if (this.f14703f + min == 10) {
                    this.f14698a.m6115e(0);
                    if (73 == this.f14698a.m6098u() && 68 == this.f14698a.m6098u() && 51 == this.f14698a.m6098u()) {
                        this.f14698a.m6113f(3);
                        this.f14702e = this.f14698a.m6099t() + 10;
                    } else {
                        C4646o.m6182d("Id3Reader", "Discarding invalid ID3 tag");
                        this.f14700c = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(a, this.f14702e - this.f14703f);
            this.f14699b.mo7421a(vVar, min2);
            this.f14703f += min2;
        }
    }
}
