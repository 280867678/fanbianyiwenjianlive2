package android.support.design.p015a;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: android.support.design.a.i */
/* loaded from: classes.dex */
public class MotionTiming {

    /* renamed from: a */
    private long f836a;

    /* renamed from: b */
    private long f837b;

    /* renamed from: c */
    private TimeInterpolator f838c;

    /* renamed from: d */
    private int f839d;

    /* renamed from: e */
    private int f840e;

    public MotionTiming(long j, long j2) {
        this.f836a = 0L;
        this.f837b = 300L;
        this.f838c = null;
        this.f839d = 0;
        this.f840e = 1;
        this.f836a = j;
        this.f837b = j2;
    }

    public MotionTiming(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f836a = 0L;
        this.f837b = 300L;
        this.f838c = null;
        this.f839d = 0;
        this.f840e = 1;
        this.f836a = j;
        this.f837b = j2;
        this.f838c = timeInterpolator;
    }

    /* renamed from: a */
    public void m25632a(Animator animator) {
        animator.setStartDelay(m25633a());
        animator.setDuration(m25630b());
        animator.setInterpolator(m25628c());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m25627d());
            valueAnimator.setRepeatMode(m25626e());
        }
    }

    /* renamed from: a */
    public long m25633a() {
        return this.f836a;
    }

    /* renamed from: b */
    public long m25630b() {
        return this.f837b;
    }

    /* renamed from: c */
    public TimeInterpolator m25628c() {
        TimeInterpolator timeInterpolator = this.f838c;
        return timeInterpolator != null ? timeInterpolator : AnimationUtils.f823b;
    }

    /* renamed from: d */
    public int m25627d() {
        return this.f839d;
    }

    /* renamed from: e */
    public int m25626e() {
        return this.f840e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static MotionTiming m25631a(ValueAnimator valueAnimator) {
        MotionTiming iVar = new MotionTiming(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m25629b(valueAnimator));
        iVar.f839d = valueAnimator.getRepeatCount();
        iVar.f840e = valueAnimator.getRepeatMode();
        return iVar;
    }

    /* renamed from: b */
    private static TimeInterpolator m25629b(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return AnimationUtils.f823b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return AnimationUtils.f824c;
        }
        return interpolator instanceof DecelerateInterpolator ? AnimationUtils.f825d : interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MotionTiming iVar = (MotionTiming) obj;
        if (m25633a() == iVar.m25633a() && m25630b() == iVar.m25630b() && m25627d() == iVar.m25627d() && m25626e() == iVar.m25626e()) {
            return m25628c().getClass().equals(iVar.m25628c().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (m25633a() ^ (m25633a() >>> 32))) * 31) + ((int) (m25630b() ^ (m25630b() >>> 32)))) * 31) + m25628c().getClass().hashCode()) * 31) + m25627d()) * 31) + m25626e();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m25633a() + " duration: " + m25630b() + " interpolator: " + m25628c().getClass() + " repeatCount: " + m25627d() + " repeatMode: " + m25626e() + "}\n";
    }
}
