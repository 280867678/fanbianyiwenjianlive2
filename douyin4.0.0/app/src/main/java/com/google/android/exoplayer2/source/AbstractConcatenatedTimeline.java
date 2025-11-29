package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.Timeline;

/* renamed from: com.google.android.exoplayer2.source.a */
/* loaded from: classes.dex */
abstract class AbstractConcatenatedTimeline extends Timeline {

    /* renamed from: b */
    private final int f17784b;

    /* renamed from: c */
    private final ShuffleOrder f17785c;

    /* renamed from: d */
    private final boolean f17786d;

    /* renamed from: a */
    protected abstract int mo24145a(int i);

    /* renamed from: b */
    protected abstract int mo24143b(int i);

    /* renamed from: b */
    protected abstract int mo24142b(Object obj);

    /* renamed from: c */
    protected abstract Timeline mo24140c(int i);

    /* renamed from: d */
    protected abstract int mo24139d(int i);

    /* renamed from: e */
    protected abstract int mo24138e(int i);

    /* renamed from: f */
    protected abstract Object mo24137f(int i);

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder zVar) {
        this.f17786d = z;
        this.f17785c = zVar;
        this.f17784b = zVar.mo23925a();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo24147a(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f17786d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b = mo24143b(i);
        int e = mo24138e(b);
        Timeline c = mo24140c(b);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int a = c.mo24147a(i4, i3, z);
        if (a != -1) {
            return e + a;
        }
        int a2 = m24791a(b, z);
        while (a2 != -1 && mo24140c(a2).m26250a()) {
            a2 = m24791a(a2, z);
        }
        if (a2 != -1) {
            return mo24138e(a2) + mo24140c(a2).mo24150b(z);
        }
        if (i2 == 2) {
            return mo24150b(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo24146b(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f17786d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b = mo24143b(i);
        int e = mo24138e(b);
        Timeline c = mo24140c(b);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int b2 = c.mo24146b(i4, i3, z);
        if (b2 != -1) {
            return e + b2;
        }
        int b3 = m24790b(b, z);
        while (b3 != -1 && mo24140c(b3).m26250a()) {
            b3 = m24790b(b3, z);
        }
        if (b3 != -1) {
            return mo24138e(b3) + mo24140c(b3).mo24151a(z);
        }
        if (i2 == 2) {
            return mo24151a(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo24151a(boolean z) {
        if (this.f17784b == 0) {
            return -1;
        }
        if (this.f17786d) {
            z = false;
        }
        int b = z ? this.f17785c.mo23922b() : this.f17784b - 1;
        while (mo24140c(b).m26250a()) {
            b = m24790b(b, z);
            if (b == -1) {
                return -1;
            }
        }
        return mo24138e(b) + mo24140c(b).mo24151a(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo24150b(boolean z) {
        if (this.f17784b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f17786d) {
            z = false;
        }
        if (z) {
            i = this.f17785c.mo23920c();
        }
        while (mo24140c(i).m26250a()) {
            i = m24791a(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo24138e(i) + mo24140c(i).mo24150b(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
        int b = mo24143b(i);
        int e = mo24138e(b);
        int d = mo24139d(b);
        mo24140c(b).mo24153a(i - e, bVar, z, j);
        bVar.f15324f += d;
        bVar.f15325g += d;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
        int a = mo24145a(i);
        int e = mo24138e(a);
        mo24140c(a).mo24154a(i - mo24139d(a), aVar, z);
        aVar.f15315c += e;
        if (z) {
            aVar.f15314b = Pair.create(mo24137f(a), aVar.f15314b);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final int mo24152a(Object obj) {
        int a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int b = mo24142b(obj2);
        if (b == -1 || (a = mo24140c(b).mo24152a(obj3)) == -1) {
            return -1;
        }
        return mo24139d(b) + a;
    }

    /* renamed from: a */
    private int m24791a(int i, boolean z) {
        if (z) {
            return this.f17785c.mo23924a(i);
        }
        if (i < this.f17784b - 1) {
            return i + 1;
        }
        return -1;
    }

    /* renamed from: b */
    private int m24790b(int i, boolean z) {
        if (z) {
            return this.f17785c.mo23921b(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }
}
