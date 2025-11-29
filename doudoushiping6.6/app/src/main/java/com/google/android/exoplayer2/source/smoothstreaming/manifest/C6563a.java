package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.AbstractC6328g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6811ac;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a */
/* loaded from: classes4.dex */
public class C6563a implements AbstractC6328g<C6563a, C6567c> {

    /* renamed from: a */
    public static final int f20953a = -1;

    /* renamed from: b */
    public final int f20954b;

    /* renamed from: c */
    public final int f20955c;

    /* renamed from: d */
    public final int f20956d;

    /* renamed from: e */
    public final boolean f20957e;

    /* renamed from: f */
    public final C6564a f20958f;

    /* renamed from: g */
    public final C6565b[] f20959g;

    /* renamed from: h */
    public final long f20960h;

    /* renamed from: i */
    public final long f20961i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C6563a(int r16, int r17, long r18, long r20, long r22, int r24, boolean r25, com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a.C6564a r26, com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a.C6565b[] r27) {
        /*
            r15 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 0
            int r4 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            r12 = r0
            goto L19
        Ld:
            r6 = 1000000(0xf4240, double:4.940656E-318)
            r4 = r20
            r8 = r18
            long r4 = com.google.android.exoplayer2.util.C6812ad.m47739d(r4, r6, r8)
            r12 = r4
        L19:
            int r4 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r4 != 0) goto L1e
            goto L29
        L1e:
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r6 = r22
            r10 = r18
            long r0 = com.google.android.exoplayer2.util.C6812ad.m47739d(r6, r8, r10)
        L29:
            r9 = r0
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a.<init>(int, int, long, long, long, int, boolean, com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a, com.google.android.exoplayer2.source.smoothstreaming.manifest.a$b[]):void");
    }

    private C6563a(int i, int i2, long j, long j2, int i3, boolean z, C6564a aVar, C6565b[] bVarArr) {
        this.f20954b = i;
        this.f20955c = i2;
        this.f20960h = j;
        this.f20961i = j2;
        this.f20956d = i3;
        this.f20957e = z;
        this.f20958f = aVar;
        this.f20959g = bVarArr;
    }

    /* renamed from: b */
    public final C6563a mo48885a(List<C6567c> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C6565b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            C6567c cVar = (C6567c) arrayList.get(i);
            C6565b bVar2 = this.f20959g[cVar.f20984a];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.m48880a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f20977j[cVar.f20985b]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.m48880a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new C6563a(this.f20954b, this.f20955c, this.f20960h, this.f20961i, this.f20956d, this.f20957e, this.f20958f, (C6565b[]) arrayList2.toArray(new C6565b[0]));
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a */
    /* loaded from: classes4.dex */
    public static class C6564a {

        /* renamed from: a */
        public final UUID f20962a;

        /* renamed from: b */
        public final byte[] f20963b;

        public C6564a(UUID uuid, byte[] bArr) {
            this.f20962a = uuid;
            this.f20963b = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$b */
    /* loaded from: classes4.dex */
    public static class C6565b {

        /* renamed from: l */
        private static final String f20964l = "{start time}";

        /* renamed from: m */
        private static final String f20965m = "{start_time}";

        /* renamed from: n */
        private static final String f20966n = "{bitrate}";

        /* renamed from: o */
        private static final String f20967o = "{Bitrate}";

        /* renamed from: a */
        public final int f20968a;

        /* renamed from: b */
        public final String f20969b;

        /* renamed from: c */
        public final long f20970c;

        /* renamed from: d */
        public final String f20971d;

        /* renamed from: e */
        public final int f20972e;

        /* renamed from: f */
        public final int f20973f;

        /* renamed from: g */
        public final int f20974g;

        /* renamed from: h */
        public final int f20975h;

        /* renamed from: i */
        public final String f20976i;

        /* renamed from: j */
        public final Format[] f20977j;

        /* renamed from: k */
        public final int f20978k;

        /* renamed from: p */
        private final String f20979p;

        /* renamed from: q */
        private final String f20980q;

        /* renamed from: r */
        private final List<Long> f20981r;

        /* renamed from: s */
        private final long[] f20982s;

        /* renamed from: t */
        private final long f20983t;

        public C6565b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, C6812ad.m47769a(list, 1000000L, j), C6812ad.m47739d(j2, 1000000L, j));
        }

        private C6565b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.f20979p = str;
            this.f20980q = str2;
            this.f20968a = i;
            this.f20969b = str3;
            this.f20970c = j;
            this.f20971d = str4;
            this.f20972e = i2;
            this.f20973f = i3;
            this.f20974g = i4;
            this.f20975h = i5;
            this.f20976i = str5;
            this.f20977j = formatArr;
            this.f20981r = list;
            this.f20982s = jArr;
            this.f20983t = j2;
            this.f20978k = list.size();
        }

        /* renamed from: a */
        public C6565b m48880a(Format[] formatArr) {
            return new C6565b(this.f20979p, this.f20980q, this.f20968a, this.f20969b, this.f20970c, this.f20971d, this.f20972e, this.f20973f, this.f20974g, this.f20975h, this.f20976i, formatArr, this.f20981r, this.f20982s, this.f20983t);
        }

        /* renamed from: a */
        public int m48881a(long j) {
            return C6812ad.m47762a(this.f20982s, j, true, true);
        }

        /* renamed from: a */
        public long m48883a(int i) {
            return this.f20982s[i];
        }

        /* renamed from: b */
        public long m48879b(int i) {
            if (i == this.f20978k - 1) {
                return this.f20983t;
            }
            long[] jArr = this.f20982s;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: a */
        public Uri m48882a(int i, int i2) {
            boolean z = true;
            C6808a.m47822b(this.f20977j != null);
            C6808a.m47822b(this.f20981r != null);
            if (i2 >= this.f20981r.size()) {
                z = false;
            }
            C6808a.m47822b(z);
            String num = Integer.toString(this.f20977j[i].f17195d);
            String l = this.f20981r.get(i2).toString();
            return C6811ac.m47804a(this.f20979p, this.f20980q.replace(f20966n, num).replace(f20967o, num).replace(f20964l, l).replace(f20965m, l));
        }
    }
}
