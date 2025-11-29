package com.github.ybq.android.spinkit.p184a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;

/* renamed from: com.github.ybq.android.spinkit.a.a */
/* loaded from: classes4.dex */
public class C5844a {
    /* renamed from: a */
    public static void m51424a(Animator animator) {
        if (animator != null && !animator.isStarted()) {
            animator.start();
        }
    }

    /* renamed from: b */
    public static void m51421b(Animator animator) {
        if (animator != null && !animator.isRunning()) {
            animator.end();
        }
    }

    /* renamed from: a */
    public static void m51422a(AbstractC5864f... fVarArr) {
        for (AbstractC5864f fVar : fVarArr) {
            fVar.start();
        }
    }

    /* renamed from: b */
    public static void m51419b(AbstractC5864f... fVarArr) {
        for (AbstractC5864f fVar : fVarArr) {
            fVar.stop();
        }
    }

    /* renamed from: c */
    public static boolean m51418c(AbstractC5864f... fVarArr) {
        for (AbstractC5864f fVar : fVarArr) {
            if (fVar.isRunning()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m51423a(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isRunning();
    }

    /* renamed from: b */
    public static boolean m51420b(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isStarted();
    }
}
