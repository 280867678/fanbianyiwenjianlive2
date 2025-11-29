package b.b.a.a.c;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public long f2044a;

    /* renamed from: b  reason: collision with root package name */
    public long f2045b;

    /* renamed from: c  reason: collision with root package name */
    public TimeInterpolator f2046c;

    /* renamed from: d  reason: collision with root package name */
    public int f2047d;

    /* renamed from: e  reason: collision with root package name */
    public int f2048e;

    public h(long j, long j2) {
        this.f2044a = 0L;
        this.f2045b = 300L;
        this.f2046c = null;
        this.f2047d = 0;
        this.f2048e = 1;
        this.f2044a = j;
        this.f2045b = j2;
    }

    public h(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f2044a = 0L;
        this.f2045b = 300L;
        this.f2046c = null;
        this.f2047d = 0;
        this.f2048e = 1;
        this.f2044a = j;
        this.f2045b = j2;
        this.f2046c = timeInterpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.f2044a);
        animator.setDuration(this.f2045b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f2047d);
            valueAnimator.setRepeatMode(this.f2048e);
        }
    }

    public TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f2046c;
        return timeInterpolator != null ? timeInterpolator : a.f2030b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f2044a == hVar.f2044a && this.f2045b == hVar.f2045b && this.f2047d == hVar.f2047d && this.f2048e == hVar.f2048e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j = this.f2044a;
        long j2 = this.f2045b;
        return ((((b().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31) + this.f2047d) * 31) + this.f2048e;
    }

    public String toString() {
        return '\n' + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f2044a + " duration: " + this.f2045b + " interpolator: " + b().getClass() + " repeatCount: " + this.f2047d + " repeatMode: " + this.f2048e + "}\n";
    }
}
