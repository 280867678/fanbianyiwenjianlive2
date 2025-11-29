package com.google.android.material.p202a;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.material.a.i */
/* loaded from: classes.dex */
public class MotionTiming {

    /* renamed from: a */
    private long f21692a;

    /* renamed from: b */
    private long f21693b;
    @Nullable

    /* renamed from: c */
    private TimeInterpolator f21694c;

    /* renamed from: d */
    private int f21695d;

    /* renamed from: e */
    private int f21696e;

    public MotionTiming(long j, long j2) {
        this.f21692a = 0L;
        this.f21693b = 300L;
        this.f21694c = null;
        this.f21695d = 0;
        this.f21696e = 1;
        this.f21692a = j;
        this.f21693b = j2;
    }

    public MotionTiming(long j, long j2, @NonNull TimeInterpolator timeInterpolator) {
        this.f21692a = 0L;
        this.f21693b = 300L;
        this.f21694c = null;
        this.f21695d = 0;
        this.f21696e = 1;
        this.f21692a = j;
        this.f21693b = j2;
        this.f21694c = timeInterpolator;
    }

    /* renamed from: a */
    public void m15504a(Animator animator) {
        animator.setStartDelay(m15505a());
        animator.setDuration(m15502b());
        animator.setInterpolator(m15500c());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m15499d());
            valueAnimator.setRepeatMode(m15498e());
        }
    }

    /* renamed from: a */
    public long m15505a() {
        return this.f21692a;
    }

    /* renamed from: b */
    public long m15502b() {
        return this.f21693b;
    }

    /* renamed from: c */
    public TimeInterpolator m15500c() {
        TimeInterpolator timeInterpolator = this.f21694c;
        return timeInterpolator != null ? timeInterpolator : C3850a.f21678b;
    }

    /* renamed from: d */
    public int m15499d() {
        return this.f21695d;
    }

    /* renamed from: e */
    public int m15498e() {
        return this.f21696e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static MotionTiming m15503a(ValueAnimator valueAnimator) {
        MotionTiming iVar = new MotionTiming(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m15501b(valueAnimator));
        iVar.f21695d = valueAnimator.getRepeatCount();
        iVar.f21696e = valueAnimator.getRepeatMode();
        return iVar;
    }

    /* renamed from: b */
    private static TimeInterpolator m15501b(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return C3850a.f21678b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return C3850a.f21679c;
        }
        return interpolator instanceof DecelerateInterpolator ? C3850a.f21680d : interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MotionTiming iVar = (MotionTiming) obj;
        if (m15505a() == iVar.m15505a() && m15502b() == iVar.m15502b() && m15499d() == iVar.m15499d() && m15498e() == iVar.m15498e()) {
            return m15500c().getClass().equals(iVar.m15500c().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (m15505a() ^ (m15505a() >>> 32))) * 31) + ((int) (m15502b() ^ (m15502b() >>> 32)))) * 31) + m15500c().getClass().hashCode()) * 31) + m15499d()) * 31) + m15498e();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m15505a() + " duration: " + m15502b() + " interpolator: " + m15500c().getClass() + " repeatCount: " + m15499d() + " repeatMode: " + m15498e() + "}\n";
    }
}
