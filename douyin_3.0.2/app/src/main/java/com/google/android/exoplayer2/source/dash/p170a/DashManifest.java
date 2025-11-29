package com.google.android.exoplayer2.source.dash.p170a;

import android.net.Uri;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.b */
/* loaded from: classes.dex */
public class DashManifest implements FilterableManifest<DashManifest, RepresentationKey> {

    /* renamed from: a */
    public final long f15996a;

    /* renamed from: b */
    public final long f15997b;

    /* renamed from: c */
    public final long f15998c;

    /* renamed from: d */
    public final boolean f15999d;

    /* renamed from: e */
    public final long f16000e;

    /* renamed from: f */
    public final long f16001f;

    /* renamed from: g */
    public final long f16002g;

    /* renamed from: h */
    public final long f16003h;

    /* renamed from: i */
    public final UtcTimingElement f16004i;

    /* renamed from: j */
    public final Uri f16005j;

    /* renamed from: k */
    private final List<Period> f16006k;

    public DashManifest(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, UtcTimingElement mVar, Uri uri, List<Period> list) {
        this.f15996a = j;
        this.f15997b = j2;
        this.f15998c = j3;
        this.f15999d = z;
        this.f16000e = j4;
        this.f16001f = j5;
        this.f16002g = j6;
        this.f16003h = j7;
        this.f16004i = mVar;
        this.f16005j = uri;
        this.f16006k = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public final int m22060a() {
        return this.f16006k.size();
    }

    /* renamed from: a */
    public final Period m22059a(int i) {
        return this.f16006k.get(i);
    }

    /* renamed from: b */
    public final long m22057b(int i) {
        if (i != this.f16006k.size() - 1) {
            return this.f16006k.get(i + 1).f16029b - this.f16006k.get(i).f16029b;
        }
        long j = this.f15997b;
        return j == C2061C.f13111b ? C2061C.f13111b : j - this.f16006k.get(i).f16029b;
    }

    /* renamed from: c */
    public final long m22055c(int i) {
        return C2061C.m23804b(m22057b(i));
    }

    /* renamed from: b */
    public final DashManifest mo21460a(List<RepresentationKey> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new RepresentationKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int a = m22060a();
            j = C2061C.f13111b;
            if (i >= a) {
                break;
            }
            if (((RepresentationKey) linkedList.peek()).f16050a != i) {
                long b = m22057b(i);
                if (b != C2061C.f13111b) {
                    j2 += b;
                }
            } else {
                Period a2 = m22059a(i);
                arrayList.add(new Period(a2.f16028a, a2.f16029b - j2, m22058a(a2.f16030c, linkedList), a2.f16031d));
            }
            i++;
        }
        long j3 = this.f15997b;
        if (j3 != C2061C.f13111b) {
            j = j3 - j2;
        }
        return new DashManifest(this.f15996a, j, this.f15998c, this.f15999d, this.f16000e, this.f16001f, this.f16002g, this.f16003h, this.f16004i, this.f16005j, arrayList);
    }

    /* renamed from: a */
    private static ArrayList<AdaptationSet> m22058a(List<AdaptationSet> list, LinkedList<RepresentationKey> linkedList) {
        RepresentationKey poll = linkedList.poll();
        int i = poll.f16050a;
        ArrayList<AdaptationSet> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f16051b;
            AdaptationSet aVar = list.get(i2);
            List<Representation> list2 = aVar.f15993d;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f16052c));
                poll = linkedList.poll();
                if (poll.f16050a != i) {
                    break;
                }
            } while (poll.f16051b == i2);
            arrayList.add(new AdaptationSet(aVar.f15991b, aVar.f15992c, arrayList2, aVar.f15994e, aVar.f15995f));
        } while (poll.f16050a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
