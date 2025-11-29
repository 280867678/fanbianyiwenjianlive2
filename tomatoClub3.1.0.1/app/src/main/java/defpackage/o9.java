package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* compiled from: AnimationUtils.java */
/* renamed from: o9  reason: default package */
/* loaded from: classes.dex */
public class o9 {
    public static void a(Animator animator) {
        if (animator != null && !animator.isStarted()) {
            animator.start();
        }
    }

    public static void b(da... daVarArr) {
        for (da daVar : daVarArr) {
            daVar.start();
        }
    }

    public static void c(da... daVarArr) {
        for (da daVar : daVarArr) {
            daVar.stop();
        }
    }

    public static boolean a(da... daVarArr) {
        for (da daVar : daVarArr) {
            if (daVar.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isStarted();
    }

    public static boolean a(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isRunning();
    }
}
