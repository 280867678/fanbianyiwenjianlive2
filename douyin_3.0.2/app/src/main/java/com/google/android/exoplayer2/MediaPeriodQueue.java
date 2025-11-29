package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.q */
/* loaded from: classes.dex */
final class MediaPeriodQueue {

    /* renamed from: a */
    private static final int f15680a = 100;

    /* renamed from: b */
    private final Timeline.C2079a f15681b = new Timeline.C2079a();

    /* renamed from: c */
    private final Timeline.C2080b f15682c = new Timeline.C2080b();

    /* renamed from: d */
    private long f15683d;

    /* renamed from: e */
    private Timeline f15684e;

    /* renamed from: f */
    private int f15685f;

    /* renamed from: g */
    private boolean f15686g;

    /* renamed from: h */
    private MediaPeriodHolder f15687h;

    /* renamed from: i */
    private MediaPeriodHolder f15688i;

    /* renamed from: j */
    private MediaPeriodHolder f15689j;

    /* renamed from: k */
    private int f15690k;

    /* renamed from: l */
    private Object f15691l;

    /* renamed from: m */
    private long f15692m;

    /* renamed from: a */
    public void m22296a(Timeline acVar) {
        this.f15684e = acVar;
    }

    /* renamed from: a */
    public boolean m22302a(int i) {
        this.f15685f = i;
        return m22272i();
    }

    /* renamed from: a */
    public boolean m22285a(boolean z) {
        this.f15686g = z;
        return m22272i();
    }

    /* renamed from: a */
    public boolean m22290a(MediaPeriod rVar) {
        MediaPeriodHolder oVar = this.f15689j;
        return oVar != null && oVar.f15523a == rVar;
    }

    /* renamed from: a */
    public void m22298a(long j) {
        MediaPeriodHolder oVar = this.f15689j;
        if (oVar != null) {
            oVar.m22426c(j);
        }
    }

    /* renamed from: a */
    public boolean m22303a() {
        MediaPeriodHolder oVar = this.f15689j;
        return oVar == null || (!oVar.f15530h.f15679g && this.f15689j.m22432b() && this.f15689j.f15530h.f15677e != C2061C.f13111b && this.f15690k < 100);
    }

    @Nullable
    /* renamed from: a */
    public MediaPeriodInfo m22297a(long j, PlaybackInfo tVar) {
        MediaPeriodHolder oVar = this.f15689j;
        if (oVar == null) {
            return m22286a(tVar);
        }
        return m22294a(oVar, j);
    }

    /* renamed from: a */
    public MediaPeriod m22284a(RendererCapabilities[] xVarArr, TrackSelector hVar, Allocator bVar, MediaSource sVar, Object obj, MediaPeriodInfo pVar) {
        MediaPeriodHolder oVar = this.f15689j;
        MediaPeriodHolder oVar2 = new MediaPeriodHolder(xVarArr, oVar == null ? pVar.f15674b : oVar.m22440a() + this.f15689j.f15530h.f15677e, hVar, bVar, sVar, obj, pVar);
        if (this.f15689j != null) {
            Assertions.m20400b(m22275f());
            this.f15689j.f15531i = oVar2;
        }
        this.f15691l = null;
        this.f15689j = oVar2;
        this.f15690k++;
        return oVar2.f15523a;
    }

    /* renamed from: b */
    public MediaPeriodHolder m22283b() {
        return this.f15689j;
    }

    /* renamed from: c */
    public MediaPeriodHolder m22278c() {
        return this.f15687h;
    }

    /* renamed from: d */
    public MediaPeriodHolder m22277d() {
        return this.f15688i;
    }

    /* renamed from: e */
    public MediaPeriodHolder m22276e() {
        return m22275f() ? this.f15687h : this.f15689j;
    }

    /* renamed from: f */
    public boolean m22275f() {
        return this.f15687h != null;
    }

    /* renamed from: g */
    public MediaPeriodHolder m22274g() {
        MediaPeriodHolder oVar = this.f15688i;
        Assertions.m20400b((oVar == null || oVar.f15531i == null) ? false : true);
        this.f15688i = this.f15688i.f15531i;
        return this.f15688i;
    }

    /* renamed from: h */
    public MediaPeriodHolder m22273h() {
        MediaPeriodHolder oVar = this.f15687h;
        if (oVar != null) {
            if (oVar == this.f15688i) {
                this.f15688i = oVar.f15531i;
            }
            this.f15687h.m22422e();
            this.f15690k--;
            if (this.f15690k == 0) {
                this.f15689j = null;
                this.f15691l = this.f15687h.f15524b;
                this.f15692m = this.f15687h.f15530h.f15673a.f16666d;
            }
            this.f15687h = this.f15687h.f15531i;
        } else {
            MediaPeriodHolder oVar2 = this.f15689j;
            this.f15687h = oVar2;
            this.f15688i = oVar2;
        }
        return this.f15687h;
    }

    /* renamed from: a */
    public boolean m22295a(MediaPeriodHolder oVar) {
        boolean z = false;
        Assertions.m20400b(oVar != null);
        this.f15689j = oVar;
        while (oVar.f15531i != null) {
            oVar = oVar.f15531i;
            if (oVar == this.f15688i) {
                this.f15688i = this.f15687h;
                z = true;
            }
            oVar.m22422e();
            this.f15690k--;
        }
        this.f15689j.f15531i = null;
        return z;
    }

    /* renamed from: b */
    public void m22279b(boolean z) {
        MediaPeriodHolder e = m22276e();
        if (e != null) {
            this.f15691l = z ? e.f15524b : null;
            this.f15692m = e.f15530h.f15673a.f16666d;
            e.m22422e();
            m22295a(e);
        } else if (!z) {
            this.f15691l = null;
        }
        this.f15687h = null;
        this.f15689j = null;
        this.f15688i = null;
        this.f15690k = 0;
    }

    /* renamed from: a */
    public boolean m22289a(MediaSource.C2367a aVar, long j) {
        int i = aVar.f16663a;
        MediaPeriodHolder oVar = null;
        int i2 = i;
        MediaPeriodHolder e = m22276e();
        while (e != null) {
            if (oVar == null) {
                e.f15530h = m22292a(e.f15530h, i2);
            } else if (i2 == -1 || !e.f15524b.equals(this.f15684e.mo21569a(i2, this.f15681b, true).f13288b)) {
                return !m22295a(oVar);
            } else {
                MediaPeriodInfo a = m22294a(oVar, j);
                if (a == null) {
                    return !m22295a(oVar);
                }
                e.f15530h = m22292a(e.f15530h, i2);
                if (!m22293a(e, a)) {
                    return !m22295a(oVar);
                }
            }
            if (e.f15530h.f15678f) {
                i2 = this.f15684e.m23663a(i2, this.f15681b, this.f15682c, this.f15685f, this.f15686g);
            }
            e = e.f15531i;
            oVar = e;
        }
        return true;
    }

    /* renamed from: a */
    public MediaPeriodInfo m22292a(MediaPeriodInfo pVar, int i) {
        return m22291a(pVar, pVar.f15673a.m21546a(i));
    }

    /* renamed from: a */
    public MediaSource.C2367a m22300a(int i, long j) {
        return m22299a(i, j, m22282b(i));
    }

    /* renamed from: a */
    private MediaSource.C2367a m22299a(int i, long j, long j2) {
        this.f15684e.m23664a(i, this.f15681b);
        int a = this.f15681b.m23654a(j);
        if (a == -1) {
            return new MediaSource.C2367a(i, j2);
        }
        return new MediaSource.C2367a(i, a, this.f15681b.m23650b(a), j2);
    }

    /* renamed from: b */
    private long m22282b(int i) {
        int a;
        Object obj = this.f15684e.mo21569a(i, this.f15681b, true).f13288b;
        int i2 = this.f15681b.f13289c;
        Object obj2 = this.f15691l;
        if (!(obj2 == null || (a = this.f15684e.mo21567a(obj2)) == -1 || this.f15684e.m23664a(a, this.f15681b).f13289c != i2)) {
            return this.f15692m;
        }
        for (MediaPeriodHolder e = m22276e(); e != null; e = e.f15531i) {
            if (e.f15524b.equals(obj)) {
                return e.f15530h.f15673a.f16666d;
            }
        }
        for (MediaPeriodHolder e2 = m22276e(); e2 != null; e2 = e2.f15531i) {
            int a2 = this.f15684e.mo21567a(e2.f15524b);
            if (a2 != -1 && this.f15684e.m23664a(a2, this.f15681b).f13289c == i2) {
                return e2.f15530h.f15673a.f16666d;
            }
        }
        long j = this.f15683d;
        this.f15683d = 1 + j;
        return j;
    }

    /* renamed from: a */
    private boolean m22293a(MediaPeriodHolder oVar, MediaPeriodInfo pVar) {
        MediaPeriodInfo pVar2 = oVar.f15530h;
        return pVar2.f15674b == pVar.f15674b && pVar2.f15675c == pVar.f15675c && pVar2.f15673a.equals(pVar.f15673a);
    }

    /* renamed from: i */
    private boolean m22272i() {
        MediaPeriodHolder e = m22276e();
        if (e == null) {
            return true;
        }
        while (true) {
            int a = this.f15684e.m23663a(e.f15530h.f15673a.f16663a, this.f15681b, this.f15682c, this.f15685f, this.f15686g);
            while (e.f15531i != null && !e.f15530h.f15678f) {
                e = e.f15531i;
            }
            if (a == -1 || e.f15531i == null || e.f15531i.f15530h.f15673a.f16663a != a) {
                break;
            }
            e = e.f15531i;
        }
        boolean a2 = m22295a(e);
        e.f15530h = m22291a(e.f15530h, e.f15530h.f15673a);
        return !a2 || !m22275f();
    }

    /* renamed from: a */
    private MediaPeriodInfo m22286a(PlaybackInfo tVar) {
        return m22288a(tVar.f16942c, tVar.f16944e, tVar.f16943d);
    }

    @Nullable
    /* renamed from: a */
    private MediaPeriodInfo m22294a(MediaPeriodHolder oVar, long j) {
        int i;
        MediaPeriodInfo pVar = oVar.f15530h;
        if (pVar.f15678f) {
            int a = this.f15684e.m23663a(pVar.f15673a.f16663a, this.f15681b, this.f15682c, this.f15685f, this.f15686g);
            if (a == -1) {
                return null;
            }
            int i2 = this.f15684e.mo21569a(a, this.f15681b, true).f13289c;
            Object obj = this.f15681b.f13288b;
            long j2 = pVar.f15673a.f16666d;
            long j3 = 0;
            if (this.f15684e.m23662a(i2, this.f15682c).f13298f == a) {
                Pair<Integer, Long> a2 = this.f15684e.m23659a(this.f15682c, this.f15681b, i2, C2061C.f13111b, Math.max(0L, (oVar.m22440a() + pVar.f15677e) - j));
                if (a2 == null) {
                    return null;
                }
                i = ((Integer) a2.first).intValue();
                j3 = ((Long) a2.second).longValue();
                if (oVar.f15531i == null || !oVar.f15531i.f15524b.equals(obj)) {
                    j2 = this.f15683d;
                    this.f15683d = 1 + j2;
                } else {
                    j2 = oVar.f15531i.f15530h.f15673a.f16666d;
                }
            } else {
                i = a;
            }
            return m22288a(m22299a(i, j3, j2), j3, j3);
        }
        MediaSource.C2367a aVar = pVar.f15673a;
        this.f15684e.m23664a(aVar.f16663a, this.f15681b);
        if (aVar.m21547a()) {
            int i3 = aVar.f16664b;
            int d = this.f15681b.m23643d(i3);
            if (d == -1) {
                return null;
            }
            int a3 = this.f15681b.m23655a(i3, aVar.f16665c);
            if (a3 >= d) {
                return m22281b(aVar.f16663a, pVar.f15676d, aVar.f16666d);
            }
            if (!this.f15681b.m23649b(i3, a3)) {
                return null;
            }
            return m22301a(aVar.f16663a, i3, a3, pVar.f15676d, aVar.f16666d);
        } else if (pVar.f15675c != Long.MIN_VALUE) {
            int a4 = this.f15681b.m23654a(pVar.f15675c);
            if (a4 == -1) {
                return m22281b(aVar.f16663a, pVar.f15675c, aVar.f16666d);
            }
            int b = this.f15681b.m23650b(a4);
            if (!this.f15681b.m23649b(a4, b)) {
                return null;
            }
            return m22301a(aVar.f16663a, a4, b, pVar.f15675c, aVar.f16666d);
        } else {
            int e = this.f15681b.m23642e();
            if (e == 0) {
                return null;
            }
            int i4 = e - 1;
            if (this.f15681b.m23656a(i4) != Long.MIN_VALUE || this.f15681b.m23646c(i4)) {
                return null;
            }
            int b2 = this.f15681b.m23650b(i4);
            if (!this.f15681b.m23649b(i4, b2)) {
                return null;
            }
            return m22301a(aVar.f16663a, i4, b2, this.f15681b.m23651b(), aVar.f16666d);
        }
    }

    /* renamed from: a */
    private MediaPeriodInfo m22291a(MediaPeriodInfo pVar, MediaSource.C2367a aVar) {
        long j;
        long j2 = pVar.f15674b;
        long j3 = pVar.f15675c;
        boolean b = m22280b(aVar, j3);
        boolean a = m22287a(aVar, b);
        this.f15684e.m23664a(aVar.f16663a, this.f15681b);
        if (aVar.m21547a()) {
            j = this.f15681b.m23645c(aVar.f16664b, aVar.f16665c);
        } else {
            j = j3 == Long.MIN_VALUE ? this.f15681b.m23651b() : j3;
        }
        return new MediaPeriodInfo(aVar, j2, j3, pVar.f15676d, j, b, a);
    }

    /* renamed from: a */
    private MediaPeriodInfo m22288a(MediaSource.C2367a aVar, long j, long j2) {
        this.f15684e.m23664a(aVar.f16663a, this.f15681b);
        if (!aVar.m21547a()) {
            return m22281b(aVar.f16663a, j2, aVar.f16666d);
        }
        if (!this.f15681b.m23649b(aVar.f16664b, aVar.f16665c)) {
            return null;
        }
        return m22301a(aVar.f16663a, aVar.f16664b, aVar.f16665c, j, aVar.f16666d);
    }

    /* renamed from: a */
    private MediaPeriodInfo m22301a(int i, int i2, int i3, long j, long j2) {
        MediaSource.C2367a aVar = new MediaSource.C2367a(i, i2, i3, j2);
        boolean b = m22280b(aVar, Long.MIN_VALUE);
        boolean a = m22287a(aVar, b);
        return new MediaPeriodInfo(aVar, i3 == this.f15681b.m23650b(i2) ? this.f15681b.m23641f() : 0L, Long.MIN_VALUE, j, this.f15684e.m23664a(aVar.f16663a, this.f15681b).m23645c(aVar.f16664b, aVar.f16665c), b, a);
    }

    /* renamed from: b */
    private MediaPeriodInfo m22281b(int i, long j, long j2) {
        MediaSource.C2367a aVar = new MediaSource.C2367a(i, j2);
        this.f15684e.m23664a(aVar.f16663a, this.f15681b);
        int b = this.f15681b.m23648b(j);
        long a = b == -1 ? Long.MIN_VALUE : this.f15681b.m23656a(b);
        boolean b2 = m22280b(aVar, a);
        return new MediaPeriodInfo(aVar, j, a, C2061C.f13111b, a == Long.MIN_VALUE ? this.f15681b.m23651b() : a, b2, m22287a(aVar, b2));
    }

    /* renamed from: b */
    private boolean m22280b(MediaSource.C2367a aVar, long j) {
        int e = this.f15684e.m23664a(aVar.f16663a, this.f15681b).m23642e();
        if (e == 0) {
            return true;
        }
        int i = e - 1;
        boolean a = aVar.m21547a();
        if (this.f15681b.m23656a(i) != Long.MIN_VALUE) {
            return !a && j == Long.MIN_VALUE;
        }
        int d = this.f15681b.m23643d(i);
        if (d == -1) {
            return false;
        }
        if (!(a && aVar.f16664b == i && aVar.f16665c == d + (-1))) {
            return !a && this.f15681b.m23650b(i) == d;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m22287a(MediaSource.C2367a aVar, boolean z) {
        return !this.f15684e.m23662a(this.f15684e.m23664a(aVar.f16663a, this.f15681b).f13289c, this.f15682c).f13297e && this.f15684e.m23658b(aVar.f16663a, this.f15681b, this.f15682c, this.f15685f, this.f15686g) && z;
    }
}
