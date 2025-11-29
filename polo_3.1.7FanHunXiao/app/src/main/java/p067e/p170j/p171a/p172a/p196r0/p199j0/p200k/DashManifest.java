package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p194p0.FilterableManifest;
import p067e.p170j.p171a.p172a.p194p0.StreamKey;

/* renamed from: e.j.a.a.r0.j0.k.b */
/* loaded from: classes.dex */
public class DashManifest implements FilterableManifest<DashManifest> {

    /* renamed from: a */
    public final long f15195a;

    /* renamed from: b */
    public final long f15196b;

    /* renamed from: c */
    public final long f15197c;

    /* renamed from: d */
    public final boolean f15198d;

    /* renamed from: e */
    public final long f15199e;

    /* renamed from: f */
    public final long f15200f;

    /* renamed from: g */
    public final long f15201g;

    /* renamed from: h */
    public final long f15202h;

    /* renamed from: i */
    public final UtcTimingElement f15203i;

    /* renamed from: j */
    public final Uri f15204j;
    @Nullable

    /* renamed from: k */
    public final ProgramInformation f15205k;

    /* renamed from: l */
    public final List<Period> f15206l;

    public DashManifest(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @Nullable ProgramInformation gVar, UtcTimingElement mVar, Uri uri, List<Period> list) {
        this.f15195a = j;
        this.f15196b = j2;
        this.f15197c = j3;
        this.f15198d = z;
        this.f15199e = j4;
        this.f15200f = j5;
        this.f15201g = j6;
        this.f15202h = j7;
        this.f15205k = gVar;
        this.f15203i = mVar;
        this.f15204j = uri;
        this.f15206l = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: b */
    public final long m7414b(int i) {
        if (i != this.f15206l.size() - 1) {
            return this.f15206l.get(i + 1).f15228b - this.f15206l.get(i).f15228b;
        }
        long j = this.f15196b;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - this.f15206l.get(i).f15228b;
    }

    /* renamed from: c */
    public final long m7413c(int i) {
        return C.m8807a(m7414b(i));
    }

    /* renamed from: a */
    public final int m7417a() {
        return this.f15206l.size();
    }

    /* renamed from: a */
    public final Period m7416a(int i) {
        return this.f15206l.get(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p194p0.FilterableManifest
    /* renamed from: a */
    public final DashManifest mo7130a(List<StreamKey> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= m7417a()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f14844b != i) {
                long b = m7414b(i);
                if (b != -9223372036854775807L) {
                    j2 += b;
                }
            } else {
                Period a = m7416a(i);
                arrayList.add(new Period(a.f15227a, a.f15228b - j2, m7415a(a.f15229c, linkedList), a.f15230d));
            }
            i++;
        }
        long j3 = this.f15196b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new DashManifest(this.f15195a, j, this.f15197c, this.f15198d, this.f15199e, this.f15200f, this.f15201g, this.f15202h, this.f15205k, this.f15203i, this.f15204j, arrayList);
    }

    /* renamed from: a */
    public static ArrayList<AdaptationSet> m7415a(List<AdaptationSet> list, LinkedList<StreamKey> linkedList) {
        StreamKey poll = linkedList.poll();
        int i = poll.f14844b;
        ArrayList<AdaptationSet> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f14845c;
            AdaptationSet aVar = list.get(i2);
            List<Representation> list2 = aVar.f15192c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f14846d));
                poll = linkedList.poll();
                if (poll.f14844b != i) {
                    break;
                }
            } while (poll.f14845c == i2);
            arrayList.add(new AdaptationSet(aVar.f15190a, aVar.f15191b, arrayList2, aVar.f15193d, aVar.f15194e));
        } while (poll.f14844b == i);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
