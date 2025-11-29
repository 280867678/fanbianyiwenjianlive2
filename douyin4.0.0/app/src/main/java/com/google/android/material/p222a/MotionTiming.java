package com.google.android.material.p222a;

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
    private long f23718a;

    /* renamed from: b */
    private long f23719b;
    @Nullable

    /* renamed from: c */
    private TimeInterpolator f23720c;

    /* renamed from: d */
    private int f23721d;

    /* renamed from: e */
    private int f23722e;

    public MotionTiming(long j, long j2) {
        this.f23718a = 0L;
        this.f23719b = 300L;
        this.f23720c = null;
        this.f23721d = 0;
        this.f23722e = 1;
        this.f23718a = j;
        this.f23719b = j2;
    }

    public MotionTiming(long j, long j2, @NonNull TimeInterpolator timeInterpolator) {
        this.f23718a = 0L;
        this.f23719b = 300L;
        this.f23720c = null;
        this.f23721d = 0;
        this.f23722e = 1;
        this.f23718a = j;
        this.f23719b = j2;
        this.f23720c = timeInterpolator;
    }

    /* renamed from: a */
    public void m18089a(Animator animator) {
        animator.setStartDelay(m18090a());
        animator.setDuration(m18087b());
        animator.setInterpolator(m18085c());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m18084d());
            valueAnimator.setRepeatMode(m18083e());
        }
    }

    /* renamed from: a */
    public long m18090a() {
        return this.f23718a;
    }

    /* renamed from: b */
    public long m18087b() {
        return this.f23719b;
    }

    /* renamed from: c */
    public TimeInterpolator m18085c() {
        TimeInterpolator timeInterpolator = this.f23720c;
        return timeInterpolator != null ? timeInterpolator : C4213a.f23704b;
    }

    /* renamed from: d */
    public int m18084d() {
        return this.f23721d;
    }

    /* renamed from: e */
    public int m18083e() {
        return this.f23722e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static MotionTiming m18088a(ValueAnimator valueAnimator) {
        MotionTiming iVar = new MotionTiming(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m18086b(valueAnimator));
        iVar.f23721d = valueAnimator.getRepeatCount();
        iVar.f23722e = valueAnimator.getRepeatMode();
        return iVar;
    }

    /* renamed from: b */
    private static TimeInterpolator m18086b(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return C4213a.f23704b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return C4213a.f23705c;
        }
        return interpolator instanceof DecelerateInterpolator ? C4213a.f23706d : interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MotionTiming iVar = (MotionTiming) obj;
        if (m18090a() == iVar.m18090a() && m18087b() == iVar.m18087b() && m18084d() == iVar.m18084d() && m18083e() == iVar.m18083e()) {
            return m18085c().getClass().equals(iVar.m18085c().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (m18090a() ^ (m18090a() >>> 32))) * 31) + ((int) (m18087b() ^ (m18087b() >>> 32)))) * 31) + m18085c().getClass().hashCode()) * 31) + m18084d()) * 31) + m18083e();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m18090a() + " duration: " + m18087b() + " interpolator: " + m18085c().getClass() + " repeatCount: " + m18084d() + " repeatMode: " + m18083e() + "}\n";
    }
}
