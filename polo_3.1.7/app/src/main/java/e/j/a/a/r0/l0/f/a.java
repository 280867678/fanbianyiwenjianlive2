package e.j.a.a.r0.l0.f;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import e.j.a.a.p0.d;
import e.j.a.a.w0.e;
import e.j.a.a.w0.h0;
import e.j.a.a.w0.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: SsManifest.java */
/* loaded from: classes.dex */
public class a implements e.j.a.a.p0.b<a> {

    /* renamed from: a  reason: collision with root package name */
    public final int f10275a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10276b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10277c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f10278d;

    /* renamed from: e  reason: collision with root package name */
    public final C0102a f10279e;

    /* renamed from: f  reason: collision with root package name */
    public final b[] f10280f;

    /* renamed from: g  reason: collision with root package name */
    public final long f10281g;

    /* renamed from: h  reason: collision with root package name */
    public final long f10282h;

    /* compiled from: SsManifest.java */
    /* renamed from: e.j.a.a.r0.l0.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0102a {

        /* renamed from: a  reason: collision with root package name */
        public final UUID f10283a;

        /* renamed from: b  reason: collision with root package name */
        public final byte[] f10284b;

        public C0102a(UUID uuid, byte[] bArr) {
            this.f10283a = uuid;
            this.f10284b = bArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f10285a;

        /* renamed from: b  reason: collision with root package name */
        public final String f10286b;

        /* renamed from: c  reason: collision with root package name */
        public final long f10287c;

        /* renamed from: d  reason: collision with root package name */
        public final String f10288d;

        /* renamed from: e  reason: collision with root package name */
        public final int f10289e;

        /* renamed from: f  reason: collision with root package name */
        public final int f10290f;

        /* renamed from: g  reason: collision with root package name */
        public final int f10291g;

        /* renamed from: h  reason: collision with root package name */
        public final int f10292h;

        /* renamed from: i  reason: collision with root package name */
        public final String f10293i;
        public final Format[] j;
        public final int k;
        public final String l;
        public final String m;
        public final List<Long> n;
        public final long[] o;
        public final long p;

        public b(String str, String str2, int i2, String str3, long j, String str4, int i3, int i4, int i5, int i6, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i2, str3, j, str4, i3, i4, i5, i6, str5, formatArr, list, i0.a(list, 1000000L, j), i0.c(j2, 1000000L, j));
        }

        public b a(Format[] formatArr) {
            return new b(this.l, this.m, this.f10285a, this.f10286b, this.f10287c, this.f10288d, this.f10289e, this.f10290f, this.f10291g, this.f10292h, this.f10293i, formatArr, this.n, this.o, this.p);
        }

        public long b(int i2) {
            return this.o[i2];
        }

        public int a(long j) {
            return i0.b(this.o, j, true, true);
        }

        public long a(int i2) {
            if (i2 == this.k - 1) {
                return this.p;
            }
            long[] jArr = this.o;
            return jArr[i2 + 1] - jArr[i2];
        }

        public b(String str, String str2, int i2, String str3, long j, String str4, int i3, int i4, int i5, int i6, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.l = str;
            this.m = str2;
            this.f10285a = i2;
            this.f10286b = str3;
            this.f10287c = j;
            this.f10288d = str4;
            this.f10289e = i3;
            this.f10290f = i4;
            this.f10291g = i5;
            this.f10292h = i6;
            this.f10293i = str5;
            this.j = formatArr;
            this.n = list;
            this.o = jArr;
            this.p = j2;
            this.k = list.size();
        }

        public Uri a(int i2, int i3) {
            boolean z = true;
            e.b(this.j != null);
            e.b(this.n != null);
            if (i3 >= this.n.size()) {
                z = false;
            }
            e.b(z);
            String num = Integer.toString(this.j[i2].f2375d);
            String l = this.n.get(i3).toString();
            return h0.b(this.l, this.m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }
    }

    public a(int i2, int i3, long j, long j2, long j3, int i4, boolean z, C0102a aVar, b[] bVarArr) {
        this(i2, i3, j2 == 0 ? -9223372036854775807L : i0.c(j2, 1000000L, j), j3 != 0 ? i0.c(j3, 1000000L, j) : -9223372036854775807L, i4, z, aVar, bVarArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.p0.b
    public final a a(List<d> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            d dVar = (d) arrayList.get(i2);
            b bVar2 = this.f10280f[dVar.f9814c];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.j[dVar.f9815d]);
            i2++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new a(this.f10275a, this.f10276b, this.f10281g, this.f10282h, this.f10277c, this.f10278d, this.f10279e, (b[]) arrayList2.toArray(new b[0]));
    }

    public a(int i2, int i3, long j, long j2, int i4, boolean z, C0102a aVar, b[] bVarArr) {
        this.f10275a = i2;
        this.f10276b = i3;
        this.f10281g = j;
        this.f10282h = j2;
        this.f10277c = i4;
        this.f10278d = z;
        this.f10279e = aVar;
        this.f10280f = bVarArr;
    }
}
