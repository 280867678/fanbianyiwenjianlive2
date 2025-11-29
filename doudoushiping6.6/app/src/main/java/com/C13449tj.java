package com;

import android.animation.Animator;
import android.view.animation.Animation;

/* compiled from: ۖۢۢۢۖۖۢۢۖۢۢۢۢۖۢۢۢۢۖۢۖۖۖۖۖۖۢۖۢۖ */
/* renamed from: com.tj */
/* loaded from: classes6.dex */
public class C13449tj {

    /* renamed from: a */
    public final Animation f47027a;

    /* renamed from: b */
    public final Animator f47028b;

    public C13449tj(Animator animator) {
        this.f47027a = null;
        this.f47028b = animator;
        if (animator == null) {
            throw new IllegalStateException("Animator cannot be null");
        }
    }

    public C13449tj(Animation animation) {
        this.f47027a = animation;
        this.f47028b = null;
        if (animation == null) {
            throw new IllegalStateException("Animation cannot be null");
        }
    }
}
