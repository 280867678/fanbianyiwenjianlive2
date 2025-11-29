package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.d0.c;
import com.google.android.exoplayer2.source.d0.d;
import com.google.android.exoplayer2.source.d0.k;
import com.google.android.exoplayer2.source.d0.l;
import com.google.android.exoplayer2.source.dash.b;
import com.google.android.exoplayer2.source.dash.i;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.r;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: DefaultDashChunkSource.java */
/* loaded from: classes.dex */
public class g implements com.google.android.exoplayer2.source.dash.b {

    /* renamed from: a  reason: collision with root package name */
    private final r f5130a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f5131b;

    /* renamed from: c  reason: collision with root package name */
    private final f f5132c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5133d;
    private final h e;
    private final long f;
    private final int g;
    @Nullable
    private final i.c h;
    protected final b[] i;
    private com.google.android.exoplayer2.source.dash.k.b j;
    private int k;
    private IOException l;
    private boolean m;
    private long n = C.f4435b;

    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private final h.a f5134a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5135b;

        public a(h.a aVar) {
            this(aVar, 1);
        }

        @Override // com.google.android.exoplayer2.source.dash.b.a
        public com.google.android.exoplayer2.source.dash.b a(r rVar, com.google.android.exoplayer2.source.dash.k.b bVar, int i, int[] iArr, f fVar, int i2, long j, boolean z, boolean z2, @Nullable i.c cVar) {
            return new g(rVar, bVar, i, iArr, fVar, i2, this.f5134a.b(), j, this.f5135b, z, z2, cVar);
        }

        public a(h.a aVar, int i) {
            this.f5134a = aVar;
            this.f5135b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        final d f5136a;

        /* renamed from: b  reason: collision with root package name */
        public com.google.android.exoplayer2.source.dash.k.h f5137b;

        /* renamed from: c  reason: collision with root package name */
        public d f5138c;

        /* renamed from: d  reason: collision with root package name */
        private long f5139d;
        private long e;

        b(long j, int i, com.google.android.exoplayer2.source.dash.k.h hVar, boolean z, boolean z2, o oVar) {
            e eVar;
            List list;
            this.f5139d = j;
            this.f5137b = hVar;
            String str = hVar.f5179d.s0;
            if (a(str)) {
                this.f5136a = null;
            } else {
                if (n.d0.equals(str)) {
                    eVar = new com.google.android.exoplayer2.e0.r.a(hVar.f5179d);
                } else if (b(str)) {
                    eVar = new MatroskaExtractor(1);
                } else {
                    int i2 = z ? 4 : 0;
                    if (z2) {
                        list = Collections.singletonList(Format.a(null, n.W, 0, null));
                    } else {
                        list = Collections.emptyList();
                    }
                    eVar = new FragmentedMp4Extractor(i2, null, null, null, list, oVar);
                }
                this.f5136a = new d(eVar, i, hVar.f5179d);
            }
            this.f5138c = hVar.d();
        }

        void a(long j, com.google.android.exoplayer2.source.dash.k.h hVar) throws BehindLiveWindowException {
            int c2;
            d d2 = this.f5137b.d();
            d d3 = hVar.d();
            this.f5139d = j;
            this.f5137b = hVar;
            if (d2 != null) {
                this.f5138c = d3;
                if (d2.a() && (c2 = d2.c(this.f5139d)) != 0) {
                    long b2 = (d2.b() + c2) - 1;
                    long a2 = d2.a(b2) + d2.a(b2, this.f5139d);
                    long b3 = d3.b();
                    long a3 = d3.a(b3);
                    int i = (a2 > a3 ? 1 : (a2 == a3 ? 0 : -1));
                    if (i == 0) {
                        this.e += (b2 + 1) - b3;
                    } else if (i >= 0) {
                        this.e += d2.b(a3, this.f5139d) - b3;
                    } else {
                        throw new BehindLiveWindowException();
                    }
                }
            }
        }

        public int b() {
            return this.f5138c.c(this.f5139d);
        }

        public long c(long j) {
            return this.f5138c.a(j - this.e);
        }

        public com.google.android.exoplayer2.source.dash.k.g d(long j) {
            return this.f5138c.b(j - this.e);
        }

        public long b(long j) {
            return this.f5138c.b(j, this.f5139d) + this.e;
        }

        private static boolean b(String str) {
            return str.startsWith(n.f) || str.startsWith(n.s) || str.startsWith(n.R);
        }

        public long a() {
            return this.f5138c.b() + this.e;
        }

        public long a(long j) {
            return c(j) + this.f5138c.a(j - this.e, this.f5139d);
        }

        private static boolean a(String str) {
            return n.l(str) || n.Z.equals(str);
        }
    }

    public g(r rVar, com.google.android.exoplayer2.source.dash.k.b bVar, int i, int[] iArr, f fVar, int i2, h hVar, long j, int i3, boolean z, boolean z2, @Nullable i.c cVar) {
        this.f5130a = rVar;
        this.j = bVar;
        this.f5131b = iArr;
        this.f5132c = fVar;
        this.f5133d = i2;
        this.e = hVar;
        this.k = i;
        this.f = j;
        this.g = i3;
        this.h = cVar;
        long c2 = bVar.c(i);
        ArrayList<com.google.android.exoplayer2.source.dash.k.h> c3 = c();
        this.i = new b[fVar.length()];
        for (int i4 = 0; i4 < this.i.length; i4++) {
            this.i[i4] = new b(c2, i2, c3.get(fVar.b(i4)), z, z2, cVar);
        }
    }

    private long b() {
        long currentTimeMillis;
        if (this.f != 0) {
            currentTimeMillis = SystemClock.elapsedRealtime() + this.f;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        return currentTimeMillis * 1000;
    }

    private ArrayList<com.google.android.exoplayer2.source.dash.k.h> c() {
        List<com.google.android.exoplayer2.source.dash.k.a> list = this.j.a(this.k).f5171c;
        ArrayList<com.google.android.exoplayer2.source.dash.k.h> arrayList = new ArrayList<>();
        for (int i : this.f5131b) {
            arrayList.addAll(list.get(i).f5148c);
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public long a(long j, y yVar) {
        b[] bVarArr;
        for (b bVar : this.i) {
            if (bVar.f5138c != null) {
                long b2 = bVar.b(j);
                long c2 = bVar.c(b2);
                return b0.a(j, yVar, c2, (c2 >= j || b2 >= ((long) (bVar.b() + (-1)))) ? c2 : bVar.c(b2 + 1));
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.dash.b
    public void a(com.google.android.exoplayer2.source.dash.k.b bVar, int i) {
        try {
            this.j = bVar;
            this.k = i;
            long c2 = this.j.c(this.k);
            ArrayList<com.google.android.exoplayer2.source.dash.k.h> c3 = c();
            for (int i2 = 0; i2 < this.i.length; i2++) {
                this.i[i2].a(c2, c3.get(this.f5132c.b(i2)));
            }
        } catch (BehindLiveWindowException e) {
            this.l = e;
        }
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public void a() throws IOException {
        IOException iOException = this.l;
        if (iOException == null) {
            this.f5130a.a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public int a(long j, List<? extends l> list) {
        if (this.l != null || this.f5132c.length() < 2) {
            return list.size();
        }
        return this.f5132c.a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public void a(l lVar, long j, long j2, com.google.android.exoplayer2.source.d0.e eVar) {
        long j3;
        long j4;
        boolean z;
        if (this.l == null) {
            long j5 = j2 - j;
            long a2 = a(j);
            long a3 = C.a(this.j.f5150a) + C.a(this.j.a(this.k).f5170b) + j2;
            i.c cVar = this.h;
            if (cVar == null || !cVar.a(a3)) {
                this.f5132c.a(j, j5, a2);
                b bVar = this.i[this.f5132c.b()];
                d dVar = bVar.f5136a;
                if (dVar != null) {
                    com.google.android.exoplayer2.source.dash.k.h hVar = bVar.f5137b;
                    com.google.android.exoplayer2.source.dash.k.g f = dVar.b() == null ? hVar.f() : null;
                    com.google.android.exoplayer2.source.dash.k.g e = bVar.f5138c == null ? hVar.e() : null;
                    if (!(f == null && e == null)) {
                        eVar.f5102a = a(bVar, this.e, this.f5132c.f(), this.f5132c.g(), this.f5132c.h(), f, e);
                        return;
                    }
                }
                int b2 = bVar.b();
                if (b2 == 0) {
                    com.google.android.exoplayer2.source.dash.k.b bVar2 = this.j;
                    eVar.f5103b = !bVar2.f5153d || this.k < bVar2.a() - 1;
                    return;
                }
                long a4 = bVar.a();
                if (b2 == -1) {
                    long b3 = (b() - C.a(this.j.f5150a)) - C.a(this.j.a(this.k).f5170b);
                    long j6 = this.j.f;
                    if (j6 != C.f4435b) {
                        a4 = Math.max(a4, bVar.b(b3 - C.a(j6)));
                    }
                    j3 = bVar.b(b3);
                } else {
                    j3 = b2 + a4;
                }
                long j7 = j3 - 1;
                a(bVar, j7);
                if (lVar == null) {
                    j4 = b0.b(bVar.b(j2), a4, j7);
                } else {
                    j4 = lVar.e();
                    if (j4 < a4) {
                        this.l = new BehindLiveWindowException();
                        return;
                    }
                }
                int i = (j4 > j7 ? 1 : (j4 == j7 ? 0 : -1));
                if (i > 0 || (this.m && i >= 0)) {
                    com.google.android.exoplayer2.source.dash.k.b bVar3 = this.j;
                    if (bVar3.f5153d) {
                        z = true;
                        if (this.k >= bVar3.a() - 1) {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    eVar.f5103b = z;
                    return;
                }
                eVar.f5102a = a(bVar, this.e, this.f5133d, this.f5132c.f(), this.f5132c.g(), this.f5132c.h(), j4, (int) Math.min(this.g, (j7 - j4) + 1), lVar == null ? j2 : -9223372036854775807L);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public void a(c cVar) {
        m c2;
        if (cVar instanceof k) {
            b bVar = this.i[this.f5132c.a(((k) cVar).f5096c)];
            if (bVar.f5138c == null && (c2 = bVar.f5136a.c()) != null) {
                bVar.f5138c = new f((com.google.android.exoplayer2.e0.a) c2, bVar.f5137b.f);
            }
        }
        i.c cVar2 = this.h;
        if (cVar2 != null) {
            cVar2.b(cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public boolean a(c cVar, boolean z, Exception exc) {
        b bVar;
        int b2;
        if (!z) {
            return false;
        }
        i.c cVar2 = this.h;
        if (cVar2 != null && cVar2.a(cVar)) {
            return true;
        }
        if (!this.j.f5153d && (cVar instanceof l) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (b2 = (bVar = this.i[this.f5132c.a(cVar.f5096c)]).b()) != -1 && b2 != 0) {
            if (((l) cVar).e() > (bVar.a() + b2) - 1) {
                this.m = true;
                return true;
            }
        }
        f fVar = this.f5132c;
        return com.google.android.exoplayer2.source.d0.h.a(fVar, fVar.a(cVar.f5096c), exc);
    }

    private void a(b bVar, long j) {
        this.n = this.j.f5153d ? bVar.a(j) : C.f4435b;
    }

    private long a(long j) {
        return this.j.f5153d && (this.n > C.f4435b ? 1 : (this.n == C.f4435b ? 0 : -1)) != 0 ? this.n - j : C.f4435b;
    }

    protected static c a(b bVar, h hVar, Format format, int i, Object obj, com.google.android.exoplayer2.source.dash.k.g gVar, com.google.android.exoplayer2.source.dash.k.g gVar2) {
        String str = bVar.f5137b.e;
        if (gVar != null && (gVar2 = gVar.a(gVar2, str)) == null) {
            gVar2 = gVar;
        }
        return new k(hVar, new DataSpec(gVar2.a(str), gVar2.f5173a, gVar2.f5174b, bVar.f5137b.c()), format, i, obj, bVar.f5136a);
    }

    protected static c a(b bVar, h hVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        com.google.android.exoplayer2.source.dash.k.h hVar2 = bVar.f5137b;
        long c2 = bVar.c(j);
        com.google.android.exoplayer2.source.dash.k.g d2 = bVar.d(j);
        String str = hVar2.e;
        if (bVar.f5136a == null) {
            return new com.google.android.exoplayer2.source.d0.m(hVar, new DataSpec(d2.a(str), d2.f5173a, d2.f5174b, hVar2.c()), format, i2, obj, c2, bVar.a(j), j, i, format);
        }
        int i4 = 1;
        com.google.android.exoplayer2.source.dash.k.g gVar = d2;
        int i5 = 1;
        while (i4 < i3) {
            com.google.android.exoplayer2.source.dash.k.g a2 = gVar.a(bVar.d(i4 + j), str);
            if (a2 == null) {
                break;
            }
            i5++;
            i4++;
            gVar = a2;
        }
        return new com.google.android.exoplayer2.source.d0.i(hVar, new DataSpec(gVar.a(str), gVar.f5173a, gVar.f5174b, hVar2.c()), format, i2, obj, c2, bVar.a((i5 + j) - 1), j2, j, i5, -hVar2.f, bVar.f5136a);
    }
}
