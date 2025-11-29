package e.j.a.a.r0.j0.k;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: DashManifest.java */
/* loaded from: classes.dex */
public class b implements e.j.a.a.p0.b<b> {

    /* renamed from: a  reason: collision with root package name */
    public final long f10057a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10058b;

    /* renamed from: c  reason: collision with root package name */
    public final long f10059c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f10060d;

    /* renamed from: e  reason: collision with root package name */
    public final long f10061e;

    /* renamed from: f  reason: collision with root package name */
    public final long f10062f;

    /* renamed from: g  reason: collision with root package name */
    public final long f10063g;

    /* renamed from: h  reason: collision with root package name */
    public final long f10064h;

    /* renamed from: i  reason: collision with root package name */
    public final m f10065i;
    public final Uri j;
    @Nullable
    public final g k;
    public final List<f> l;

    public b(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @Nullable g gVar, m mVar, Uri uri, List<f> list) {
        this.f10057a = j;
        this.f10058b = j2;
        this.f10059c = j3;
        this.f10060d = z;
        this.f10061e = j4;
        this.f10062f = j5;
        this.f10063g = j6;
        this.f10064h = j7;
        this.k = gVar;
        this.f10065i = mVar;
        this.j = uri;
        this.l = list == null ? Collections.emptyList() : list;
    }

    public final long b(int i2) {
        if (i2 != this.l.size() - 1) {
            return this.l.get(i2 + 1).f10087b - this.l.get(i2).f10087b;
        }
        long j = this.f10058b;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - this.l.get(i2).f10087b;
    }

    public final long c(int i2) {
        return d.a(b(i2));
    }

    public final int a() {
        return this.l.size();
    }

    public final f a(int i2) {
        return this.l.get(i2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.p0.b
    public final b a(List<e.j.a.a.p0.d> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new e.j.a.a.p0.d(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= a()) {
                break;
            }
            if (((e.j.a.a.p0.d) linkedList.peek()).f9813b != i2) {
                long b2 = b(i2);
                if (b2 != -9223372036854775807L) {
                    j2 += b2;
                }
            } else {
                f a2 = a(i2);
                arrayList.add(new f(a2.f10086a, a2.f10087b - j2, a(a2.f10088c, linkedList), a2.f10089d));
            }
            i2++;
        }
        long j3 = this.f10058b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new b(this.f10057a, j, this.f10059c, this.f10060d, this.f10061e, this.f10062f, this.f10063g, this.f10064h, this.k, this.f10065i, this.j, arrayList);
    }

    public static ArrayList<a> a(List<a> list, LinkedList<e.j.a.a.p0.d> linkedList) {
        e.j.a.a.p0.d poll = linkedList.poll();
        int i2 = poll.f9813b;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i3 = poll.f9814c;
            a aVar = list.get(i3);
            List<i> list2 = aVar.f10054c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f9815d));
                poll = linkedList.poll();
                if (poll.f9813b != i2) {
                    break;
                }
            } while (poll.f9814c == i3);
            arrayList.add(new a(aVar.f10052a, aVar.f10053b, arrayList2, aVar.f10055d, aVar.f10056e));
        } while (poll.f9813b == i2);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
