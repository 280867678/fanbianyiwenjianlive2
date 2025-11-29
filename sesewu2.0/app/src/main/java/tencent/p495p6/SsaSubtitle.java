package tencent.p495p6;

import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.p6.d */
/* loaded from: classes.dex */
public final class SsaSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<List<Cue>> f17138a;

    /* renamed from: b */
    public final List<Long> f17139b;

    public SsaSubtitle(List<List<Cue>> list, List<Long> list2) {
        this.f17138a = list;
        this.f17139b = list2;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        int i;
        List<Long> list = this.f17139b;
        Long valueOf = Long.valueOf(j);
        int i2 = C6958m0.f26345a;
        int binarySearch = Collections.binarySearch(list, valueOf);
        if (binarySearch < 0) {
            i = ~binarySearch;
        } else {
            int size = list.size();
            do {
                binarySearch++;
                if (binarySearch >= size) {
                    break;
                }
            } while (list.get(binarySearch).compareTo(valueOf) == 0);
            i = binarySearch;
        }
        if (i < this.f17139b.size()) {
            return i;
        }
        return -1;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        boolean z = true;
        C5817h0.m2460f(i >= 0);
        if (i >= this.f17139b.size()) {
            z = false;
        }
        C5817h0.m2460f(z);
        return this.f17139b.get(i).longValue();
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        int d = C6958m0.m625d(this.f17139b, Long.valueOf(j), true, false);
        if (d == -1) {
            return Collections.emptyList();
        }
        return this.f17138a.get(d);
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return this.f17139b.size();
    }
}
