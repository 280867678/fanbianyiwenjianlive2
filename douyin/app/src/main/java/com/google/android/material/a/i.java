package com.google.android.material.a;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: MotionTiming.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private long f6770a;

    /* renamed from: b  reason: collision with root package name */
    private long f6771b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private TimeInterpolator f6772c;

    /* renamed from: d  reason: collision with root package name */
    private int f6773d;
    private int e;

    public i(long j, long j2) {
        this.f6770a = 0L;
        this.f6771b = 300L;
        this.f6772c = null;
        this.f6773d = 0;
        this.e = 1;
        this.f6770a = j;
        this.f6771b = j2;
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
        return this.f6771b;
    }

    public TimeInterpolator c() {
        TimeInterpolator timeInterpolator = this.f6772c;
        return timeInterpolator != null ? timeInterpolator : a.f6757b;
    }

    public int d() {
        return this.f6773d;
    }

    public int e() {
        return this.e;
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
            return a.f6757b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.f6758c;
        }
        return interpolator instanceof DecelerateInterpolator ? a.f6759d : interpolator;
    }

    public long a() {
        return this.f6770a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), b(valueAnimator));
        iVar.f6773d = valueAnimator.getRepeatCount();
        iVar.e = valueAnimator.getRepeatMode();
        return iVar;
    }

    public i(long j, long j2, @NonNull TimeInterpolator timeInterpolator) {
        this.f6770a = 0L;
        this.f6771b = 300L;
        this.f6772c = null;
        this.f6773d = 0;
        this.e = 1;
        this.f6770a = j;
        this.f6771b = j2;
        this.f6772c = timeInterpolator;
    }
}
