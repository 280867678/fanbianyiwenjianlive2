package p063c.p118i.p119a.p166b.p168m;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: c.i.a.b.m.i */
/* loaded from: classes.dex */
public class C2550i {

    /* renamed from: a */
    private long f11739a;

    /* renamed from: b */
    private long f11740b;

    /* renamed from: c */
    private TimeInterpolator f11741c;

    /* renamed from: d */
    private int f11742d;

    /* renamed from: e */
    private int f11743e;

    public C2550i(long j, long j2) {
        this.f11739a = 0L;
        this.f11740b = 300L;
        this.f11741c = null;
        this.f11742d = 0;
        this.f11743e = 1;
        this.f11739a = j;
        this.f11740b = j2;
    }

    public C2550i(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f11739a = 0L;
        this.f11740b = 300L;
        this.f11741c = null;
        this.f11742d = 0;
        this.f11743e = 1;
        this.f11739a = j;
        this.f11740b = j2;
        this.f11741c = timeInterpolator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2550i m12667b(ValueAnimator valueAnimator) {
        C2550i c2550i = new C2550i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m12668f(valueAnimator));
        c2550i.f11742d = valueAnimator.getRepeatCount();
        c2550i.f11743e = valueAnimator.getRepeatMode();
        return c2550i;
    }

    /* renamed from: f */
    private static TimeInterpolator m12668f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? C2542a.f11725b : interpolator instanceof AccelerateInterpolator ? C2542a.f11726c : interpolator instanceof DecelerateInterpolator ? C2542a.f11727d : interpolator;
    }

    /* renamed from: a */
    public void mo9192a(Animator animator) {
        animator.setStartDelay(mo9193c());
        animator.setDuration(mo9194d());
        animator.setInterpolator(mo9195e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(mo9197g());
            valueAnimator.setRepeatMode(mo9198h());
        }
    }

    /* renamed from: c */
    public long mo9193c() {
        return this.f11739a;
    }

    /* renamed from: d */
    public long mo9194d() {
        return this.f11740b;
    }

    /* renamed from: e */
    public TimeInterpolator mo9195e() {
        TimeInterpolator timeInterpolator = this.f11741c;
        return timeInterpolator != null ? timeInterpolator : C2542a.f11725b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2550i)) {
            return false;
        }
        C2550i c2550i = (C2550i) obj;
        if (mo9193c() != c2550i.mo9193c() || mo9194d() != c2550i.mo9194d() || mo9197g() != c2550i.mo9197g() || mo9198h() != c2550i.mo9198h()) {
            return false;
        }
        return mo9195e().getClass().equals(c2550i.mo9195e().getClass());
    }

    /* renamed from: g */
    public int mo9197g() {
        return this.f11742d;
    }

    /* renamed from: h */
    public int mo9198h() {
        return this.f11743e;
    }

    public int hashCode() {
        return (((((((((int) (mo9193c() ^ (mo9193c() >>> 32))) * 31) + ((int) (mo9194d() ^ (mo9194d() >>> 32)))) * 31) + mo9195e().getClass().hashCode()) * 31) + mo9197g()) * 31) + mo9198h();
    }

    public String toString() {
        return '\n' + C2550i.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + mo9193c() + " duration: " + mo9194d() + " interpolator: " + mo9195e().getClass() + " repeatCount: " + mo9197g() + " repeatMode: " + mo9198h() + "}\n";
    }
}
