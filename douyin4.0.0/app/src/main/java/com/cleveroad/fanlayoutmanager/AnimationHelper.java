package com.cleveroad.fanlayoutmanager;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collection;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.cleveroad.fanlayoutmanager.a */
/* loaded from: classes.dex */
public interface AnimationHelper {
    /* renamed from: a */
    float mo26784a();

    /* renamed from: a */
    void mo26782a(View view, float f, @Nullable Animator.AnimatorListener animatorListener);

    /* renamed from: a */
    void mo26781a(@NonNull View view, int i, Animator.AnimatorListener animatorListener);

    /* renamed from: a */
    void mo26780a(View view, @Nullable Animator.AnimatorListener animatorListener);

    /* renamed from: a */
    void mo26778a(@NonNull Collection<ViewAnimationInfo> collection, int i, @NonNull RecyclerView.AbstractC0938f fVar, @Nullable Animator.AnimatorListener animatorListener, @Nullable ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    /* renamed from: b */
    void mo26777b(@NonNull View view, int i, Animator.AnimatorListener animatorListener);
}
