package p063c.p120j.p121a.p168b.p170m;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: c.j.a.b.m.i */
/* loaded from: classes.dex */
public class C2592i {

    /* renamed from: a */
    private long f11773a;

    /* renamed from: b */
    private long f11774b;

    /* renamed from: c */
    private TimeInterpolator f11775c;

    /* renamed from: d */
    private int f11776d;

    /* renamed from: e */
    private int f11777e;

    public C2592i(long j, long j2) {
        this.f11773a = 0L;
        this.f11774b = 300L;
        this.f11775c = null;
        this.f11776d = 0;
        this.f11777e = 1;
        this.f11773a = j;
        this.f11774b = j2;
    }

    public C2592i(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f11773a = 0L;
        this.f11774b = 300L;
        this.f11775c = null;
        this.f11776d = 0;
        this.f11777e = 1;
        this.f11773a = j;
        this.f11774b = j2;
        this.f11775c = timeInterpolator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2592i m17752b(ValueAnimator valueAnimator) {
        C2592i c2592i = new C2592i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m17748f(valueAnimator));
        c2592i.f11776d = valueAnimator.getRepeatCount();
        c2592i.f11777e = valueAnimator.getRepeatMode();
        return c2592i;
    }

    /* renamed from: f */
    private static TimeInterpolator m17748f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? C2584a.f11759b : interpolator instanceof AccelerateInterpolator ? C2584a.f11760c : interpolator instanceof DecelerateInterpolator ? C2584a.f11761d : interpolator;
    }

    /* renamed from: a */
    public void m17753a(Animator animator) {
        animator.setStartDelay(m17751c());
        animator.setDuration(m17750d());
        animator.setInterpolator(m17749e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m17747g());
            valueAnimator.setRepeatMode(m17746h());
        }
    }

    /* renamed from: c */
    public long m17751c() {
        return this.f11773a;
    }

    /* renamed from: d */
    public long m17750d() {
        return this.f11774b;
    }

    /* renamed from: e */
    public TimeInterpolator m17749e() {
        TimeInterpolator timeInterpolator = this.f11775c;
        return timeInterpolator != null ? timeInterpolator : C2584a.f11759b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2592i)) {
            return false;
        }
        C2592i c2592i = (C2592i) obj;
        if (m17751c() != c2592i.m17751c() || m17750d() != c2592i.m17750d() || m17747g() != c2592i.m17747g() || m17746h() != c2592i.m17746h()) {
            return false;
        }
        return m17749e().getClass().equals(c2592i.m17749e().getClass());
    }

    /* renamed from: g */
    public int m17747g() {
        return this.f11776d;
    }

    /* renamed from: h */
    public int m17746h() {
        return this.f11777e;
    }

    public int hashCode() {
        return (((((((((int) (m17751c() ^ (m17751c() >>> 32))) * 31) + ((int) (m17750d() ^ (m17750d() >>> 32)))) * 31) + m17749e().getClass().hashCode()) * 31) + m17747g()) * 31) + m17746h();
    }

    public String toString() {
        return '\n' + C2592i.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m17751c() + " duration: " + m17750d() + " interpolator: " + m17749e().getClass() + " repeatCount: " + m17747g() + " repeatMode: " + m17746h() + "}\n";
    }
}
