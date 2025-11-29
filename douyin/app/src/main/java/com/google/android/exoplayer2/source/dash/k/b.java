package com.google.android.exoplayer2.source.dash.k;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.offline.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: DashManifest.java */
/* loaded from: classes.dex */
public class b implements f<b, i> {

    /* renamed from: a  reason: collision with root package name */
    public final long f5150a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5151b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5152c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5153d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final m i;
    public final Uri j;
    private final List<f> k;

    public b(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, m mVar, Uri uri, List<f> list) {
        this.f5150a = j;
        this.f5151b = j2;
        this.f5152c = j3;
        this.f5153d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.i = mVar;
        this.j = uri;
        this.k = list == null ? Collections.emptyList() : list;
    }

    public final long b(int i) {
        if (i != this.k.size() - 1) {
            return this.k.get(i + 1).f5170b - this.k.get(i).f5170b;
        }
        long j = this.f5151b;
        return j == C.f4435b ? C.f4435b : j - this.k.get(i).f5170b;
    }

    public final long c(int i) {
        return C.a(b(i));
    }

    public final int a() {
        return this.k.size();
    }

    public final f a(int i) {
        return this.k.get(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.offline.f
    public final b a(List<i> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new i(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int a2 = a();
            j = C.f4435b;
            if (i >= a2) {
                break;
            }
            if (((i) linkedList.peek()).o0 != i) {
                long b2 = b(i);
                if (b2 != C.f4435b) {
                    j2 += b2;
                }
            } else {
                f a3 = a(i);
                arrayList.add(new f(a3.f5169a, a3.f5170b - j2, a(a3.f5171c, linkedList), a3.f5172d));
            }
            i++;
        }
        long j3 = this.f5151b;
        if (j3 != C.f4435b) {
            j = j3 - j2;
        }
        return new b(this.f5150a, j, this.f5152c, this.f5153d, this.e, this.f, this.g, this.h, this.i, this.j, arrayList);
    }

    private static ArrayList<a> a(List<a> list, LinkedList<i> linkedList) {
        i poll = linkedList.poll();
        int i = poll.o0;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i2 = poll.p0;
            a aVar = list.get(i2);
            List<h> list2 = aVar.f5148c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.q0));
                poll = linkedList.poll();
                if (poll.o0 != i) {
                    break;
                }
            } while (poll.p0 == i2);
            arrayList.add(new a(aVar.f5146a, aVar.f5147b, arrayList2, aVar.f5149d, aVar.e));
        } while (poll.o0 == i);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
