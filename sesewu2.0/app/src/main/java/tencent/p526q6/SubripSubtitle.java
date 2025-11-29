package tencent.p526q6;

import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.q6.b */
/* loaded from: classes.dex */
public final class SubripSubtitle implements Subtitle {

    /* renamed from: a */
    public final Cue[] f17751a;

    /* renamed from: b */
    public final long[] f17752b;

    public SubripSubtitle(Cue[] bVarArr, long[] jArr) {
        this.f17751a = bVarArr;
        this.f17752b = jArr;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        int b = C6958m0.m627b(this.f17752b, j, false, false);
        if (b < this.f17752b.length) {
            return b;
        }
        return -1;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        boolean z = true;
        C5817h0.m2460f(i >= 0);
        if (i >= this.f17752b.length) {
            z = false;
        }
        C5817h0.m2460f(z);
        return this.f17752b[i];
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        int f = C6958m0.m623f(this.f17752b, j, true, false);
        if (f != -1) {
            Cue[] bVarArr = this.f17751a;
            if (bVarArr[f] != Cue.f12563r) {
                return Collections.singletonList(bVarArr[f]);
            }
        }
        return Collections.emptyList();
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return this.f17752b.length;
    }
}
