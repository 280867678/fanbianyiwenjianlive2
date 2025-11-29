package tencent.p309j6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import tencent.p339k5.TrackEncryptionBox;
import tencent.p679v4.Format;
import tencent.p773y5.FilterableManifest;
import tencent.p773y5.StreamKey;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.j6.a */
/* loaded from: classes.dex */
public class SsManifest implements FilterableManifest<SsManifest> {

    /* renamed from: a */
    public final int f11537a;

    /* renamed from: b */
    public final int f11538b;

    /* renamed from: c */
    public final int f11539c;

    /* renamed from: d */
    public final boolean f11540d;

    /* renamed from: e */
    public final C2592a f11541e;

    /* renamed from: f */
    public final C2593b[] f11542f;

    /* renamed from: g */
    public final long f11543g;

    /* renamed from: h */
    public final long f11544h;

    /* compiled from: SsManifest.java */
    /* renamed from: tencent.j6.a$a */
    /* loaded from: classes.dex */
    public static class C2592a {

        /* renamed from: a */
        public final UUID f11545a;

        /* renamed from: b */
        public final byte[] f11546b;

        /* renamed from: c */
        public final TrackEncryptionBox[] f11547c;

        public C2592a(UUID uuid, byte[] bArr, TrackEncryptionBox[] nVarArr) {
            this.f11545a = uuid;
            this.f11546b = bArr;
            this.f11547c = nVarArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* renamed from: tencent.j6.a$b */
    /* loaded from: classes.dex */
    public static class C2593b {

        /* renamed from: a */
        public final int f11548a;

        /* renamed from: b */
        public final String f11549b;

        /* renamed from: c */
        public final long f11550c;

        /* renamed from: d */
        public final String f11551d;

        /* renamed from: e */
        public final int f11552e;

        /* renamed from: f */
        public final int f11553f;

        /* renamed from: g */
        public final int f11554g;

        /* renamed from: h */
        public final int f11555h;

        /* renamed from: i */
        public final String f11556i;

        /* renamed from: j */
        public final Format[] f11557j;

        /* renamed from: k */
        public final int f11558k;

        /* renamed from: l */
        public final String f11559l;

        /* renamed from: m */
        public final String f11560m;

        /* renamed from: n */
        public final List<Long> f11561n;

        /* renamed from: o */
        public final long[] f11562o;

        /* renamed from: p */
        public final long f11563p;

        public C2593b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] y0VarArr, List<Long> list, long[] jArr, long j2) {
            this.f11559l = str;
            this.f11560m = str2;
            this.f11548a = i;
            this.f11549b = str3;
            this.f11550c = j;
            this.f11551d = str4;
            this.f11552e = i2;
            this.f11553f = i3;
            this.f11554g = i4;
            this.f11555h = i5;
            this.f11556i = str5;
            this.f11557j = y0VarArr;
            this.f11561n = list;
            this.f11562o = jArr;
            this.f11563p = j2;
            this.f11558k = list.size();
        }

        /* renamed from: a */
        public C2593b m7821a(Format[] y0VarArr) {
            return new C2593b(this.f11559l, this.f11560m, this.f11548a, this.f11549b, this.f11550c, this.f11551d, this.f11552e, this.f11553f, this.f11554g, this.f11555h, this.f11556i, y0VarArr, this.f11561n, this.f11562o, this.f11563p);
        }

        /* renamed from: b */
        public long m7820b(int i) {
            if (i == this.f11558k - 1) {
                return this.f11563p;
            }
            long[] jArr = this.f11562o;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: c */
        public int m7819c(long j) {
            return C6958m0.m623f(this.f11562o, j, true, true);
        }
    }

    public SsManifest(int i, int i2, long j, long j2, long j3, int i3, boolean z, C2592a aVar, C2593b[] bVarArr) {
        long j4 = -9223372036854775807L;
        long P = j2 == 0 ? -9223372036854775807L : C6958m0.m637P(j2, 1000000L, j);
        j4 = j3 != 0 ? C6958m0.m637P(j3, 1000000L, j) : j4;
        this.f11537a = i;
        this.f11538b = i2;
        this.f11543g = P;
        this.f11544h = j4;
        this.f11539c = i3;
        this.f11540d = z;
        this.f11541e = aVar;
        this.f11542f = bVarArr;
    }

    @Override // tencent.p773y5.FilterableManifest
    /* renamed from: a */
    public SsManifest mo753a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C2593b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey cVar = (StreamKey) arrayList.get(i);
            C2593b bVar2 = this.f11542f[cVar.f26273b];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.m7821a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f11557j[cVar.f26274c]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.m7821a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.f11537a, this.f11538b, this.f11543g, this.f11544h, this.f11539c, this.f11540d, this.f11541e, (C2593b[]) arrayList2.toArray(new C2593b[0]));
    }

    public SsManifest(int i, int i2, long j, long j2, int i3, boolean z, C2592a aVar, C2593b[] bVarArr) {
        this.f11537a = i;
        this.f11538b = i2;
        this.f11543g = j;
        this.f11544h = j2;
        this.f11539c = i3;
        this.f11540d = z;
        this.f11541e = aVar;
        this.f11542f = bVarArr;
    }
}
