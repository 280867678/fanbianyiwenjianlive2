package tencent.p185f6;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tencent.p056b5.DrmInitData;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableMap;
import tencent.p092c9.RegularImmutableList;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.f6.g */
/* loaded from: classes.dex */
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* renamed from: d */
    public final int f8842d;

    /* renamed from: e */
    public final long f8843e;

    /* renamed from: f */
    public final boolean f8844f;

    /* renamed from: g */
    public final boolean f8845g;

    /* renamed from: h */
    public final long f8846h;

    /* renamed from: i */
    public final boolean f8847i;

    /* renamed from: j */
    public final int f8848j;

    /* renamed from: k */
    public final long f8849k;

    /* renamed from: l */
    public final int f8850l;

    /* renamed from: m */
    public final long f8851m;

    /* renamed from: n */
    public final long f8852n;

    /* renamed from: o */
    public final boolean f8853o;

    /* renamed from: p */
    public final boolean f8854p;

    /* renamed from: q */
    public final DrmInitData f8855q;

    /* renamed from: r */
    public final List<C1852d> f8856r;

    /* renamed from: s */
    public final List<C1850b> f8857s;

    /* renamed from: t */
    public final Map<Uri, C1851c> f8858t;

    /* renamed from: u */
    public final long f8859u;

    /* renamed from: v */
    public final C1854f f8860v;

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: tencent.f6.g$b */
    /* loaded from: classes.dex */
    public static final class C1850b extends C1853e {

        /* renamed from: l */
        public final boolean f8861l;

        /* renamed from: m */
        public final boolean f8862m;

        public C1850b(String str, C1852d dVar, long j, int i, long j2, DrmInitData uVar, String str2, String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, dVar, j, i, j2, uVar, str2, str3, j3, j4, z, null);
            this.f8861l = z2;
            this.f8862m = z3;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: tencent.f6.g$c */
    /* loaded from: classes.dex */
    public static final class C1851c {

        /* renamed from: a */
        public final long f8863a;

        /* renamed from: b */
        public final int f8864b;

        public C1851c(Uri uri, long j, int i) {
            this.f8863a = j;
            this.f8864b = i;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: tencent.f6.g$e */
    /* loaded from: classes.dex */
    public static class C1853e implements Comparable<Long> {

        /* renamed from: a */
        public final String f8867a;

        /* renamed from: b */
        public final C1852d f8868b;

        /* renamed from: c */
        public final long f8869c;

        /* renamed from: d */
        public final int f8870d;

        /* renamed from: e */
        public final long f8871e;

        /* renamed from: f */
        public final DrmInitData f8872f;

        /* renamed from: g */
        public final String f8873g;

        /* renamed from: h */
        public final String f8874h;

        /* renamed from: i */
        public final long f8875i;

        /* renamed from: j */
        public final long f8876j;

        /* renamed from: k */
        public final boolean f8877k;

        public C1853e(String str, C1852d dVar, long j, int i, long j2, DrmInitData uVar, String str2, String str3, long j3, long j4, boolean z, C1849a aVar) {
            this.f8867a = str;
            this.f8868b = dVar;
            this.f8869c = j;
            this.f8870d = i;
            this.f8871e = j2;
            this.f8872f = uVar;
            this.f8873g = str2;
            this.f8874h = str3;
            this.f8875i = j3;
            this.f8876j = j4;
            this.f8877k = z;
        }

        @Override // java.lang.Comparable
        public int compareTo(Long l) {
            Long l2 = l;
            if (this.f8871e > l2.longValue()) {
                return 1;
            }
            return this.f8871e < l2.longValue() ? -1 : 0;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: tencent.f6.g$f */
    /* loaded from: classes.dex */
    public static final class C1854f {

        /* renamed from: a */
        public final long f8878a;

        /* renamed from: b */
        public final boolean f8879b;

        /* renamed from: c */
        public final long f8880c;

        /* renamed from: d */
        public final long f8881d;

        /* renamed from: e */
        public final boolean f8882e;

        public C1854f(long j, boolean z, long j2, long j3, boolean z2) {
            this.f8878a = j;
            this.f8879b = z;
            this.f8880c = j2;
            this.f8881d = j3;
            this.f8882e = z2;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, DrmInitData uVar, List<C1852d> list2, List<C1850b> list3, C1854f fVar, Map<Uri, C1851c> map) {
        super(str, list, z3);
        this.f8842d = i;
        this.f8846h = j2;
        this.f8845g = z;
        this.f8847i = z2;
        this.f8848j = i2;
        this.f8849k = j3;
        this.f8850l = i3;
        this.f8851m = j4;
        this.f8852n = j5;
        this.f8853o = z4;
        this.f8854p = z5;
        this.f8855q = uVar;
        this.f8856r = ImmutableList.m9427r(list2);
        this.f8857s = ImmutableList.m9427r(list3);
        this.f8858t = ImmutableMap.m9411a(map);
        if (!list3.isEmpty()) {
            C1850b bVar = (C1850b) AnimatorSetCompat.m2361T(list3);
            this.f8859u = bVar.f8871e + bVar.f8869c;
        } else if (!list2.isEmpty()) {
            C1852d dVar = (C1852d) AnimatorSetCompat.m2361T(list2);
            this.f8859u = dVar.f8871e + dVar.f8869c;
        } else {
            this.f8859u = 0L;
        }
        long j6 = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            if (j >= 0) {
                j6 = Math.min(this.f8859u, j);
            } else {
                j6 = Math.max(0L, this.f8859u + j);
            }
        }
        this.f8843e = j6;
        this.f8844f = j >= 0;
        this.f8860v = fVar;
    }

    @Override // tencent.p773y5.FilterableManifest
    /* renamed from: a */
    public HlsPlaylist mo753a(List list) {
        return this;
    }

    /* renamed from: b */
    public long m8707b() {
        return this.f8846h + this.f8859u;
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: tencent.f6.g$d */
    /* loaded from: classes.dex */
    public static final class C1852d extends C1853e {

        /* renamed from: l */
        public final String f8865l;

        /* renamed from: m */
        public final List<C1850b> f8866m;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C1852d(String str, long j, long j2, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, RegularImmutableList.f6711e);
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        }

        /* renamed from: a */
        public C1852d m8706a(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.f8866m.size(); i2++) {
                C1850b bVar = this.f8866m.get(i2);
                arrayList.add(new C1850b(bVar.f8867a, bVar.f8868b, bVar.f8869c, i, j2, bVar.f8872f, bVar.f8873g, bVar.f8874h, bVar.f8875i, bVar.f8876j, bVar.f8877k, bVar.f8861l, bVar.f8862m));
                j2 += bVar.f8869c;
            }
            return new C1852d(this.f8867a, this.f8868b, this.f8865l, this.f8869c, i, j, this.f8872f, this.f8873g, this.f8874h, this.f8875i, this.f8876j, this.f8877k, arrayList);
        }

        public C1852d(String str, C1852d dVar, String str2, long j, int i, long j2, DrmInitData uVar, String str3, String str4, long j3, long j4, boolean z, List<C1850b> list) {
            super(str, dVar, j, i, j2, uVar, str3, str4, j3, j4, z, null);
            this.f8865l = str2;
            this.f8866m = ImmutableList.m9427r(list);
        }
    }
}
