package com.androidkun.xtablayout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import com.androidkun.xtablayout.C3171d;

/* renamed from: com.androidkun.xtablayout.f */
/* loaded from: classes2.dex */
class C3183f extends C3171d.AbstractC3178e {

    /* renamed from: a */
    final ValueAnimator f9574a = new ValueAnimator();

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61440a() {
        this.f9574a.start();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: b */
    public boolean mo61433b() {
        return this.f9574a.isRunning();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61436a(Interpolator interpolator) {
        this.f9574a.setInterpolator(interpolator);
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61434a(final C3171d.AbstractC3178e.AbstractC3180b bVar) {
        this.f9574a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.androidkun.xtablayout.f.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                bVar.mo61443a();
            }
        });
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61435a(final C3171d.AbstractC3178e.AbstractC3179a aVar) {
        this.f9574a.addListener(new AnimatorListenerAdapter() { // from class: com.androidkun.xtablayout.f.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                aVar.mo61446a();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                aVar.mo61445b();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                aVar.mo61444c();
            }
        });
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61437a(int i, int i2) {
        this.f9574a.setIntValues(i, i2);
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: c */
    public int mo61432c() {
        return ((Integer) this.f9574a.getAnimatedValue()).intValue();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61439a(float f, float f2) {
        this.f9574a.setFloatValues(f, f2);
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: d */
    public float mo61431d() {
        return ((Float) this.f9574a.getAnimatedValue()).floatValue();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61438a(int i) {
        this.f9574a.setDuration(i);
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: e */
    public void mo61430e() {
        this.f9574a.cancel();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: f */
    public float mo61429f() {
        return this.f9574a.getAnimatedFraction();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: g */
    public void mo61428g() {
        this.f9574a.end();
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: h */
    public long mo61427h() {
        return this.f9574a.getDuration();
    }
}
