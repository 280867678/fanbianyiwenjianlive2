package com.google.android.exoplayer2.source.dash.p190a;

import android.net.Uri;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.b */
/* loaded from: classes.dex */
public class DashManifest implements FilterableManifest<DashManifest, RepresentationKey> {

    /* renamed from: a */
    public final long f18022a;

    /* renamed from: b */
    public final long f18023b;

    /* renamed from: c */
    public final long f18024c;

    /* renamed from: d */
    public final boolean f18025d;

    /* renamed from: e */
    public final long f18026e;

    /* renamed from: f */
    public final long f18027f;

    /* renamed from: g */
    public final long f18028g;

    /* renamed from: h */
    public final long f18029h;

    /* renamed from: i */
    public final UtcTimingElement f18030i;

    /* renamed from: j */
    public final Uri f18031j;

    /* renamed from: k */
    private final List<Period> f18032k;

    public DashManifest(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, UtcTimingElement mVar, Uri uri, List<Period> list) {
        this.f18022a = j;
        this.f18023b = j2;
        this.f18024c = j3;
        this.f18025d = z;
        this.f18026e = j4;
        this.f18027f = j5;
        this.f18028g = j6;
        this.f18029h = j7;
        this.f18030i = mVar;
        this.f18031j = uri;
        this.f18032k = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public final int m24645a() {
        return this.f18032k.size();
    }

    /* renamed from: a */
    public final Period m24644a(int i) {
        return this.f18032k.get(i);
    }

    /* renamed from: b */
    public final long m24642b(int i) {
        if (i != this.f18032k.size() - 1) {
            return this.f18032k.get(i + 1).f18055b - this.f18032k.get(i).f18055b;
        }
        long j = this.f18023b;
        return j == C2423C.f15137b ? C2423C.f15137b : j - this.f18032k.get(i).f18055b;
    }

    /* renamed from: c */
    public final long m24640c(int i) {
        return C2423C.m26389b(m24642b(i));
    }

    /* renamed from: b */
    public final DashManifest mo24045a(List<RepresentationKey> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new RepresentationKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int a = m24645a();
            j = C2423C.f15137b;
            if (i >= a) {
                break;
            }
            if (((RepresentationKey) linkedList.peek()).f18076a != i) {
                long b = m24642b(i);
                if (b != C2423C.f15137b) {
                    j2 += b;
                }
            } else {
                Period a2 = m24644a(i);
                arrayList.add(new Period(a2.f18054a, a2.f18055b - j2, m24643a(a2.f18056c, linkedList), a2.f18057d));
            }
            i++;
        }
        long j3 = this.f18023b;
        if (j3 != C2423C.f15137b) {
            j = j3 - j2;
        }
        return new DashManifest(this.f18022a, j, this.f18024c, this.f18025d, this.f18026e, this.f18027f, this.f18028g, this.f18029h, this.f18030i, this.f18031j, arrayList);
    }

    /* renamed from: a */
    private static ArrayList<AdaptationSet> m24643a(List<AdaptationSet> list, LinkedList<RepresentationKey> linkedList) {
        RepresentationKey poll = linkedList.poll();
        int i = poll.f18076a;
        ArrayList<AdaptationSet> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f18077b;
            AdaptationSet aVar = list.get(i2);
            List<Representation> list2 = aVar.f18019d;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f18078c));
                poll = linkedList.poll();
                if (poll.f18076a != i) {
                    break;
                }
            } while (poll.f18077b == i2);
            arrayList.add(new AdaptationSet(aVar.f18017b, aVar.f18018c, arrayList2, aVar.f18020e, aVar.f18021f));
        } while (poll.f18076a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
