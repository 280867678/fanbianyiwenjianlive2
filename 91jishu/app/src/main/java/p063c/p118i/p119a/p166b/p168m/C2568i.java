package p063c.p118i.p119a.p166b.p168m;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: c.i.a.b.m.i */
/* loaded from: classes.dex */
public class C2568i {

    /* renamed from: a */
    private long f11745a;

    /* renamed from: b */
    private long f11746b;

    /* renamed from: c */
    private TimeInterpolator f11747c;

    /* renamed from: d */
    private int f11748d;

    /* renamed from: e */
    private int f11749e;

    public C2568i(long j, long j2) {
        this.f11745a = 0L;
        this.f11746b = 300L;
        this.f11747c = null;
        this.f11748d = 0;
        this.f11749e = 1;
        this.f11745a = j;
        this.f11746b = j2;
    }

    public C2568i(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f11745a = 0L;
        this.f11746b = 300L;
        this.f11747c = null;
        this.f11748d = 0;
        this.f11749e = 1;
        this.f11745a = j;
        this.f11746b = j2;
        this.f11747c = timeInterpolator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2568i m16745b(ValueAnimator valueAnimator) {
        C2568i c2568i = new C2568i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m16741f(valueAnimator));
        c2568i.f11748d = valueAnimator.getRepeatCount();
        c2568i.f11749e = valueAnimator.getRepeatMode();
        return c2568i;
    }

    /* renamed from: f */
    private static TimeInterpolator m16741f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? C2560a.f11731b : interpolator instanceof AccelerateInterpolator ? C2560a.f11732c : interpolator instanceof DecelerateInterpolator ? C2560a.f11733d : interpolator;
    }

    /* renamed from: a */
    public void m16746a(Animator animator) {
        animator.setStartDelay(m16744c());
        animator.setDuration(m16743d());
        animator.setInterpolator(m16742e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m16740g());
            valueAnimator.setRepeatMode(m16739h());
        }
    }

    /* renamed from: c */
    public long m16744c() {
        return this.f11745a;
    }

    /* renamed from: d */
    public long m16743d() {
        return this.f11746b;
    }

    /* renamed from: e */
    public TimeInterpolator m16742e() {
        TimeInterpolator timeInterpolator = this.f11747c;
        return timeInterpolator != null ? timeInterpolator : C2560a.f11731b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2568i)) {
            return false;
        }
        C2568i c2568i = (C2568i) obj;
        if (m16744c() != c2568i.m16744c() || m16743d() != c2568i.m16743d() || m16740g() != c2568i.m16740g() || m16739h() != c2568i.m16739h()) {
            return false;
        }
        return m16742e().getClass().equals(c2568i.m16742e().getClass());
    }

    /* renamed from: g */
    public int m16740g() {
        return this.f11748d;
    }

    /* renamed from: h */
    public int m16739h() {
        return this.f11749e;
    }

    public int hashCode() {
        return (((((((((int) (m16744c() ^ (m16744c() >>> 32))) * 31) + ((int) (m16743d() ^ (m16743d() >>> 32)))) * 31) + m16742e().getClass().hashCode()) * 31) + m16740g()) * 31) + m16739h();
    }

    public String toString() {
        return '\n' + C2568i.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m16744c() + " duration: " + m16743d() + " interpolator: " + m16742e().getClass() + " repeatCount: " + m16740g() + " repeatMode: " + m16739h() + "}\n";
    }
}
