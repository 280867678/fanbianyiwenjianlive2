package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.UriUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a */
/* loaded from: classes.dex */
public class SsManifest implements FilterableManifest<SsManifest, StreamKey> {

    /* renamed from: a */
    public static final int f16804a = -1;

    /* renamed from: b */
    public final int f16805b;

    /* renamed from: c */
    public final int f16806c;

    /* renamed from: d */
    public final int f16807d;

    /* renamed from: e */
    public final boolean f16808e;

    /* renamed from: f */
    public final C2381a f16809f;

    /* renamed from: g */
    public final C2382b[] f16810g;

    /* renamed from: h */
    public final long f16811h;

    /* renamed from: i */
    public final long f16812i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SsManifest(int r16, int r17, long r18, long r20, long r22, int r24, boolean r25, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.C2381a r26, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.C2382b[] r27) {
        /*
            r15 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 0
            int r4 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x000d
            r12 = r0
            goto L_0x0019
        L_0x000d:
            r6 = 1000000(0xf4240, double:4.940656E-318)
            r4 = r20
            r8 = r18
            long r4 = com.google.android.exoplayer2.util.C2493ab.m20331d(r4, r6, r8)
            r12 = r4
        L_0x0019:
            int r4 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x001f
            r9 = r0
            goto L_0x002b
        L_0x001f:
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r6 = r22
            r10 = r18
            long r0 = com.google.android.exoplayer2.util.C2493ab.m20331d(r6, r8, r10)
            r9 = r0
        L_0x002b:
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r12
            r11 = r24
            r12 = r25
            r13 = r26
            r14 = r27
            r4.<init>(r5, r6, r7, r9, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.<init>(int, int, long, long, long, int, boolean, com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a, com.google.android.exoplayer2.source.smoothstreaming.manifest.a$b[]):void");
    }

    private SsManifest(int i, int i2, long j, long j2, int i3, boolean z, C2381a aVar, C2382b[] bVarArr) {
        this.f16805b = i;
        this.f16806c = i2;
        this.f16811h = j;
        this.f16812i = j2;
        this.f16807d = i3;
        this.f16808e = z;
        this.f16809f = aVar;
        this.f16810g = bVarArr;
    }

    /* renamed from: b */
    public final SsManifest mo21460a(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C2382b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey cVar = (StreamKey) arrayList.get(i);
            C2382b bVar2 = this.f16810g[cVar.f16835a];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.m21455a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f16828j[cVar.f16836b]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.m21455a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.f16805b, this.f16806c, this.f16811h, this.f16812i, this.f16807d, this.f16808e, this.f16809f, (C2382b[]) arrayList2.toArray(new C2382b[0]));
    }

    /* compiled from: SsManifest.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a */
    /* loaded from: classes.dex */
    public static class C2381a {

        /* renamed from: a */
        public final UUID f16813a;

        /* renamed from: b */
        public final byte[] f16814b;

        public C2381a(UUID uuid, byte[] bArr) {
            this.f16813a = uuid;
            this.f16814b = bArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$b */
    /* loaded from: classes.dex */
    public static class C2382b {

        /* renamed from: l */
        private static final String f16815l = "{start time}";

        /* renamed from: m */
        private static final String f16816m = "{start_time}";

        /* renamed from: n */
        private static final String f16817n = "{bitrate}";

        /* renamed from: o */
        private static final String f16818o = "{Bitrate}";

        /* renamed from: a */
        public final int f16819a;

        /* renamed from: b */
        public final String f16820b;

        /* renamed from: c */
        public final long f16821c;

        /* renamed from: d */
        public final String f16822d;

        /* renamed from: e */
        public final int f16823e;

        /* renamed from: f */
        public final int f16824f;

        /* renamed from: g */
        public final int f16825g;

        /* renamed from: h */
        public final int f16826h;

        /* renamed from: i */
        public final String f16827i;

        /* renamed from: j */
        public final Format[] f16828j;

        /* renamed from: k */
        public final int f16829k;

        /* renamed from: p */
        private final String f16830p;

        /* renamed from: q */
        private final String f16831q;

        /* renamed from: r */
        private final List<Long> f16832r;

        /* renamed from: s */
        private final long[] f16833s;

        /* renamed from: t */
        private final long f16834t;

        public C2382b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, C2493ab.m20361a(list, 1000000L, j), C2493ab.m20331d(j2, 1000000L, j));
        }

        private C2382b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.f16830p = str;
            this.f16831q = str2;
            this.f16819a = i;
            this.f16820b = str3;
            this.f16821c = j;
            this.f16822d = str4;
            this.f16823e = i2;
            this.f16824f = i3;
            this.f16825g = i4;
            this.f16826h = i5;
            this.f16827i = str5;
            this.f16828j = formatArr;
            this.f16832r = list;
            this.f16833s = jArr;
            this.f16834t = j2;
            this.f16829k = list.size();
        }

        /* renamed from: a */
        public C2382b m21455a(Format[] formatArr) {
            return new C2382b(this.f16830p, this.f16831q, this.f16819a, this.f16820b, this.f16821c, this.f16822d, this.f16823e, this.f16824f, this.f16825g, this.f16826h, this.f16827i, formatArr, this.f16832r, this.f16833s, this.f16834t);
        }

        /* renamed from: a */
        public int m21456a(long j) {
            return C2493ab.m20354a(this.f16833s, j, true, true);
        }

        /* renamed from: a */
        public long m21458a(int i) {
            return this.f16833s[i];
        }

        /* renamed from: b */
        public long m21454b(int i) {
            if (i == this.f16829k - 1) {
                return this.f16834t;
            }
            long[] jArr = this.f16833s;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: a */
        public Uri m21457a(int i, int i2) {
            boolean z = true;
            Assertions.m20400b(this.f16828j != null);
            Assertions.m20400b(this.f16832r != null);
            if (i2 >= this.f16832r.size()) {
                z = false;
            }
            Assertions.m20400b(z);
            String num = Integer.toString(this.f16828j[i].f13183d);
            String l = this.f16832r.get(i2).toString();
            return UriUtil.m20396a(this.f16830p, this.f16831q.replace(f16817n, num).replace(f16818o, num).replace(f16815l, l).replace(f16816m, l));
        }
    }
}
