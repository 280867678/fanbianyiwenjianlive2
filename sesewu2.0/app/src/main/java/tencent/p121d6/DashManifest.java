package tencent.p121d6;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import tencent.p679v4.C;
import tencent.p773y5.FilterableManifest;
import tencent.p773y5.StreamKey;

/* renamed from: tencent.d6.b */
/* loaded from: classes.dex */
public class DashManifest implements FilterableManifest<DashManifest> {

    /* renamed from: a */
    public final long f7320a;

    /* renamed from: b */
    public final long f7321b;

    /* renamed from: c */
    public final long f7322c;

    /* renamed from: d */
    public final boolean f7323d;

    /* renamed from: e */
    public final long f7324e;

    /* renamed from: f */
    public final long f7325f;

    /* renamed from: g */
    public final long f7326g;

    /* renamed from: h */
    public final long f7327h;

    /* renamed from: i */
    public final UtcTimingElement f7328i;

    /* renamed from: j */
    public final ServiceDescriptionElement f7329j;

    /* renamed from: k */
    public final Uri f7330k;

    /* renamed from: l */
    public final ProgramInformation f7331l;

    /* renamed from: m */
    public final List<Period> f7332m;

    public DashManifest(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ProgramInformation gVar, UtcTimingElement nVar, ServiceDescriptionElement kVar, Uri uri, List<Period> list) {
        this.f7320a = j;
        this.f7321b = j2;
        this.f7322c = j3;
        this.f7323d = z;
        this.f7324e = j4;
        this.f7325f = j5;
        this.f7326g = j6;
        this.f7327h = j7;
        this.f7331l = gVar;
        this.f7328i = nVar;
        this.f7330k = uri;
        this.f7329j = kVar;
        this.f7332m = list == null ? Collections.emptyList() : list;
    }

    @Override // tencent.p773y5.FilterableManifest
    /* renamed from: a */
    public DashManifest mo753a(List list) {
        long j;
        DashManifest bVar = this;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= m9206c()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f26272a != i) {
                long d = bVar.m9205d(i);
                if (d != -9223372036854775807L) {
                    j2 += d;
                }
            } else {
                Period b = bVar.m9207b(i);
                List<AdaptationSet> list2 = b.f7354c;
                StreamKey cVar = (StreamKey) linkedList.poll();
                int i2 = cVar.f26272a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i3 = cVar.f26273b;
                    AdaptationSet aVar = list2.get(i3);
                    List<Representation> list3 = aVar.f7316c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add(list3.get(cVar.f26274c));
                        cVar = (StreamKey) linkedList.poll();
                        if (cVar.f26272a != i2) {
                            break;
                        }
                    } while (cVar.f26273b == i3);
                    list2 = list2;
                    arrayList2.add(new AdaptationSet(aVar.f7314a, aVar.f7315b, arrayList3, aVar.f7317d, aVar.f7318e, aVar.f7319f));
                    if (cVar.f26272a != i2) {
                        break;
                    }
                }
                linkedList.addFirst(cVar);
                arrayList.add(new Period(b.f7352a, b.f7353b - j2, arrayList2, b.f7355d));
            }
            i++;
            bVar = this;
        }
        long j3 = bVar.f7321b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new DashManifest(bVar.f7320a, j, bVar.f7322c, bVar.f7323d, bVar.f7324e, bVar.f7325f, bVar.f7326g, bVar.f7327h, bVar.f7331l, bVar.f7328i, bVar.f7329j, bVar.f7330k, arrayList);
    }

    /* renamed from: b */
    public final Period m9207b(int i) {
        return this.f7332m.get(i);
    }

    /* renamed from: c */
    public final int m9206c() {
        return this.f7332m.size();
    }

    /* renamed from: d */
    public final long m9205d(int i) {
        if (i != this.f7332m.size() - 1) {
            return this.f7332m.get(i + 1).f7353b - this.f7332m.get(i).f7353b;
        }
        long j = this.f7321b;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - this.f7332m.get(i).f7353b;
    }

    /* renamed from: e */
    public final long m9204e(int i) {
        return C.m2788b(m9205d(i));
    }
}
