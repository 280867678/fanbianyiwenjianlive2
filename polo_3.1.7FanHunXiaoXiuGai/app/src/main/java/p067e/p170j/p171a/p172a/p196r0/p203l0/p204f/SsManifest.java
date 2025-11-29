package p067e.p170j.p171a.p172a.p196r0.p203l0.p204f;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p067e.p170j.p171a.p172a.p194p0.FilterableManifest;
import p067e.p170j.p171a.p172a.p194p0.StreamKey;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.UriUtil;

/* renamed from: e.j.a.a.r0.l0.f.a */
/* loaded from: classes.dex */
public class SsManifest implements FilterableManifest<SsManifest> {

    /* renamed from: a */
    public final int f15572a;

    /* renamed from: b */
    public final int f15573b;

    /* renamed from: c */
    public final int f15574c;

    /* renamed from: d */
    public final boolean f15575d;

    /* renamed from: e */
    public final C4559a f15576e;

    /* renamed from: f */
    public final C4560b[] f15577f;

    /* renamed from: g */
    public final long f15578g;

    /* renamed from: h */
    public final long f15579h;

    /* compiled from: SsManifest.java */
    /* renamed from: e.j.a.a.r0.l0.f.a$a */
    /* loaded from: classes.dex */
    public static class C4559a {

        /* renamed from: a */
        public final UUID f15580a;

        /* renamed from: b */
        public final byte[] f15581b;

        public C4559a(UUID uuid, byte[] bArr) {
            this.f15580a = uuid;
            this.f15581b = bArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* renamed from: e.j.a.a.r0.l0.f.a$b */
    /* loaded from: classes.dex */
    public static class C4560b {

        /* renamed from: a */
        public final int f15582a;

        /* renamed from: b */
        public final String f15583b;

        /* renamed from: c */
        public final long f15584c;

        /* renamed from: d */
        public final String f15585d;

        /* renamed from: e */
        public final int f15586e;

        /* renamed from: f */
        public final int f15587f;

        /* renamed from: g */
        public final int f15588g;

        /* renamed from: h */
        public final int f15589h;

        /* renamed from: i */
        public final String f15590i;

        /* renamed from: j */
        public final Format[] f15591j;

        /* renamed from: k */
        public final int f15592k;

        /* renamed from: l */
        public final String f15593l;

        /* renamed from: m */
        public final String f15594m;

        /* renamed from: n */
        public final List<Long> f15595n;

        /* renamed from: o */
        public final long[] f15596o;

        /* renamed from: p */
        public final long f15597p;

        public C4560b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, C4643i0.m6254a(list, 1000000L, j), C4643i0.m6232c(j2, 1000000L, j));
        }

        /* renamed from: a */
        public C4560b m7126a(Format[] formatArr) {
            return new C4560b(this.f15593l, this.f15594m, this.f15582a, this.f15583b, this.f15584c, this.f15585d, this.f15586e, this.f15587f, this.f15588g, this.f15589h, this.f15590i, formatArr, this.f15595n, this.f15596o, this.f15597p);
        }

        /* renamed from: b */
        public long m7125b(int i) {
            return this.f15596o[i];
        }

        /* renamed from: a */
        public int m7127a(long j) {
            return C4643i0.m6235b(this.f15596o, j, true, true);
        }

        /* renamed from: a */
        public long m7129a(int i) {
            if (i == this.f15592k - 1) {
                return this.f15597p;
            }
            long[] jArr = this.f15596o;
            return jArr[i + 1] - jArr[i];
        }

        public C4560b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.f15593l = str;
            this.f15594m = str2;
            this.f15582a = i;
            this.f15583b = str3;
            this.f15584c = j;
            this.f15585d = str4;
            this.f15586e = i2;
            this.f15587f = i3;
            this.f15588g = i4;
            this.f15589h = i5;
            this.f15590i = str5;
            this.f15591j = formatArr;
            this.f15595n = list;
            this.f15596o = jArr;
            this.f15597p = j2;
            this.f15592k = list.size();
        }

        /* renamed from: a */
        public Uri m7128a(int i, int i2) {
            boolean z = true;
            Assertions.m6341b(this.f15591j != null);
            Assertions.m6341b(this.f15595n != null);
            if (i2 >= this.f15595n.size()) {
                z = false;
            }
            Assertions.m6341b(z);
            String num = Integer.toString(this.f15591j[i].f3246d);
            String l = this.f15595n.get(i2).toString();
            return UriUtil.m6293b(this.f15593l, this.f15594m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }
    }

    public SsManifest(int i, int i2, long j, long j2, long j3, int i3, boolean z, C4559a aVar, C4560b[] bVarArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : C4643i0.m6232c(j2, 1000000L, j), j3 != 0 ? C4643i0.m6232c(j3, 1000000L, j) : -9223372036854775807L, i3, z, aVar, bVarArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p194p0.FilterableManifest
    /* renamed from: a */
    public final SsManifest mo7130a(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C4560b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey dVar = (StreamKey) arrayList.get(i);
            C4560b bVar2 = this.f15577f[dVar.f14845c];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.m7126a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f15591j[dVar.f14846d]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.m7126a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.f15572a, this.f15573b, this.f15578g, this.f15579h, this.f15574c, this.f15575d, this.f15576e, (C4560b[]) arrayList2.toArray(new C4560b[0]));
    }

    public SsManifest(int i, int i2, long j, long j2, int i3, boolean z, C4559a aVar, C4560b[] bVarArr) {
        this.f15572a = i;
        this.f15573b = i2;
        this.f15578g = j;
        this.f15579h = j2;
        this.f15574c = i3;
        this.f15575d = z;
        this.f15576e = aVar;
        this.f15577f = bVarArr;
    }
}
