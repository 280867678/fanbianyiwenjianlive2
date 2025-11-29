package p067e.p170j.p171a.p172a.p205s0.p209o;

import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.s0.o.b */
/* loaded from: classes.dex */
public final class SsaSubtitle implements Subtitle {

    /* renamed from: b */
    public final Cue[] f15923b;

    /* renamed from: c */
    public final long[] f15924c;

    public SsaSubtitle(Cue[] bVarArr, long[] jArr) {
        this.f15923b = bVarArr;
        this.f15924c = jArr;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6685a(long j) {
        int a = C4643i0.m6248a(this.f15924c, j, false, false);
        if (a < this.f15924c.length) {
            return a;
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: b */
    public List<Cue> mo6684b(long j) {
        int b = C4643i0.m6235b(this.f15924c, j, true, false);
        if (b != -1) {
            Cue[] bVarArr = this.f15923b;
            if (bVarArr[b] != null) {
                return Collections.singletonList(bVarArr[b]);
            }
        }
        return Collections.emptyList();
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6687a() {
        return this.f15924c.length;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public long mo6686a(int i) {
        boolean z = true;
        Assertions.m6343a(i >= 0);
        if (i >= this.f15924c.length) {
            z = false;
        }
        Assertions.m6343a(z);
        return this.f15924c[i];
    }
}
