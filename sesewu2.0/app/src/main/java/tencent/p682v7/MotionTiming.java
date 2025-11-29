package tencent.p682v7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import tencent.p583s1.outline;

/* renamed from: tencent.v7.i */
/* loaded from: classes.dex */
public class MotionTiming {

    /* renamed from: a */
    public long f22495a;

    /* renamed from: b */
    public long f22496b;

    /* renamed from: c */
    public TimeInterpolator f22497c;

    /* renamed from: d */
    public int f22498d;

    /* renamed from: e */
    public int f22499e;

    public MotionTiming(long j, long j2) {
        this.f22495a = 0L;
        this.f22496b = 300L;
        this.f22497c = null;
        this.f22498d = 0;
        this.f22499e = 1;
        this.f22495a = j;
        this.f22496b = j2;
    }

    /* renamed from: a */
    public void m2295a(Animator animator) {
        animator.setStartDelay(this.f22495a);
        animator.setDuration(this.f22496b);
        animator.setInterpolator(m2294b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f22498d);
            valueAnimator.setRepeatMode(this.f22499e);
        }
    }

    /* renamed from: b */
    public TimeInterpolator m2294b() {
        TimeInterpolator timeInterpolator = this.f22497c;
        return timeInterpolator != null ? timeInterpolator : AnimationUtils.f22476b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionTiming)) {
            return false;
        }
        MotionTiming iVar = (MotionTiming) obj;
        if (this.f22495a == iVar.f22495a && this.f22496b == iVar.f22496b && this.f22498d == iVar.f22498d && this.f22499e == iVar.f22499e) {
            return m2294b().getClass().equals(iVar.m2294b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j = this.f22495a;
        long j2 = this.f22496b;
        return ((((m2294b().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31)) * 31) + this.f22498d) * 31) + this.f22499e;
    }

    public String toString() {
        StringBuilder P = outline.m3650P('\n');
        P.append(MotionTiming.class.getName());
        P.append('{');
        P.append(Integer.toHexString(System.identityHashCode(this)));
        P.append(" delay: ");
        P.append(this.f22495a);
        P.append(" duration: ");
        P.append(this.f22496b);
        P.append(" interpolator: ");
        P.append(m2294b().getClass());
        P.append(" repeatCount: ");
        P.append(this.f22498d);
        P.append(" repeatMode: ");
        return outline.m3656J(P, this.f22499e, "}\n");
    }

    public MotionTiming(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f22495a = 0L;
        this.f22496b = 300L;
        this.f22497c = null;
        this.f22498d = 0;
        this.f22499e = 1;
        this.f22495a = j;
        this.f22496b = j2;
        this.f22497c = timeInterpolator;
    }
}
