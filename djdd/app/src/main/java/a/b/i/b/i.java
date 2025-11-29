package a.b.i.b;

import a.b.a.g0;
import a.b.a.h0;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* compiled from: MotionTiming.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private long f119a;

    /* renamed from: b  reason: collision with root package name */
    private long f120b;
    @h0

    /* renamed from: c  reason: collision with root package name */
    private TimeInterpolator f121c;

    /* renamed from: d  reason: collision with root package name */
    private int f122d;

    /* renamed from: e  reason: collision with root package name */
    private int f123e;

    public i(long j2, long j3) {
        this.f119a = 0L;
        this.f120b = 300L;
        this.f121c = null;
        this.f122d = 0;
        this.f123e = 1;
        this.f119a = j2;
        this.f120b = j3;
    }

    public void a(Animator animator) {
        animator.setStartDelay(a());
        animator.setDuration(b());
        animator.setInterpolator(c());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(d());
            valueAnimator.setRepeatMode(e());
        }
    }

    public long b() {
        return this.f120b;
    }

    public TimeInterpolator c() {
        TimeInterpolator timeInterpolator = this.f121c;
        return timeInterpolator != null ? timeInterpolator : a.FAST_OUT_SLOW_IN_INTERPOLATOR;
    }

    public int d() {
        return this.f122d;
    }

    public int e() {
        return this.f123e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (a() == iVar.a() && b() == iVar.b() && d() == iVar.d() && e() == iVar.e()) {
            return c().getClass().equals(iVar.c().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (a() ^ (a() >>> 32))) * 31) + ((int) (b() ^ (b() >>> 32)))) * 31) + c().getClass().hashCode()) * 31) + d()) * 31) + e();
    }

    public String toString() {
        return '\n' + i.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + a() + " duration: " + b() + " interpolator: " + c().getClass() + " repeatCount: " + d() + " repeatMode: " + e() + "}\n";
    }

    private static TimeInterpolator b(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return a.FAST_OUT_SLOW_IN_INTERPOLATOR;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.FAST_OUT_LINEAR_IN_INTERPOLATOR;
        }
        return interpolator instanceof DecelerateInterpolator ? a.LINEAR_OUT_SLOW_IN_INTERPOLATOR : interpolator;
    }

    public long a() {
        return this.f119a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), b(valueAnimator));
        iVar.f122d = valueAnimator.getRepeatCount();
        iVar.f123e = valueAnimator.getRepeatMode();
        return iVar;
    }

    public i(long j2, long j3, @g0 TimeInterpolator timeInterpolator) {
        this.f119a = 0L;
        this.f120b = 300L;
        this.f121c = null;
        this.f122d = 0;
        this.f123e = 1;
        this.f119a = j2;
        this.f120b = j3;
        this.f121c = timeInterpolator;
    }
}
