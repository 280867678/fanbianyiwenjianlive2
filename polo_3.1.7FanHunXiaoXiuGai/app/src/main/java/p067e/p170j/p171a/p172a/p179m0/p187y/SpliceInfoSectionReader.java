package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.a0 */
/* loaded from: classes.dex */
public final class SpliceInfoSectionReader implements SectionPayloadReader {

    /* renamed from: a */
    public TimestampAdjuster f14470a;

    /* renamed from: b */
    public TrackOutput f14471b;

    /* renamed from: c */
    public boolean f14472c;

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.SectionPayloadReader
    /* renamed from: a */
    public void mo7813a(TimestampAdjuster f0Var, ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        this.f14470a = f0Var;
        dVar.m7940a();
        this.f14471b = iVar.mo7098a(dVar.m7938c(), 4);
        this.f14471b.mo7242a(Format.m19257a(dVar.m7939b(), "application/x-scte35", (String) null, -1, (DrmInitData) null));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.SectionPayloadReader
    /* renamed from: a */
    public void mo7812a(ParsableByteArray vVar) {
        if (!this.f14472c) {
            if (this.f14470a.m6321c() != -9223372036854775807L) {
                this.f14471b.mo7242a(Format.m19266a(null, "application/x-scte35", this.f14470a.m6321c()));
                this.f14472c = true;
            } else {
                return;
            }
        }
        int a = vVar.m6129a();
        this.f14471b.mo7421a(vVar, a);
        this.f14471b.mo7426a(this.f14470a.m6323b(), 1, a, 0, null);
    }
}
