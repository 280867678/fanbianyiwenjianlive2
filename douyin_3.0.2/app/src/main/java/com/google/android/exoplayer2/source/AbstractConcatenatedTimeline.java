package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.Timeline;

/* renamed from: com.google.android.exoplayer2.source.a */
/* loaded from: classes.dex */
abstract class AbstractConcatenatedTimeline extends Timeline {

    /* renamed from: b */
    private final int f15758b;

    /* renamed from: c */
    private final ShuffleOrder f15759c;

    /* renamed from: d */
    private final boolean f15760d;

    /* renamed from: a */
    protected abstract int mo21560a(int i);

    /* renamed from: b */
    protected abstract int mo21558b(int i);

    /* renamed from: b */
    protected abstract int mo21557b(Object obj);

    /* renamed from: c */
    protected abstract Timeline mo21555c(int i);

    /* renamed from: d */
    protected abstract int mo21554d(int i);

    /* renamed from: e */
    protected abstract int mo21553e(int i);

    /* renamed from: f */
    protected abstract Object mo21552f(int i);

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder zVar) {
        this.f15760d = z;
        this.f15759c = zVar;
        this.f15758b = zVar.mo21340a();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo21562a(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f15760d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b = mo21558b(i);
        int e = mo21553e(b);
        Timeline c = mo21555c(b);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int a = c.mo21562a(i4, i3, z);
        if (a != -1) {
            return e + a;
        }
        int a2 = m22206a(b, z);
        while (a2 != -1 && mo21555c(a2).m23665a()) {
            a2 = m22206a(a2, z);
        }
        if (a2 != -1) {
            return mo21553e(a2) + mo21555c(a2).mo21565b(z);
        }
        if (i2 == 2) {
            return mo21565b(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo21561b(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f15760d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b = mo21558b(i);
        int e = mo21553e(b);
        Timeline c = mo21555c(b);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int b2 = c.mo21561b(i4, i3, z);
        if (b2 != -1) {
            return e + b2;
        }
        int b3 = m22205b(b, z);
        while (b3 != -1 && mo21555c(b3).m23665a()) {
            b3 = m22205b(b3, z);
        }
        if (b3 != -1) {
            return mo21553e(b3) + mo21555c(b3).mo21566a(z);
        }
        if (i2 == 2) {
            return mo21566a(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo21566a(boolean z) {
        if (this.f15758b == 0) {
            return -1;
        }
        if (this.f15760d) {
            z = false;
        }
        int b = z ? this.f15759c.mo21337b() : this.f15758b - 1;
        while (mo21555c(b).m23665a()) {
            b = m22205b(b, z);
            if (b == -1) {
                return -1;
            }
        }
        return mo21553e(b) + mo21555c(b).mo21566a(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo21565b(boolean z) {
        if (this.f15758b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f15760d) {
            z = false;
        }
        if (z) {
            i = this.f15759c.mo21335c();
        }
        while (mo21555c(i).m23665a()) {
            i = m22206a(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo21553e(i) + mo21555c(i).mo21565b(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
        int b = mo21558b(i);
        int e = mo21553e(b);
        int d = mo21554d(b);
        mo21555c(b).mo21568a(i - e, bVar, z, j);
        bVar.f13298f += d;
        bVar.f13299g += d;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
        int a = mo21560a(i);
        int e = mo21553e(a);
        mo21555c(a).mo21569a(i - mo21554d(a), aVar, z);
        aVar.f13289c += e;
        if (z) {
            aVar.f13288b = Pair.create(mo21552f(a), aVar.f13288b);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final int mo21567a(Object obj) {
        int a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int b = mo21557b(obj2);
        if (b == -1 || (a = mo21555c(b).mo21567a(obj3)) == -1) {
            return -1;
        }
        return mo21554d(b) + a;
    }

    /* renamed from: a */
    private int m22206a(int i, boolean z) {
        if (z) {
            return this.f15759c.mo21339a(i);
        }
        if (i < this.f15758b - 1) {
            return i + 1;
        }
        return -1;
    }

    /* renamed from: b */
    private int m22205b(int i, boolean z) {
        if (z) {
            return this.f15759c.mo21336b(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }
}
