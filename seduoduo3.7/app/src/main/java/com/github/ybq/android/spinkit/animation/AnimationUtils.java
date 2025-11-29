package com.github.ybq.android.spinkit.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.sprite.Sprite;

/* loaded from: classes.dex */
public class AnimationUtils {
    /* renamed from: a */
    public static void m31282a(Animator animator) {
        if (animator != null && !animator.isStarted()) {
            animator.start();
        }
    }

    /* renamed from: b */
    public static void m31278b(Sprite... spriteArr) {
        for (Sprite sprite : spriteArr) {
            sprite.start();
        }
    }

    /* renamed from: c */
    public static void m31277c(Sprite... spriteArr) {
        for (Sprite sprite : spriteArr) {
            sprite.stop();
        }
    }

    /* renamed from: a */
    public static boolean m31280a(Sprite... spriteArr) {
        for (Sprite sprite : spriteArr) {
            if (sprite.isRunning()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m31279b(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isStarted();
    }

    /* renamed from: a */
    public static boolean m31281a(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isRunning();
    }
}
