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
    float mo24106a();

    /* renamed from: a */
    void mo24104a(View view, float f, @Nullable Animator.AnimatorListener animatorListener);

    /* renamed from: a */
    void mo24103a(@NonNull View view, int i, Animator.AnimatorListener animatorListener);

    /* renamed from: a */
    void mo24102a(View view, @Nullable Animator.AnimatorListener animatorListener);

    /* renamed from: a */
    void mo24100a(@NonNull Collection<ViewAnimationInfo> collection, int i, @NonNull RecyclerView.AbstractC0811g gVar, @Nullable Animator.AnimatorListener animatorListener, @Nullable ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    /* renamed from: b */
    void mo24099b(@NonNull View view, int i, Animator.AnimatorListener animatorListener);
}
