package com.google.android.exoplayer2.source.dash.p205a;

import android.net.Uri;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.offline.AbstractC6328g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.b */
/* loaded from: classes4.dex */
public class C6407b implements AbstractC6328g<C6407b, C6418i> {

    /* renamed from: a */
    public final long f20115a;

    /* renamed from: b */
    public final long f20116b;

    /* renamed from: c */
    public final long f20117c;

    /* renamed from: d */
    public final boolean f20118d;

    /* renamed from: e */
    public final long f20119e;

    /* renamed from: f */
    public final long f20120f;

    /* renamed from: g */
    public final long f20121g;

    /* renamed from: h */
    public final long f20122h;

    /* renamed from: i */
    public final C6427m f20123i;

    /* renamed from: j */
    public final Uri f20124j;

    /* renamed from: k */
    private final List<C6412f> f20125k;

    public C6407b(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C6427m mVar, Uri uri, List<C6412f> list) {
        this.f20115a = j;
        this.f20116b = j2;
        this.f20117c = j3;
        this.f20118d = z;
        this.f20119e = j4;
        this.f20120f = j5;
        this.f20121g = j6;
        this.f20122h = j7;
        this.f20123i = mVar;
        this.f20124j = uri;
        this.f20125k = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public final int m49507a() {
        return this.f20125k.size();
    }

    /* renamed from: a */
    public final C6412f m49506a(int i) {
        return this.f20125k.get(i);
    }

    /* renamed from: b */
    public final long m49504b(int i) {
        if (i != this.f20125k.size() - 1) {
            return this.f20125k.get(i + 1).f20148b - this.f20125k.get(i).f20148b;
        }
        long j = this.f20116b;
        return j == C6011c.f17743b ? C6011c.f17743b : j - this.f20125k.get(i).f20148b;
    }

    /* renamed from: c */
    public final long m49502c(int i) {
        return C6011c.m50781b(m49504b(i));
    }

    /* renamed from: b */
    public final C6407b mo48885a(List<C6418i> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new C6418i(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int a = m49507a();
            j = C6011c.f17743b;
            if (i >= a) {
                break;
            }
            if (((C6418i) linkedList.peek()).f20169a != i) {
                long b = m49504b(i);
                if (b != C6011c.f17743b) {
                    j2 += b;
                }
            } else {
                C6412f a2 = m49506a(i);
                arrayList.add(new C6412f(a2.f20147a, a2.f20148b - j2, m49505a(a2.f20149c, linkedList), a2.f20150d));
            }
            i++;
        }
        long j3 = this.f20116b;
        if (j3 != C6011c.f17743b) {
            j = j3 - j2;
        }
        return new C6407b(this.f20115a, j, this.f20117c, this.f20118d, this.f20119e, this.f20120f, this.f20121g, this.f20122h, this.f20123i, this.f20124j, arrayList);
    }

    /* renamed from: a */
    private static ArrayList<C6406a> m49505a(List<C6406a> list, LinkedList<C6418i> linkedList) {
        C6418i poll = linkedList.poll();
        int i = poll.f20169a;
        ArrayList<C6406a> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f20170b;
            C6406a aVar = list.get(i2);
            List<AbstractC6414h> list2 = aVar.f20112d;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f20171c));
                poll = linkedList.poll();
                if (poll.f20169a != i) {
                    break;
                }
            } while (poll.f20170b == i2);
            arrayList.add(new C6406a(aVar.f20110b, aVar.f20111c, arrayList2, aVar.f20113e, aVar.f20114f));
        } while (poll.f20169a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
