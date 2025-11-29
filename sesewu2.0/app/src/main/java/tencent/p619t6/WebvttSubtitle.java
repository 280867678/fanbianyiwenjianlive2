package tencent.p619t6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.t6.k */
/* loaded from: classes.dex */
public final class WebvttSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<WebvttCueInfo> f20517a;

    /* renamed from: b */
    public final long[] f20518b;

    /* renamed from: c */
    public final long[] f20519c;

    public WebvttSubtitle(List<WebvttCueInfo> list) {
        this.f20517a = Collections.unmodifiableList(new ArrayList(list));
        this.f20518b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            WebvttCueInfo gVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f20518b;
            jArr[i2] = gVar.f20488b;
            jArr[i2 + 1] = gVar.f20489c;
        }
        long[] jArr2 = this.f20518b;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f20519c = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        int b = C6958m0.m627b(this.f20519c, j, false, false);
        if (b < this.f20519c.length) {
            return b;
        }
        return -1;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        boolean z = true;
        C5817h0.m2460f(i >= 0);
        if (i >= this.f20519c.length) {
            z = false;
        }
        C5817h0.m2460f(z);
        return this.f20519c[i];
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f20517a.size(); i++) {
            long[] jArr = this.f20518b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                WebvttCueInfo gVar = this.f20517a.get(i);
                Cue bVar = gVar.f20487a;
                if (bVar.f12568e == -3.4028235E38f) {
                    arrayList2.add(gVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, C5397b.f20465a);
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            Cue.C2844b a = ((WebvttCueInfo) arrayList2.get(i3)).f20487a.m7457a();
            a.f12585e = (-1) - i3;
            a.f12586f = 1;
            arrayList.add(a.m7456a());
        }
        return arrayList;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return this.f20519c.length;
    }
}
