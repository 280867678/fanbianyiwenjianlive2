package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.f;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.b0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: SsManifest.java */
/* loaded from: classes.dex */
public class a implements f<a, c> {
    public static final int i = -1;

    /* renamed from: a  reason: collision with root package name */
    public final int f5290a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5291b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5292c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5293d;
    public final C0201a e;
    public final b[] f;
    public final long g;
    public final long h;

    /* compiled from: SsManifest.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0201a {

        /* renamed from: a  reason: collision with root package name */
        public final UUID f5294a;

        /* renamed from: b  reason: collision with root package name */
        public final byte[] f5295b;

        public C0201a(UUID uuid, byte[] bArr) {
            this.f5294a = uuid;
            this.f5295b = bArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* loaded from: classes.dex */
    public static class b {
        private static final String q = "{start time}";
        private static final String r = "{start_time}";
        private static final String s = "{bitrate}";
        private static final String t = "{Bitrate}";

        /* renamed from: a  reason: collision with root package name */
        public final int f5296a;

        /* renamed from: b  reason: collision with root package name */
        public final String f5297b;

        /* renamed from: c  reason: collision with root package name */
        public final long f5298c;

        /* renamed from: d  reason: collision with root package name */
        public final String f5299d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final String i;
        public final Format[] j;
        public final int k;
        private final String l;
        private final String m;
        private final List<Long> n;
        private final long[] o;
        private final long p;

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, b0.a(list, 1000000L, j), b0.c(j2, 1000000L, j));
        }

        public b a(Format[] formatArr) {
            return new b(this.l, this.m, this.f5296a, this.f5297b, this.f5298c, this.f5299d, this.e, this.f, this.g, this.h, this.i, formatArr, this.n, this.o, this.p);
        }

        public long b(int i) {
            return this.o[i];
        }

        public int a(long j) {
            return b0.b(this.o, j, true, true);
        }

        public long a(int i) {
            if (i == this.k - 1) {
                return this.p;
            }
            long[] jArr = this.o;
            return jArr[i + 1] - jArr[i];
        }

        private b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.l = str;
            this.m = str2;
            this.f5296a = i;
            this.f5297b = str3;
            this.f5298c = j;
            this.f5299d = str4;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = str5;
            this.j = formatArr;
            this.n = list;
            this.o = jArr;
            this.p = j2;
            this.k = list.size();
        }

        public Uri a(int i, int i2) {
            boolean z = true;
            com.google.android.exoplayer2.util.a.b(this.j != null);
            com.google.android.exoplayer2.util.a.b(this.n != null);
            if (i2 >= this.n.size()) {
                z = false;
            }
            com.google.android.exoplayer2.util.a.b(z);
            String num = Integer.toString(this.j[i].p0);
            String l = this.n.get(i2).toString();
            return a0.b(this.l, this.m.replace(s, num).replace(t, num).replace(q, l).replace(r, l));
        }
    }

    public a(int i2, int i3, long j, long j2, long j3, int i4, boolean z, C0201a aVar, b[] bVarArr) {
        this(i2, i3, j2 == 0 ? -9223372036854775807L : b0.c(j2, 1000000L, j), j3 != 0 ? b0.c(j3, 1000000L, j) : C.f4435b, i4, z, aVar, bVarArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.offline.f
    public final a a(List<c> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            c cVar = (c) arrayList.get(i2);
            b bVar2 = this.f[cVar.o0];
            if (!(bVar2 == bVar || bVar == null)) {
                arrayList2.add(bVar.a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.j[cVar.p0]);
            i2++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new a(this.f5290a, this.f5291b, this.g, this.h, this.f5292c, this.f5293d, this.e, (b[]) arrayList2.toArray(new b[0]));
    }

    private a(int i2, int i3, long j, long j2, int i4, boolean z, C0201a aVar, b[] bVarArr) {
        this.f5290a = i2;
        this.f5291b = i3;
        this.g = j;
        this.h = j2;
        this.f5292c = i4;
        this.f5293d = z;
        this.e = aVar;
        this.f = bVarArr;
    }
}
