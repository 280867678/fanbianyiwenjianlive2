package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.annotation.AnimatorRes;
import androidx.annotation.Nullable;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.List;

/* loaded from: classes.dex */
public interface MotionStrategy {
    /* renamed from: a */
    void mo20694a();

    /* renamed from: a */
    void mo20693a(@Nullable MotionSpec motionSpec);

    /* renamed from: a */
    void mo20692a(@Nullable ExtendedFloatingActionButton.OnChangedCallback onChangedCallback);

    @Nullable
    /* renamed from: b */
    MotionSpec mo20691b();

    /* renamed from: c */
    boolean mo20690c();

    /* renamed from: d */
    void mo20689d();

    @AnimatorRes
    /* renamed from: e */
    int mo20688e();

    /* renamed from: f */
    void mo20687f();

    /* renamed from: g */
    AnimatorSet mo20686g();

    /* renamed from: h */
    List<Animator.AnimatorListener> mo20685h();

    void onAnimationStart(Animator animator);
}
