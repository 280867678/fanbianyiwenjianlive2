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
    private static final int f17706a = 100;

    /* renamed from: b */
    private final Timeline.C2441a f17707b = new Timeline.C2441a();

    /* renamed from: c */
    private final Timeline.C2442b f17708c = new Timeline.C2442b();

    /* renamed from: d */
    private long f17709d;

    /* renamed from: e */
    private Timeline f17710e;

    /* renamed from: f */
    private int f17711f;

    /* renamed from: g */
    private boolean f17712g;

    /* renamed from: h */
    private MediaPeriodHolder f17713h;

    /* renamed from: i */
    private MediaPeriodHolder f17714i;

    /* renamed from: j */
    private MediaPeriodHolder f17715j;

    /* renamed from: k */
    private int f17716k;

    /* renamed from: l */
    private Object f17717l;

    /* renamed from: m */
    private long f17718m;

    /* renamed from: a */
    public void m24881a(Timeline acVar) {
        this.f17710e = acVar;
    }

    /* renamed from: a */
    public boolean m24887a(int i) {
        this.f17711f = i;
        return m24857i();
    }

    /* renamed from: a */
    public boolean m24870a(boolean z) {
        this.f17712g = z;
        return m24857i();
    }

    /* renamed from: a */
    public boolean m24875a(MediaPeriod rVar) {
        MediaPeriodHolder oVar = this.f17715j;
        return oVar != null && oVar.f17549a == rVar;
    }

    /* renamed from: a */
    public void m24883a(long j) {
        MediaPeriodHolder oVar = this.f17715j;
        if (oVar != null) {
            oVar.m25011c(j);
        }
    }

    /* renamed from: a */
    public boolean m24888a() {
        MediaPeriodHolder oVar = this.f17715j;
        return oVar == null || (!oVar.f17556h.f17705g && this.f17715j.m25017b() && this.f17715j.f17556h.f17703e != C2423C.f15137b && this.f17716k < 100);
    }

    @Nullable
    /* renamed from: a */
    public MediaPeriodInfo m24882a(long j, PlaybackInfo tVar) {
        MediaPeriodHolder oVar = this.f17715j;
        if (oVar == null) {
            return m24871a(tVar);
        }
        return m24879a(oVar, j);
    }

    /* renamed from: a */
    public MediaPeriod m24869a(RendererCapabilities[] xVarArr, TrackSelector hVar, Allocator bVar, MediaSource sVar, Object obj, MediaPeriodInfo pVar) {
        MediaPeriodHolder oVar = this.f17715j;
        MediaPeriodHolder oVar2 = new MediaPeriodHolder(xVarArr, oVar == null ? pVar.f17700b : oVar.m25025a() + this.f17715j.f17556h.f17703e, hVar, bVar, sVar, obj, pVar);
        if (this.f17715j != null) {
            Assertions.m22985b(m24860f());
            this.f17715j.f17557i = oVar2;
        }
        this.f17717l = null;
        this.f17715j = oVar2;
        this.f17716k++;
        return oVar2.f17549a;
    }

    /* renamed from: b */
    public MediaPeriodHolder m24868b() {
        return this.f17715j;
    }

    /* renamed from: c */
    public MediaPeriodHolder m24863c() {
        return this.f17713h;
    }

    /* renamed from: d */
    public MediaPeriodHolder m24862d() {
        return this.f17714i;
    }

    /* renamed from: e */
    public MediaPeriodHolder m24861e() {
        return m24860f() ? this.f17713h : this.f17715j;
    }

    /* renamed from: f */
    public boolean m24860f() {
        return this.f17713h != null;
    }

    /* renamed from: g */
    public MediaPeriodHolder m24859g() {
        MediaPeriodHolder oVar = this.f17714i;
        Assertions.m22985b((oVar == null || oVar.f17557i == null) ? false : true);
        this.f17714i = this.f17714i.f17557i;
        return this.f17714i;
    }

    /* renamed from: h */
    public MediaPeriodHolder m24858h() {
        MediaPeriodHolder oVar = this.f17713h;
        if (oVar != null) {
            if (oVar == this.f17714i) {
                this.f17714i = oVar.f17557i;
            }
            this.f17713h.m25007e();
            this.f17716k--;
            if (this.f17716k == 0) {
                this.f17715j = null;
                this.f17717l = this.f17713h.f17550b;
                this.f17718m = this.f17713h.f17556h.f17699a.f18692d;
            }
            this.f17713h = this.f17713h.f17557i;
        } else {
            MediaPeriodHolder oVar2 = this.f17715j;
            this.f17713h = oVar2;
            this.f17714i = oVar2;
        }
        return this.f17713h;
    }

    /* renamed from: a */
    public boolean m24880a(MediaPeriodHolder oVar) {
        boolean z = false;
        Assertions.m22985b(oVar != null);
        this.f17715j = oVar;
        while (oVar.f17557i != null) {
            oVar = oVar.f17557i;
            if (oVar == this.f17714i) {
                this.f17714i = this.f17713h;
                z = true;
            }
            oVar.m25007e();
            this.f17716k--;
        }
        this.f17715j.f17557i = null;
        return z;
    }

    /* renamed from: b */
    public void m24864b(boolean z) {
        MediaPeriodHolder e = m24861e();
        if (e != null) {
            this.f17717l = z ? e.f17550b : null;
            this.f17718m = e.f17556h.f17699a.f18692d;
            e.m25007e();
            m24880a(e);
        } else if (!z) {
            this.f17717l = null;
        }
        this.f17713h = null;
        this.f17715j = null;
        this.f17714i = null;
        this.f17716k = 0;
    }

    /* renamed from: a */
    public boolean m24874a(MediaSource.C2729a aVar, long j) {
        int i = aVar.f18689a;
        MediaPeriodHolder oVar = null;
        int i2 = i;
        MediaPeriodHolder e = m24861e();
        while (e != null) {
            if (oVar == null) {
                e.f17556h = m24877a(e.f17556h, i2);
            } else if (i2 == -1 || !e.f17550b.equals(this.f17710e.mo24154a(i2, this.f17707b, true).f15314b)) {
                return !m24880a(oVar);
            } else {
                MediaPeriodInfo a = m24879a(oVar, j);
                if (a == null) {
                    return !m24880a(oVar);
                }
                e.f17556h = m24877a(e.f17556h, i2);
                if (!m24878a(e, a)) {
                    return !m24880a(oVar);
                }
            }
            if (e.f17556h.f17704f) {
                i2 = this.f17710e.m26248a(i2, this.f17707b, this.f17708c, this.f17711f, this.f17712g);
            }
            e = e.f17557i;
            oVar = e;
        }
        return true;
    }

    /* renamed from: a */
    public MediaPeriodInfo m24877a(MediaPeriodInfo pVar, int i) {
        return m24876a(pVar, pVar.f17699a.m24131a(i));
    }

    /* renamed from: a */
    public MediaSource.C2729a m24885a(int i, long j) {
        return m24884a(i, j, m24867b(i));
    }

    /* renamed from: a */
    private MediaSource.C2729a m24884a(int i, long j, long j2) {
        this.f17710e.m26249a(i, this.f17707b);
        int a = this.f17707b.m26239a(j);
        if (a == -1) {
            return new MediaSource.C2729a(i, j2);
        }
        return new MediaSource.C2729a(i, a, this.f17707b.m26235b(a), j2);
    }

    /* renamed from: b */
    private long m24867b(int i) {
        int a;
        Object obj = this.f17710e.mo24154a(i, this.f17707b, true).f15314b;
        int i2 = this.f17707b.f15315c;
        Object obj2 = this.f17717l;
        if (!(obj2 == null || (a = this.f17710e.mo24152a(obj2)) == -1 || this.f17710e.m26249a(a, this.f17707b).f15315c != i2)) {
            return this.f17718m;
        }
        for (MediaPeriodHolder e = m24861e(); e != null; e = e.f17557i) {
            if (e.f17550b.equals(obj)) {
                return e.f17556h.f17699a.f18692d;
            }
        }
        for (MediaPeriodHolder e2 = m24861e(); e2 != null; e2 = e2.f17557i) {
            int a2 = this.f17710e.mo24152a(e2.f17550b);
            if (a2 != -1 && this.f17710e.m26249a(a2, this.f17707b).f15315c == i2) {
                return e2.f17556h.f17699a.f18692d;
            }
        }
        long j = this.f17709d;
        this.f17709d = 1 + j;
        return j;
    }

    /* renamed from: a */
    private boolean m24878a(MediaPeriodHolder oVar, MediaPeriodInfo pVar) {
        MediaPeriodInfo pVar2 = oVar.f17556h;
        return pVar2.f17700b == pVar.f17700b && pVar2.f17701c == pVar.f17701c && pVar2.f17699a.equals(pVar.f17699a);
    }

    /* renamed from: i */
    private boolean m24857i() {
        MediaPeriodHolder e = m24861e();
        if (e == null) {
            return true;
        }
        while (true) {
            int a = this.f17710e.m26248a(e.f17556h.f17699a.f18689a, this.f17707b, this.f17708c, this.f17711f, this.f17712g);
            while (e.f17557i != null && !e.f17556h.f17704f) {
                e = e.f17557i;
            }
            if (a == -1 || e.f17557i == null || e.f17557i.f17556h.f17699a.f18689a != a) {
                break;
            }
            e = e.f17557i;
        }
        boolean a2 = m24880a(e);
        e.f17556h = m24876a(e.f17556h, e.f17556h.f17699a);
        return !a2 || !m24860f();
    }

    /* renamed from: a */
    private MediaPeriodInfo m24871a(PlaybackInfo tVar) {
        return m24873a(tVar.f18968c, tVar.f18970e, tVar.f18969d);
    }

    @Nullable
    /* renamed from: a */
    private MediaPeriodInfo m24879a(MediaPeriodHolder oVar, long j) {
        int i;
        MediaPeriodInfo pVar = oVar.f17556h;
        if (pVar.f17704f) {
            int a = this.f17710e.m26248a(pVar.f17699a.f18689a, this.f17707b, this.f17708c, this.f17711f, this.f17712g);
            if (a == -1) {
                return null;
            }
            int i2 = this.f17710e.mo24154a(a, this.f17707b, true).f15315c;
            Object obj = this.f17707b.f15314b;
            long j2 = pVar.f17699a.f18692d;
            long j3 = 0;
            if (this.f17710e.m26247a(i2, this.f17708c).f15324f == a) {
                Pair<Integer, Long> a2 = this.f17710e.m26244a(this.f17708c, this.f17707b, i2, C2423C.f15137b, Math.max(0L, (oVar.m25025a() + pVar.f17703e) - j));
                if (a2 == null) {
                    return null;
                }
                i = ((Integer) a2.first).intValue();
                j3 = ((Long) a2.second).longValue();
                if (oVar.f17557i == null || !oVar.f17557i.f17550b.equals(obj)) {
                    j2 = this.f17709d;
                    this.f17709d = 1 + j2;
                } else {
                    j2 = oVar.f17557i.f17556h.f17699a.f18692d;
                }
            } else {
                i = a;
            }
            return m24873a(m24884a(i, j3, j2), j3, j3);
        }
        MediaSource.C2729a aVar = pVar.f17699a;
        this.f17710e.m26249a(aVar.f18689a, this.f17707b);
        if (aVar.m24132a()) {
            int i3 = aVar.f18690b;
            int d = this.f17707b.m26228d(i3);
            if (d == -1) {
                return null;
            }
            int a3 = this.f17707b.m26240a(i3, aVar.f18691c);
            if (a3 >= d) {
                return m24866b(aVar.f18689a, pVar.f17702d, aVar.f18692d);
            }
            if (!this.f17707b.m26234b(i3, a3)) {
                return null;
            }
            return m24886a(aVar.f18689a, i3, a3, pVar.f17702d, aVar.f18692d);
        } else if (pVar.f17701c != Long.MIN_VALUE) {
            int a4 = this.f17707b.m26239a(pVar.f17701c);
            if (a4 == -1) {
                return m24866b(aVar.f18689a, pVar.f17701c, aVar.f18692d);
            }
            int b = this.f17707b.m26235b(a4);
            if (!this.f17707b.m26234b(a4, b)) {
                return null;
            }
            return m24886a(aVar.f18689a, a4, b, pVar.f17701c, aVar.f18692d);
        } else {
            int e = this.f17707b.m26227e();
            if (e == 0) {
                return null;
            }
            int i4 = e - 1;
            if (this.f17707b.m26241a(i4) != Long.MIN_VALUE || this.f17707b.m26231c(i4)) {
                return null;
            }
            int b2 = this.f17707b.m26235b(i4);
            if (!this.f17707b.m26234b(i4, b2)) {
                return null;
            }
            return m24886a(aVar.f18689a, i4, b2, this.f17707b.m26236b(), aVar.f18692d);
        }
    }

    /* renamed from: a */
    private MediaPeriodInfo m24876a(MediaPeriodInfo pVar, MediaSource.C2729a aVar) {
        long j;
        long j2 = pVar.f17700b;
        long j3 = pVar.f17701c;
        boolean b = m24865b(aVar, j3);
        boolean a = m24872a(aVar, b);
        this.f17710e.m26249a(aVar.f18689a, this.f17707b);
        if (aVar.m24132a()) {
            j = this.f17707b.m26230c(aVar.f18690b, aVar.f18691c);
        } else {
            j = j3 == Long.MIN_VALUE ? this.f17707b.m26236b() : j3;
        }
        return new MediaPeriodInfo(aVar, j2, j3, pVar.f17702d, j, b, a);
    }

    /* renamed from: a */
    private MediaPeriodInfo m24873a(MediaSource.C2729a aVar, long j, long j2) {
        this.f17710e.m26249a(aVar.f18689a, this.f17707b);
        if (!aVar.m24132a()) {
            return m24866b(aVar.f18689a, j2, aVar.f18692d);
        }
        if (!this.f17707b.m26234b(aVar.f18690b, aVar.f18691c)) {
            return null;
        }
        return m24886a(aVar.f18689a, aVar.f18690b, aVar.f18691c, j, aVar.f18692d);
    }

    /* renamed from: a */
    private MediaPeriodInfo m24886a(int i, int i2, int i3, long j, long j2) {
        MediaSource.C2729a aVar = new MediaSource.C2729a(i, i2, i3, j2);
        boolean b = m24865b(aVar, Long.MIN_VALUE);
        boolean a = m24872a(aVar, b);
        return new MediaPeriodInfo(aVar, i3 == this.f17707b.m26235b(i2) ? this.f17707b.m26226f() : 0L, Long.MIN_VALUE, j, this.f17710e.m26249a(aVar.f18689a, this.f17707b).m26230c(aVar.f18690b, aVar.f18691c), b, a);
    }

    /* renamed from: b */
    private MediaPeriodInfo m24866b(int i, long j, long j2) {
        MediaSource.C2729a aVar = new MediaSource.C2729a(i, j2);
        this.f17710e.m26249a(aVar.f18689a, this.f17707b);
        int b = this.f17707b.m26233b(j);
        long a = b == -1 ? Long.MIN_VALUE : this.f17707b.m26241a(b);
        boolean b2 = m24865b(aVar, a);
        return new MediaPeriodInfo(aVar, j, a, C2423C.f15137b, a == Long.MIN_VALUE ? this.f17707b.m26236b() : a, b2, m24872a(aVar, b2));
    }

    /* renamed from: b */
    private boolean m24865b(MediaSource.C2729a aVar, long j) {
        int e = this.f17710e.m26249a(aVar.f18689a, this.f17707b).m26227e();
        if (e == 0) {
            return true;
        }
        int i = e - 1;
        boolean a = aVar.m24132a();
        if (this.f17707b.m26241a(i) != Long.MIN_VALUE) {
            return !a && j == Long.MIN_VALUE;
        }
        int d = this.f17707b.m26228d(i);
        if (d == -1) {
            return false;
        }
        if (!(a && aVar.f18690b == i && aVar.f18691c == d + (-1))) {
            return !a && this.f17707b.m26235b(i) == d;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m24872a(MediaSource.C2729a aVar, boolean z) {
        return !this.f17710e.m26247a(this.f17710e.m26249a(aVar.f18689a, this.f17707b).f15315c, this.f17708c).f15323e && this.f17710e.m26243b(aVar.f18689a, this.f17707b, this.f17708c, this.f17711f, this.f17712g) && z;
    }
}
