package com.google.android.exoplayer2.source.dash;

import android.support.annotation.AbstractC0209ag;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.AbstractC6466g;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.AbstractC6589y;
import com.google.android.exoplayer2.source.C6522m;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.AbstractC6428b;
import com.google.android.exoplayer2.source.dash.C6456j;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h;
import com.google.android.exoplayer2.source.dash.p205a.C6406a;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.dash.p205a.C6410d;
import com.google.android.exoplayer2.source.dash.p205a.C6411e;
import com.google.android.exoplayer2.source.dash.p205a.C6412f;
import com.google.android.exoplayer2.source.p204a.C6363f;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6798s;
import com.google.android.exoplayer2.util.C6828n;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.c */
/* loaded from: classes4.dex */
final class C6434c implements C6363f.AbstractC6365b<AbstractC6428b>, AbstractC6539r, AbstractC6589y.AbstractC6590a<C6363f<AbstractC6428b>> {

    /* renamed from: a */
    final int f20208a;

    /* renamed from: b */
    private final AbstractC6428b.AbstractC6429a f20209b;

    /* renamed from: c */
    private final int f20210c;

    /* renamed from: d */
    private final long f20211d;

    /* renamed from: e */
    private final AbstractC6798s f20212e;

    /* renamed from: f */
    private final AbstractC6750b f20213f;

    /* renamed from: g */
    private final TrackGroupArray f20214g;

    /* renamed from: h */
    private final C6435a[] f20215h;

    /* renamed from: i */
    private final AbstractC6466g f20216i;

    /* renamed from: j */
    private final C6456j f20217j;

    /* renamed from: l */
    private AbstractC6568t.C6569a f20219l;
    @AbstractC0209ag

    /* renamed from: m */
    private AbstractC6539r.AbstractC6540a f20220m;

    /* renamed from: p */
    private AbstractC6589y f20223p;

    /* renamed from: q */
    private C6407b f20224q;

    /* renamed from: r */
    private int f20225r;

    /* renamed from: s */
    private List<C6411e> f20226s;

    /* renamed from: t */
    private boolean f20227t;

    /* renamed from: n */
    private C6363f<AbstractC6428b>[] f20221n = m49409a(0);

    /* renamed from: o */
    private C6455i[] f20222o = new C6455i[0];

    /* renamed from: k */
    private final IdentityHashMap<C6363f<AbstractC6428b>, C6456j.C6459c> f20218k = new IdentityHashMap<>();

    public C6434c(int i, C6407b bVar, int i2, AbstractC6428b.AbstractC6429a aVar, int i3, AbstractC6568t.C6569a aVar2, long j, AbstractC6798s sVar, AbstractC6750b bVar2, AbstractC6466g gVar, C6456j.AbstractC6458b bVar3) {
        this.f20208a = i;
        this.f20224q = bVar;
        this.f20225r = i2;
        this.f20209b = aVar;
        this.f20210c = i3;
        this.f20219l = aVar2;
        this.f20211d = j;
        this.f20212e = sVar;
        this.f20213f = bVar2;
        this.f20216i = gVar;
        this.f20217j = new C6456j(bVar, bVar3, bVar2);
        this.f20223p = gVar.mo49048a(this.f20221n);
        C6412f a = bVar.m49506a(i2);
        this.f20226s = a.f20150d;
        Pair<TrackGroupArray, C6435a[]> a2 = m49402a(a.f20149c, this.f20226s);
        this.f20214g = (TrackGroupArray) a2.first;
        this.f20215h = (C6435a[]) a2.second;
        aVar2.m48876a();
    }

    /* renamed from: a */
    public void m49405a(C6407b bVar, int i) {
        C6455i[] iVarArr;
        this.f20224q = bVar;
        if (this.f20225r != i) {
            AbstractC6568t.C6569a aVar = this.f20219l;
            this.f20219l = aVar.m48873a(0, aVar.f20987b.m48971a(i), bVar.m49506a(i).f20148b);
        }
        this.f20225r = i;
        this.f20217j.m49302a(bVar);
        C6363f<AbstractC6428b>[] fVarArr = this.f20221n;
        if (fVarArr != null) {
            for (C6363f<AbstractC6428b> fVar : fVarArr) {
                fVar.m49616a().mo49326a(bVar, i);
            }
            this.f20220m.mo48767a((AbstractC6539r.AbstractC6540a) this);
        }
        this.f20226s = bVar.m49506a(i).f20150d;
        for (C6455i iVar : this.f20222o) {
            Iterator<C6411e> it2 = this.f20226s.iterator();
            while (true) {
                if (it2.hasNext()) {
                    C6411e next = it2.next();
                    if (next.m49448a().equals(iVar.m49310a())) {
                        boolean z = true;
                        int a = bVar.m49507a() - 1;
                        if (!bVar.f20118d || i != a) {
                            z = false;
                        }
                        iVar.m49309a(next, z);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m49391f() {
        this.f20217j.m49299b();
        for (C6363f<AbstractC6428b> fVar : this.f20221n) {
            fVar.m49606a(this);
        }
        this.f20220m = null;
        this.f20219l.m48859b();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.p204a.C6363f.AbstractC6365b
    /* renamed from: a */
    public synchronized void mo49406a(C6363f<AbstractC6428b> fVar) {
        C6456j.C6459c remove = this.f20218k.remove(fVar);
        if (remove != null) {
            remove.m49284a();
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f20220m = aVar;
        aVar.mo48849a((AbstractC6539r) this);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        this.f20212e.mo47860a();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20214g;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j) {
        int[] a = m49398a(fVarArr);
        m49395a(fVarArr, zArr, xVarArr);
        m49397a(fVarArr, xVarArr, a);
        m49396a(fVarArr, xVarArr, zArr2, j, a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC6588x xVar : xVarArr) {
            if (xVar instanceof C6363f) {
                arrayList.add((C6363f) xVar);
            } else if (xVar instanceof C6455i) {
                arrayList2.add((C6455i) xVar);
            }
        }
        this.f20221n = m49409a(arrayList.size());
        arrayList.toArray(this.f20221n);
        this.f20222o = new C6455i[arrayList2.size()];
        arrayList2.toArray(this.f20222o);
        this.f20223p = this.f20216i.mo49048a(this.f20221n);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        for (C6363f<AbstractC6428b> fVar : this.f20221n) {
            fVar.m49611a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        this.f20223p.mo48771a(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        return this.f20223p.mo48770c(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        return this.f20223p.mo48768e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        if (this.f20227t) {
            return C6011c.f17743b;
        }
        this.f20219l.m48854c();
        this.f20227t = true;
        return C6011c.f17743b;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        return this.f20223p.mo48769d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        for (C6363f<AbstractC6428b> fVar : this.f20221n) {
            fVar.m49602b(j);
        }
        for (C6455i iVar : this.f20222o) {
            iVar.m49308b(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        C6363f<AbstractC6428b>[] fVarArr;
        for (C6363f<AbstractC6428b> fVar : this.f20221n) {
            if (fVar.f19940a == 2) {
                return fVar.m49612a(j, adVar);
            }
        }
        return j;
    }

    /* renamed from: b */
    public void mo48767a(C6363f<AbstractC6428b> fVar) {
        this.f20220m.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    /* renamed from: a */
    private int[] m49398a(AbstractC6687f[] fVarArr) {
        int[] iArr = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] != null) {
                iArr[i] = this.f20214g.m49633a(fVarArr[i].mo48326f());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private void m49395a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] == null || !zArr[i]) {
                if (xVarArr[i] instanceof C6363f) {
                    ((C6363f) xVarArr[i]).m49606a(this);
                } else if (xVarArr[i] instanceof C6363f.C6364a) {
                    ((C6363f.C6364a) xVarArr[i]).m49592a();
                }
                xVarArr[i] = null;
            }
        }
    }

    /* renamed from: a */
    private void m49397a(AbstractC6687f[] fVarArr, AbstractC6588x[] xVarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < fVarArr.length; i++) {
            if ((xVarArr[i] instanceof C6522m) || (xVarArr[i] instanceof C6363f.C6364a)) {
                int a = m49407a(i, iArr);
                if (a == -1) {
                    z = xVarArr[i] instanceof C6522m;
                } else {
                    z = (xVarArr[i] instanceof C6363f.C6364a) && ((C6363f.C6364a) xVarArr[i]).f19961a == xVarArr[a];
                }
                if (!z) {
                    if (xVarArr[i] instanceof C6363f.C6364a) {
                        ((C6363f.C6364a) xVarArr[i]).m49592a();
                    }
                    xVarArr[i] = null;
                }
            }
        }
    }

    /* renamed from: a */
    private void m49396a(AbstractC6687f[] fVarArr, AbstractC6588x[] xVarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] == null && fVarArr[i] != null) {
                zArr[i] = true;
                C6435a aVar = this.f20215h[iArr[i]];
                if (aVar.f20233c == 0) {
                    xVarArr[i] = m49404a(aVar, fVarArr[i], j);
                } else if (aVar.f20233c == 2) {
                    xVarArr[i] = new C6455i(this.f20226s.get(aVar.f20234d), fVarArr[i].mo48326f().m49639a(0), this.f20224q.f20118d);
                }
            }
        }
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (xVarArr[i2] == null && fVarArr[i2] != null) {
                C6435a aVar2 = this.f20215h[iArr[i2]];
                if (aVar2.f20233c == 1) {
                    int a = m49407a(i2, iArr);
                    if (a == -1) {
                        xVarArr[i2] = new C6522m();
                    } else {
                        xVarArr[i2] = ((C6363f) xVarArr[a]).m49613a(j, aVar2.f20232b);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private int m49407a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f20215h[i2].f20235e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f20215h[i5].f20233c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static Pair<TrackGroupArray, C6435a[]> m49402a(List<C6406a> list, List<C6411e> list2) {
        int[][] a = m49403a(list);
        int length = a.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int a2 = m49408a(length, list, a, zArr, zArr2) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a2];
        C6435a[] aVarArr = new C6435a[a2];
        m49400a(list2, trackGroupArr, aVarArr, m49399a(list, a, length, zArr, zArr2, trackGroupArr, aVarArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), aVarArr);
    }

    /* renamed from: a */
    private static int[][] m49403a(List<C6406a> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).f20110b, i);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!zArr[i3]) {
                zArr[i3] = true;
                C6410d b = m49393b(list.get(i3).f20114f);
                if (b == null) {
                    i2++;
                    int[] iArr2 = new int[1];
                    iArr2[0] = i3;
                    iArr[i2] = iArr2;
                } else {
                    String[] split = b.f20140b.split(C16737c.f52602r);
                    int[] iArr3 = new int[split.length + 1];
                    iArr3[0] = i3;
                    int i4 = 0;
                    while (i4 < split.length) {
                        int i5 = sparseIntArray.get(Integer.parseInt(split[i4]));
                        zArr[i5] = true;
                        i4++;
                        iArr3[i4] = i5;
                    }
                    i2++;
                    iArr[i2] = iArr3;
                }
            }
        }
        return i2 < size ? (int[][]) Arrays.copyOf(iArr, i2) : iArr;
    }

    /* renamed from: a */
    private static int m49408a(int i, List<C6406a> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m49401a(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            if (m49392b(list, iArr[i3])) {
                zArr2[i3] = true;
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static int m49399a(List<C6406a> list, int[][] iArr, int i, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, C6435a[] aVarArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f20112d);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (int i7 = 0; i7 < formatArr.length; i7++) {
                formatArr[i7] = ((AbstractC6414h) arrayList.get(i7)).f20158d;
            }
            C6406a aVar = list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i8 + 1;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (zArr2[i4]) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i5] = new TrackGroup(formatArr);
            aVarArr[i5] = C6435a.m49389a(aVar.f20111c, iArr2, i5, i8, i2);
            if (i8 != -1) {
                trackGroupArr[i8] = new TrackGroup(Format.m51125a(aVar.f20110b + ":emsg", C6828n.f22569ai, (String) null, -1, (DrmInitData) null));
                aVarArr[i8] = C6435a.m49388a(iArr2, i5);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(Format.m51139a(aVar.f20110b + ":cea608", C6828n.f22556W, 0, null));
                aVarArr[i2] = C6435a.m49387b(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    /* renamed from: a */
    private static void m49400a(List<C6411e> list, TrackGroup[] trackGroupArr, C6435a[] aVarArr, int i) {
        int i2 = i;
        for (int i3 = 0; i3 < list.size(); i3++) {
            trackGroupArr[i2] = new TrackGroup(Format.m51125a(list.get(i3).m49448a(), C6828n.f22569ai, (String) null, -1, (DrmInitData) null));
            i2++;
            aVarArr[i2] = C6435a.m49390a(i3);
        }
    }

    /* renamed from: a */
    private C6363f<AbstractC6428b> m49404a(C6435a aVar, AbstractC6687f fVar, long j) {
        int i;
        int[] iArr = new int[2];
        Format[] formatArr = new Format[2];
        boolean z = aVar.f20236f != -1;
        if (z) {
            formatArr[0] = this.f20214g.m49634a(aVar.f20236f).m49639a(0);
            iArr[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        boolean z2 = aVar.f20237g != -1;
        if (z2) {
            formatArr[i] = this.f20214g.m49634a(aVar.f20237g).m49639a(0);
            i++;
            iArr[i] = 3;
        }
        if (i < iArr.length) {
            formatArr = (Format[]) Arrays.copyOf(formatArr, i);
            iArr = Arrays.copyOf(iArr, i);
        }
        Format[] formatArr2 = formatArr;
        int[] iArr2 = iArr;
        C6456j.C6459c a = (!this.f20224q.f20118d || !z) ? null : this.f20217j.m49307a();
        C6363f<AbstractC6428b> fVar2 = new C6363f<>(aVar.f20232b, iArr2, formatArr2, this.f20209b.mo49320a(this.f20212e, this.f20224q, this.f20225r, aVar.f20231a, fVar, aVar.f20232b, this.f20211d, z, z2, a), this, this.f20213f, j, this.f20210c, this.f20219l);
        synchronized (this) {
            this.f20218k.put(fVar2, a);
        }
        return fVar2;
    }

    /* renamed from: b */
    private static C6410d m49393b(List<C6410d> list) {
        for (int i = 0; i < list.size(); i++) {
            C6410d dVar = list.get(i);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(dVar.f20139a)) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m49401a(List<C6406a> list, int[] iArr) {
        for (int i : iArr) {
            List<AbstractC6414h> list2 = list.get(i).f20112d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f20161g.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m49392b(List<C6406a> list, int[] iArr) {
        for (int i : iArr) {
            List<C6410d> list2 = list.get(i).f20113e;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(list2.get(i2).f20139a)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static C6363f<AbstractC6428b>[] m49409a(int i) {
        return new C6363f[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$a */
    /* loaded from: classes4.dex */
    public static final class C6435a {

        /* renamed from: h */
        private static final int f20228h = 0;

        /* renamed from: i */
        private static final int f20229i = 1;

        /* renamed from: j */
        private static final int f20230j = 2;

        /* renamed from: a */
        public final int[] f20231a;

        /* renamed from: b */
        public final int f20232b;

        /* renamed from: c */
        public final int f20233c;

        /* renamed from: d */
        public final int f20234d;

        /* renamed from: e */
        public final int f20235e;

        /* renamed from: f */
        public final int f20236f;

        /* renamed from: g */
        public final int f20237g;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.source.dash.c$a$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6436a {
        }

        /* renamed from: a */
        public static C6435a m49389a(int i, int[] iArr, int i2, int i3, int i4) {
            return new C6435a(i, 0, iArr, i2, i3, i4, -1);
        }

        /* renamed from: a */
        public static C6435a m49388a(int[] iArr, int i) {
            return new C6435a(4, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: b */
        public static C6435a m49387b(int[] iArr, int i) {
            return new C6435a(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static C6435a m49390a(int i) {
            return new C6435a(4, 2, null, -1, -1, -1, i);
        }

        private C6435a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f20232b = i;
            this.f20231a = iArr;
            this.f20233c = i2;
            this.f20235e = i3;
            this.f20236f = i4;
            this.f20237g = i5;
            this.f20234d = i6;
        }
    }
}
