package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* renamed from: com.google.android.exoplayer2.source.u */
/* loaded from: classes4.dex */
final class C6582u implements AbstractC6539r, AbstractC6539r.AbstractC6540a {

    /* renamed from: a */
    public final AbstractC6539r[] f21033a;

    /* renamed from: c */
    private final AbstractC6466g f21035c;

    /* renamed from: e */
    private AbstractC6539r.AbstractC6540a f21037e;

    /* renamed from: f */
    private TrackGroupArray f21038f;

    /* renamed from: g */
    private AbstractC6539r[] f21039g;

    /* renamed from: h */
    private AbstractC6589y f21040h;

    /* renamed from: d */
    private final ArrayList<AbstractC6539r> f21036d = new ArrayList<>();

    /* renamed from: b */
    private final IdentityHashMap<AbstractC6588x, Integer> f21034b = new IdentityHashMap<>();

    public C6582u(AbstractC6466g gVar, AbstractC6539r... rVarArr) {
        this.f21035c = gVar;
        this.f21033a = rVarArr;
        this.f21040h = gVar.mo49048a(new AbstractC6589y[0]);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f21037e = aVar;
        Collections.addAll(this.f21036d, this.f21033a);
        for (AbstractC6539r rVar : this.f21033a) {
            rVar.mo48850a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        for (AbstractC6539r rVar : this.f21033a) {
            rVar.mo48843w_();
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f21038f;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            iArr[i] = xVarArr[i] == null ? -1 : this.f21034b.get(xVarArr[i]).intValue();
            iArr2[i] = -1;
            if (fVarArr[i] != null) {
                TrackGroup f = fVarArr[i].mo48326f();
                int i2 = 0;
                while (true) {
                    AbstractC6539r[] rVarArr = this.f21033a;
                    if (i2 >= rVarArr.length) {
                        break;
                    } else if (rVarArr[i2].mo48847b().m49633a(f) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f21034b.clear();
        AbstractC6588x[] xVarArr2 = new AbstractC6588x[fVarArr.length];
        AbstractC6588x[] xVarArr3 = new AbstractC6588x[fVarArr.length];
        AbstractC6687f[] fVarArr2 = new AbstractC6687f[fVarArr.length];
        ArrayList arrayList = new ArrayList(this.f21033a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f21033a.length) {
            for (int i4 = 0; i4 < fVarArr.length; i4++) {
                AbstractC6687f fVar = null;
                xVarArr3[i4] = iArr[i4] == i3 ? xVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    fVar = fVarArr[i4];
                }
                fVarArr2[i4] = fVar;
            }
            AbstractC6687f[] fVarArr3 = fVarArr2;
            ArrayList arrayList2 = arrayList;
            fVarArr2 = fVarArr2;
            int i5 = i3;
            long a = this.f21033a[i3].mo48848a(fVarArr3, zArr, xVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = a;
            } else if (a != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < fVarArr.length; i6++) {
                boolean z2 = true;
                if (iArr2[i6] == i5) {
                    C6808a.m47822b(xVarArr3[i6] != null);
                    xVarArr2[i6] = xVarArr3[i6];
                    this.f21034b.put(xVarArr3[i6], Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    if (xVarArr3[i6] != null) {
                        z2 = false;
                    }
                    C6808a.m47822b(z2);
                }
            }
            if (z) {
                arrayList2.add(this.f21033a[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
        }
        ArrayList arrayList3 = arrayList;
        System.arraycopy(xVarArr2, 0, xVarArr, 0, xVarArr2.length);
        this.f21039g = new AbstractC6539r[arrayList3.size()];
        arrayList3.toArray(this.f21039g);
        this.f21040h = this.f21035c.mo49048a(this.f21039g);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        for (AbstractC6539r rVar : this.f21039g) {
            rVar.mo48851a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        this.f21040h.mo48771a(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        if (this.f21036d.isEmpty()) {
            return this.f21040h.mo48770c(j);
        }
        int size = this.f21036d.size();
        for (int i = 0; i < size; i++) {
            this.f21036d.get(i).mo48770c(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        return this.f21040h.mo48768e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        AbstractC6539r[] rVarArr;
        long c = this.f21033a[0].mo48844c();
        int i = 1;
        while (true) {
            AbstractC6539r[] rVarArr2 = this.f21033a;
            if (i >= rVarArr2.length) {
                if (c != C6011c.f17743b) {
                    for (AbstractC6539r rVar : this.f21039g) {
                        if (rVar != this.f21033a[0] && rVar.mo48846b(c) != c) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                }
                return c;
            } else if (rVarArr2[i].mo48844c() == C6011c.f17743b) {
                i++;
            } else {
                throw new IllegalStateException("Child reported discontinuity.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        return this.f21040h.mo48769d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        long b = this.f21039g[0].mo48846b(j);
        int i = 1;
        while (true) {
            AbstractC6539r[] rVarArr = this.f21039g;
            if (i >= rVarArr.length) {
                return b;
            }
            if (rVarArr[i].mo48846b(b) == b) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        return this.f21039g[0].mo48852a(j, adVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r.AbstractC6540a
    /* renamed from: a */
    public void mo48849a(AbstractC6539r rVar) {
        this.f21036d.remove(rVar);
        if (this.f21036d.isEmpty()) {
            int i = 0;
            for (AbstractC6539r rVar2 : this.f21033a) {
                i += rVar2.mo48847b().f19904b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            AbstractC6539r[] rVarArr = this.f21033a;
            int length = rVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                TrackGroupArray b = rVarArr[i2].mo48847b();
                int i4 = b.f19904b;
                int i5 = i3;
                for (int i6 = 0; i6 < i4; i6++) {
                    i5++;
                    trackGroupArr[i5] = b.m49634a(i6);
                }
                i2++;
                i3 = i5;
            }
            this.f21038f = new TrackGroupArray(trackGroupArr);
            this.f21037e.mo48849a((AbstractC6539r) this);
        }
    }

    /* renamed from: b */
    public void mo48767a(AbstractC6539r rVar) {
        this.f21037e.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }
}
