package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.UriUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a */
/* loaded from: classes.dex */
public class SsManifest implements FilterableManifest<SsManifest, StreamKey> {

    /* renamed from: a */
    public static final int f18830a = -1;

    /* renamed from: b */
    public final int f18831b;

    /* renamed from: c */
    public final int f18832c;

    /* renamed from: d */
    public final int f18833d;

    /* renamed from: e */
    public final boolean f18834e;

    /* renamed from: f */
    public final C2743a f18835f;

    /* renamed from: g */
    public final C2744b[] f18836g;

    /* renamed from: h */
    public final long f18837h;

    /* renamed from: i */
    public final long f18838i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SsManifest(int r16, int r17, long r18, long r20, long r22, int r24, boolean r25, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.C2743a r26, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.C2744b[] r27) {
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
            long r4 = com.google.android.exoplayer2.util.C2855ab.m22916d(r4, r6, r8)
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
            long r0 = com.google.android.exoplayer2.util.C2855ab.m22916d(r6, r8, r10)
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

    private SsManifest(int i, int i2, long j, long j2, int i3, boolean z, C2743a aVar, C2744b[] bVarArr) {
        this.f18831b = i;
        this.f18832c = i2;
        this.f18837h = j;
        this.f18838i = j2;
        this.f18833d = i3;
        this.f18834e = z;
        this.f18835f = aVar;
        this.f18836g = bVarArr;
    }

    /* renamed from: b */
    public final SsManifest mo24045a(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C2744b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey cVar = (StreamKey) arrayList.get(i);
            C2744b bVar2 = this.f18836g[cVar.f18861a];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.m24040a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f18854j[cVar.f18862b]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.m24040a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.f18831b, this.f18832c, this.f18837h, this.f18838i, this.f18833d, this.f18834e, this.f18835f, (C2744b[]) arrayList2.toArray(new C2744b[0]));
    }

    /* compiled from: SsManifest.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a */
    /* loaded from: classes.dex */
    public static class C2743a {

        /* renamed from: a */
        public final UUID f18839a;

        /* renamed from: b */
        public final byte[] f18840b;

        public C2743a(UUID uuid, byte[] bArr) {
            this.f18839a = uuid;
            this.f18840b = bArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$b */
    /* loaded from: classes.dex */
    public static class C2744b {

        /* renamed from: l */
        private static final String f18841l = "{start time}";

        /* renamed from: m */
        private static final String f18842m = "{start_time}";

        /* renamed from: n */
        private static final String f18843n = "{bitrate}";

        /* renamed from: o */
        private static final String f18844o = "{Bitrate}";

        /* renamed from: a */
        public final int f18845a;

        /* renamed from: b */
        public final String f18846b;

        /* renamed from: c */
        public final long f18847c;

        /* renamed from: d */
        public final String f18848d;

        /* renamed from: e */
        public final int f18849e;

        /* renamed from: f */
        public final int f18850f;

        /* renamed from: g */
        public final int f18851g;

        /* renamed from: h */
        public final int f18852h;

        /* renamed from: i */
        public final String f18853i;

        /* renamed from: j */
        public final Format[] f18854j;

        /* renamed from: k */
        public final int f18855k;

        /* renamed from: p */
        private final String f18856p;

        /* renamed from: q */
        private final String f18857q;

        /* renamed from: r */
        private final List<Long> f18858r;

        /* renamed from: s */
        private final long[] f18859s;

        /* renamed from: t */
        private final long f18860t;

        public C2744b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, C2855ab.m22946a(list, 1000000L, j), C2855ab.m22916d(j2, 1000000L, j));
        }

        private C2744b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.f18856p = str;
            this.f18857q = str2;
            this.f18845a = i;
            this.f18846b = str3;
            this.f18847c = j;
            this.f18848d = str4;
            this.f18849e = i2;
            this.f18850f = i3;
            this.f18851g = i4;
            this.f18852h = i5;
            this.f18853i = str5;
            this.f18854j = formatArr;
            this.f18858r = list;
            this.f18859s = jArr;
            this.f18860t = j2;
            this.f18855k = list.size();
        }

        /* renamed from: a */
        public C2744b m24040a(Format[] formatArr) {
            return new C2744b(this.f18856p, this.f18857q, this.f18845a, this.f18846b, this.f18847c, this.f18848d, this.f18849e, this.f18850f, this.f18851g, this.f18852h, this.f18853i, formatArr, this.f18858r, this.f18859s, this.f18860t);
        }

        /* renamed from: a */
        public int m24041a(long j) {
            return C2855ab.m22939a(this.f18859s, j, true, true);
        }

        /* renamed from: a */
        public long m24043a(int i) {
            return this.f18859s[i];
        }

        /* renamed from: b */
        public long m24039b(int i) {
            if (i == this.f18855k - 1) {
                return this.f18860t;
            }
            long[] jArr = this.f18859s;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: a */
        public Uri m24042a(int i, int i2) {
            boolean z = true;
            Assertions.m22985b(this.f18854j != null);
            Assertions.m22985b(this.f18858r != null);
            if (i2 >= this.f18858r.size()) {
                z = false;
            }
            Assertions.m22985b(z);
            String num = Integer.toString(this.f18854j[i].f15209d);
            String l = this.f18858r.get(i2).toString();
            return UriUtil.m22981a(this.f18856p, this.f18857q.replace(f18843n, num).replace(f18844o, num).replace(f18841l, l).replace(f18842m, l));
        }
    }
}
