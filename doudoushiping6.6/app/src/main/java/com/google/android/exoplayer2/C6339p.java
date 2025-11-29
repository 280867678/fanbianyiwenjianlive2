package com.google.android.exoplayer2;

import android.util.Log;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.C6403d;
import com.google.android.exoplayer2.source.C6522m;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.AbstractC6690h;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.trackselection.C6692i;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.p */
/* loaded from: classes4.dex */
final class C6339p {

    /* renamed from: l */
    private static final String f19811l = "MediaPeriodHolder";

    /* renamed from: a */
    public final AbstractC6539r f19812a;

    /* renamed from: b */
    public final Object f19813b;

    /* renamed from: c */
    public final AbstractC6588x[] f19814c;

    /* renamed from: d */
    public final boolean[] f19815d;

    /* renamed from: e */
    public long f19816e;

    /* renamed from: f */
    public boolean f19817f;

    /* renamed from: g */
    public boolean f19818g;

    /* renamed from: h */
    public C6340q f19819h;

    /* renamed from: i */
    public C6339p f19820i;

    /* renamed from: j */
    public TrackGroupArray f19821j;

    /* renamed from: k */
    public C6692i f19822k;

    /* renamed from: m */
    private final AbstractC5951aa[] f19823m;

    /* renamed from: n */
    private final AbstractC6690h f19824n;

    /* renamed from: o */
    private final AbstractC6541s f19825o;

    /* renamed from: p */
    private C6692i f19826p;

    public C6339p(AbstractC5951aa[] aaVarArr, long j, AbstractC6690h hVar, AbstractC6750b bVar, AbstractC6541s sVar, Object obj, C6340q qVar) {
        this.f19823m = aaVarArr;
        this.f19816e = j - qVar.f19828b;
        this.f19824n = hVar;
        this.f19825o = sVar;
        this.f19813b = C6808a.m47828a(obj);
        this.f19819h = qVar;
        this.f19814c = new AbstractC6588x[aaVarArr.length];
        this.f19815d = new boolean[aaVarArr.length];
        AbstractC6539r a = sVar.mo48928a(qVar.f19827a, bVar);
        this.f19812a = qVar.f19829c != Long.MIN_VALUE ? new C6403d(a, true, 0L, qVar.f19829c) : a;
    }

    /* renamed from: a */
    public long m49723a(long j) {
        return j + m49725a();
    }

    /* renamed from: b */
    public long m49715b(long j) {
        return j - m49725a();
    }

    /* renamed from: a */
    public long m49725a() {
        return this.f19816e;
    }

    /* renamed from: b */
    public boolean m49717b() {
        return this.f19817f && (!this.f19818g || this.f19812a.mo48769d() == Long.MIN_VALUE);
    }

    /* renamed from: c */
    public long m49712c() {
        return this.f19819h.f19831e;
    }

    /* renamed from: a */
    public long m49719a(boolean z) {
        if (!this.f19817f) {
            return this.f19819h.f19828b;
        }
        long d = this.f19812a.mo48769d();
        return (d != Long.MIN_VALUE || !z) ? d : this.f19819h.f19831e;
    }

    /* renamed from: d */
    public long m49709d() {
        if (!this.f19817f) {
            return 0L;
        }
        return this.f19812a.mo48768e();
    }

    /* renamed from: a */
    public void m49724a(float f) throws ExoPlaybackException {
        this.f19817f = true;
        this.f19821j = this.f19812a.mo48847b();
        m49716b(f);
        long a = m49722a(this.f19819h.f19828b, false);
        this.f19816e += this.f19819h.f19828b - a;
        this.f19819h = this.f19819h.m49705a(a);
    }

    /* renamed from: c */
    public void m49711c(long j) {
        if (this.f19817f) {
            this.f19812a.mo48771a(m49715b(j));
        }
    }

    /* renamed from: d */
    public void m49708d(long j) {
        this.f19812a.mo48770c(m49715b(j));
    }

    /* renamed from: b */
    public boolean m49716b(float f) throws ExoPlaybackException {
        AbstractC6687f[] a;
        C6692i a2 = this.f19824n.mo48317a(this.f19823m, this.f19821j);
        if (a2.m48313a(this.f19826p)) {
            return false;
        }
        this.f19822k = a2;
        for (AbstractC6687f fVar : this.f19822k.f21845c.m48321a()) {
            if (fVar != null) {
                fVar.mo48338a(f);
            }
        }
        return true;
    }

    /* renamed from: a */
    public long m49722a(long j, boolean z) {
        return m49721a(j, z, new boolean[this.f19823m.length]);
    }

    /* renamed from: a */
    public long m49721a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= this.f19822k.f21843a) {
                break;
            }
            boolean[] zArr2 = this.f19815d;
            if (z || !this.f19822k.m48312a(this.f19826p, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m49718a(this.f19814c);
        m49720a(this.f19822k);
        C6689g gVar = this.f19822k.f21845c;
        long a = this.f19812a.mo48848a(gVar.m48321a(), this.f19815d, this.f19814c, zArr, j);
        m49713b(this.f19814c);
        this.f19818g = false;
        int i2 = 0;
        while (true) {
            AbstractC6588x[] xVarArr = this.f19814c;
            if (i2 >= xVarArr.length) {
                return a;
            }
            if (xVarArr[i2] != null) {
                C6808a.m47822b(this.f19822k.m48314a(i2));
                if (this.f19823m[i2].mo47358a() != 5) {
                    this.f19818g = true;
                }
            } else {
                C6808a.m47822b(gVar.m48320a(i2) == null);
            }
            i2++;
        }
    }

    /* renamed from: e */
    public void m49707e() {
        m49720a((C6692i) null);
        try {
            if (this.f19819h.f19829c != Long.MIN_VALUE) {
                this.f19825o.mo48929a(((C6403d) this.f19812a).f20094a);
            } else {
                this.f19825o.mo48929a(this.f19812a);
            }
        } catch (RuntimeException e) {
            Log.e(f19811l, "Period release failed.", e);
        }
    }

    /* renamed from: a */
    private void m49720a(C6692i iVar) {
        C6692i iVar2 = this.f19826p;
        if (iVar2 != null) {
            m49710c(iVar2);
        }
        this.f19826p = iVar;
        C6692i iVar3 = this.f19826p;
        if (iVar3 != null) {
            m49714b(iVar3);
        }
    }

    /* renamed from: b */
    private void m49714b(C6692i iVar) {
        for (int i = 0; i < iVar.f21843a; i++) {
            boolean a = iVar.m48314a(i);
            AbstractC6687f a2 = iVar.f21845c.m48320a(i);
            if (a && a2 != null) {
                a2.mo48328d();
            }
        }
    }

    /* renamed from: c */
    private void m49710c(C6692i iVar) {
        for (int i = 0; i < iVar.f21843a; i++) {
            boolean a = iVar.m48314a(i);
            AbstractC6687f a2 = iVar.f21845c.m48320a(i);
            if (a && a2 != null) {
                a2.mo48327e();
            }
        }
    }

    /* renamed from: a */
    private void m49718a(AbstractC6588x[] xVarArr) {
        int i = 0;
        while (true) {
            AbstractC5951aa[] aaVarArr = this.f19823m;
            if (i < aaVarArr.length) {
                if (aaVarArr[i].mo47358a() == 5) {
                    xVarArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m49713b(AbstractC6588x[] xVarArr) {
        int i = 0;
        while (true) {
            AbstractC5951aa[] aaVarArr = this.f19823m;
            if (i < aaVarArr.length) {
                if (aaVarArr[i].mo47358a() == 5 && this.f19822k.m48314a(i)) {
                    xVarArr[i] = new C6522m();
                }
                i++;
            } else {
                return;
            }
        }
    }
}
