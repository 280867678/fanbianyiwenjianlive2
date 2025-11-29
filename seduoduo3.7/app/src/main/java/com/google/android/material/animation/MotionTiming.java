package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class MotionTiming {

    /* renamed from: a */
    public long f22147a;

    /* renamed from: b */
    public long f22148b;
    @Nullable

    /* renamed from: c */
    public TimeInterpolator f22149c;

    /* renamed from: d */
    public int f22150d;

    /* renamed from: e */
    public int f22151e;

    public MotionTiming(long j, long j2) {
        this.f22147a = 0L;
        this.f22148b = 300L;
        this.f22149c = null;
        this.f22150d = 0;
        this.f22151e = 1;
        this.f22147a = j;
        this.f22148b = j2;
    }

    /* renamed from: a */
    public void m21804a(@NonNull Animator animator) {
        animator.setStartDelay(m21805a());
        animator.setDuration(m21802b());
        animator.setInterpolator(m21800c());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m21799d());
            valueAnimator.setRepeatMode(m21798e());
        }
    }

    /* renamed from: b */
    public long m21802b() {
        return this.f22148b;
    }

    @Nullable
    /* renamed from: c */
    public TimeInterpolator m21800c() {
        TimeInterpolator timeInterpolator = this.f22149c;
        return timeInterpolator != null ? timeInterpolator : AnimationUtils.f22133b;
    }

    /* renamed from: d */
    public int m21799d() {
        return this.f22150d;
    }

    /* renamed from: e */
    public int m21798e() {
        return this.f22151e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionTiming)) {
            return false;
        }
        MotionTiming motionTiming = (MotionTiming) obj;
        if (m21805a() == motionTiming.m21805a() && m21802b() == motionTiming.m21802b() && m21799d() == motionTiming.m21799d() && m21798e() == motionTiming.m21798e()) {
            return m21800c().getClass().equals(motionTiming.m21800c().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (m21805a() ^ (m21805a() >>> 32))) * 31) + ((int) (m21802b() ^ (m21802b() >>> 32)))) * 31) + m21800c().getClass().hashCode()) * 31) + m21799d()) * 31) + m21798e();
    }

    @NonNull
    public String toString() {
        return '\n' + MotionTiming.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m21805a() + " duration: " + m21802b() + " interpolator: " + m21800c().getClass() + " repeatCount: " + m21799d() + " repeatMode: " + m21798e() + "}\n";
    }

    /* renamed from: b */
    public static TimeInterpolator m21801b(@NonNull ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return AnimationUtils.f22133b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return AnimationUtils.f22134c;
        }
        return interpolator instanceof DecelerateInterpolator ? AnimationUtils.f22135d : interpolator;
    }

    /* renamed from: a */
    public long m21805a() {
        return this.f22147a;
    }

    @NonNull
    /* renamed from: a */
    public static MotionTiming m21803a(@NonNull ValueAnimator valueAnimator) {
        MotionTiming motionTiming = new MotionTiming(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m21801b(valueAnimator));
        motionTiming.f22150d = valueAnimator.getRepeatCount();
        motionTiming.f22151e = valueAnimator.getRepeatMode();
        return motionTiming;
    }

    public MotionTiming(long j, long j2, @NonNull TimeInterpolator timeInterpolator) {
        this.f22147a = 0L;
        this.f22148b = 300L;
        this.f22149c = null;
        this.f22150d = 0;
        this.f22151e = 1;
        this.f22147a = j;
        this.f22148b = j2;
        this.f22149c = timeInterpolator;
    }
}
