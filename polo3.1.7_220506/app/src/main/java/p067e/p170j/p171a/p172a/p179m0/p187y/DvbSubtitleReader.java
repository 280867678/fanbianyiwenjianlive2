package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.k */
/* loaded from: classes.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final List<TsPayloadReader.C4460a> f14594a;

    /* renamed from: b */
    public final TrackOutput[] f14595b;

    /* renamed from: c */
    public boolean f14596c;

    /* renamed from: d */
    public int f14597d;

    /* renamed from: e */
    public int f14598e;

    /* renamed from: f */
    public long f14599f;

    public DvbSubtitleReader(List<TsPayloadReader.C4460a> list) {
        this.f14594a = list;
        this.f14595b = new TrackOutput[list.size()];
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        this.f14596c = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
        if (this.f14596c) {
            for (TrackOutput qVar : this.f14595b) {
                qVar.mo7426a(this.f14599f, 1, this.f14598e, 0, null);
            }
            this.f14596c = false;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        for (int i = 0; i < this.f14595b.length; i++) {
            TsPayloadReader.C4460a aVar = this.f14594a.get(i);
            dVar.m7940a();
            TrackOutput a = iVar.mo7098a(dVar.m7938c(), 3);
            a.mo7242a(Format.m19258a(dVar.m7939b(), "application/dvbsubs", (String) null, -1, 0, Collections.singletonList(aVar.f14521b), aVar.f14520a, (DrmInitData) null));
            this.f14595b[i] = a;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        if ((i & 4) != 0) {
            this.f14596c = true;
            this.f14599f = j;
            this.f14598e = 0;
            this.f14597d = 2;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        TrackOutput[] qVarArr;
        if (!this.f14596c) {
            return;
        }
        if (this.f14597d != 2 || m7896a(vVar, 32)) {
            if (this.f14597d != 1 || m7896a(vVar, 0)) {
                int c = vVar.m6120c();
                int a = vVar.m6129a();
                for (TrackOutput qVar : this.f14595b) {
                    vVar.m6115e(c);
                    qVar.mo7421a(vVar, a);
                }
                this.f14598e += a;
            }
        }
    }

    /* renamed from: a */
    public final boolean m7896a(ParsableByteArray vVar, int i) {
        if (vVar.m6129a() == 0) {
            return false;
        }
        if (vVar.m6098u() != i) {
            this.f14596c = false;
        }
        this.f14597d--;
        return this.f14596c;
    }
}
