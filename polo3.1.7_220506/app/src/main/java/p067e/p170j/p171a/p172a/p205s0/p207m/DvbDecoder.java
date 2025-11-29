package p067e.p170j.p171a.p172a.p205s0.p207m;

import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.m.a */
/* loaded from: classes.dex */
public final class DvbDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final DvbParser f15851n;

    public DvbDecoder(List<byte[]> list) {
        super("DvbDecoder");
        ParsableByteArray vVar = new ParsableByteArray(list.get(0));
        this.f15851n = new DvbParser(vVar.m6132A(), vVar.m6132A());
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public DvbSubtitle mo6694a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f15851n.m6868a();
        }
        return new DvbSubtitle(this.f15851n.m6860a(bArr, i));
    }
}
