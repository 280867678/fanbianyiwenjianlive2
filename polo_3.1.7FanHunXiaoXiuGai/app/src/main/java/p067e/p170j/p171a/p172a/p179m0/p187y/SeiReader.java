package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p205s0.p206l.CeaUtil;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.z */
/* loaded from: classes.dex */
public final class SeiReader {

    /* renamed from: a */
    public final List<Format> f14788a;

    /* renamed from: b */
    public final TrackOutput[] f14789b;

    public SeiReader(List<Format> list) {
        this.f14788a = list;
        this.f14789b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m7807a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        for (int i = 0; i < this.f14789b.length; i++) {
            dVar.m7940a();
            TrackOutput a = iVar.mo7098a(dVar.m7938c(), 3);
            Format format = this.f14788a.get(i);
            String str = format.f3250h;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            Assertions.m6342a(z, "Invalid closed caption mime type provided: " + str);
            String str2 = format.f3244b;
            if (str2 == null) {
                str2 = dVar.m7939b();
            }
            a.mo7242a(Format.m19260a(str2, str, null, -1, format.f3268z, format.f3241A, format.f3242B, null, RecyclerView.FOREVER_NS, format.f3252j));
            this.f14789b[i] = a;
        }
    }

    /* renamed from: a */
    public void m7808a(long j, ParsableByteArray vVar) {
        CeaUtil.m6871a(j, vVar, this.f14789b);
    }
}
