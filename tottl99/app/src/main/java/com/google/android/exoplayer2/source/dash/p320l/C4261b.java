package com.google.android.exoplayer2.source.dash.p320l;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2177a;
import p063c.p118i.p119a.p120a.p150l2.C2179c;

/* renamed from: com.google.android.exoplayer2.source.dash.l.b */
/* loaded from: classes.dex */
public class C4261b implements AbstractC2177a<C4261b> {

    /* renamed from: a */
    public final long f16040a;

    /* renamed from: b */
    public final long f16041b;

    /* renamed from: c */
    public final long f16042c;

    /* renamed from: d */
    public final boolean f16043d;

    /* renamed from: e */
    public final long f16044e;

    /* renamed from: f */
    public final long f16045f;

    /* renamed from: g */
    public final long f16046g;

    /* renamed from: h */
    public final long f16047h;

    /* renamed from: i */
    public final C4282n f16048i;

    /* renamed from: j */
    public final C4279k f16049j;

    /* renamed from: k */
    public final Uri f16050k;

    /* renamed from: l */
    public final C4267g f16051l;

    /* renamed from: m */
    private final List<C4266f> f16052m;

    public C4261b(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C4267g c4267g, C4282n c4282n, C4279k c4279k, Uri uri, List<C4266f> list) {
        this.f16040a = j;
        this.f16041b = j2;
        this.f16042c = j3;
        this.f16043d = z;
        this.f16044e = j4;
        this.f16045f = j5;
        this.f16046g = j6;
        this.f16047h = j7;
        this.f16051l = c4267g;
        this.f16048i = c4282n;
        this.f16050k = uri;
        this.f16049j = c4279k;
        this.f16052m = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: c */
    private static ArrayList<C4260a> m18402c(List<C4260a> list, LinkedList<C2179c> linkedList) {
        C2179c poll = linkedList.poll();
        int i = poll.f9378a;
        ArrayList<C4260a> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f9379b;
            C4260a c4260a = list.get(i2);
            List<AbstractC4269i> list2 = c4260a.f16036c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f9380c));
                poll = linkedList.poll();
                if (poll.f9378a != i) {
                    break;
                }
            } while (poll.f9379b == i2);
            arrayList.add(new C4260a(c4260a.f16034a, c4260a.f16035b, arrayList2, c4260a.f16037d, c4260a.f16038e, c4260a.f16039f));
        } while (poll.f9378a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2177a
    /* renamed from: b */
    public final C4261b mo8203a(List<C2179c> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new C2179c(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= mo15094e()) {
                break;
            }
            if (((C2179c) linkedList.peek()).f9378a != i) {
                long mo15095f = mo15095f(i);
                if (mo15095f != -9223372036854775807L) {
                    j2 += mo15095f;
                }
            } else {
                C4266f mo15093d = mo15093d(i);
                arrayList.add(new C4266f(mo15093d.f16073a, mo15093d.f16074b - j2, m18402c(mo15093d.f16075c, linkedList), mo15093d.f16076d));
            }
            i++;
        }
        long j3 = this.f16041b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new C4261b(this.f16040a, j, this.f16042c, this.f16043d, this.f16044e, this.f16045f, this.f16046g, this.f16047h, this.f16051l, this.f16048i, this.f16049j, this.f16050k, arrayList);
    }

    /* renamed from: d */
    public final C4266f mo15093d(int i) {
        return this.f16052m.get(i);
    }

    /* renamed from: e */
    public final int mo15094e() {
        return this.f16052m.size();
    }

    /* renamed from: f */
    public final long mo15095f(int i) {
        if (i == this.f16052m.size() - 1) {
            long j = this.f16041b;
            if (j != -9223372036854775807L) {
                return j - this.f16052m.get(i).f16074b;
            }
            return -9223372036854775807L;
        }
        return this.f16052m.get(i + 1).f16074b - this.f16052m.get(i).f16074b;
    }

    /* renamed from: g */
    public final long mo15096g(int i) {
        return C1838i0.m8817c(mo15095f(i));
    }
}
