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

/* renamed from: e.j.a.a.m0.y.g0 */
/* loaded from: classes.dex */
public final class UserDataReader {

    /* renamed from: a */
    public final List<Format> f14557a;

    /* renamed from: b */
    public final TrackOutput[] f14558b;

    public UserDataReader(List<Format> list) {
        this.f14557a = list;
        this.f14558b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m7923a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        for (int i = 0; i < this.f14558b.length; i++) {
            dVar.m7940a();
            TrackOutput a = iVar.mo7098a(dVar.m7938c(), 3);
            Format format = this.f14557a.get(i);
            String str = format.f3250h;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            Assertions.m6342a(z, "Invalid closed caption mime type provided: " + str);
            a.mo7242a(Format.m19260a(dVar.m7939b(), str, null, -1, format.f3268z, format.f3241A, format.f3242B, null, RecyclerView.FOREVER_NS, format.f3252j));
            this.f14558b[i] = a;
        }
    }

    /* renamed from: a */
    public void m7924a(long j, ParsableByteArray vVar) {
        if (vVar.m6129a() >= 9) {
            int i = vVar.m6110i();
            int i2 = vVar.m6110i();
            int u = vVar.m6098u();
            if (i == 434 && i2 == CeaUtil.f15850a && u == 3) {
                CeaUtil.m6869b(j, vVar, this.f14558b);
            }
        }
    }
}
