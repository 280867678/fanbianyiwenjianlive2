package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.VisibilityAnimatorProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {

    /* renamed from: M */
    public final P f24153M;
    @Nullable

    /* renamed from: N */
    public VisibilityAnimatorProvider f24154N;

    /* renamed from: O */
    public final List<VisibilityAnimatorProvider> f24155O = new ArrayList();

    public MaterialVisibility(P p, @Nullable VisibilityAnimatorProvider visibilityAnimatorProvider) {
        this.f24153M = p;
        this.f24154N = visibilityAnimatorProvider;
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo7454a(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m19304a(viewGroup, view, true);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo7453b(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m19304a(viewGroup, view, false);
    }

    @AttrRes
    /* renamed from: c */
    public int mo19301c(boolean z) {
        return 0;
    }

    @AttrRes
    /* renamed from: d */
    public int mo19300d(boolean z) {
        return 0;
    }

    /* renamed from: a */
    public final Animator m19304a(@NonNull ViewGroup viewGroup, @NonNull View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        m19303a(arrayList, this.f24153M, viewGroup, view, z);
        m19303a(arrayList, this.f24154N, viewGroup, view, z);
        for (VisibilityAnimatorProvider visibilityAnimatorProvider : this.f24155O) {
            m19303a(arrayList, visibilityAnimatorProvider, viewGroup, view, z);
        }
        m19305a(viewGroup.getContext(), z);
        AnimatorSetCompat.m21827a(animatorSet, arrayList);
        return animatorSet;
    }

    @NonNull
    /* renamed from: b */
    public TimeInterpolator mo19302b(boolean z) {
        return AnimationUtils.f22133b;
    }

    /* renamed from: a */
    public static void m19303a(List<Animator> list, @Nullable VisibilityAnimatorProvider visibilityAnimatorProvider, ViewGroup viewGroup, View view, boolean z) {
        Animator animator;
        if (visibilityAnimatorProvider != null) {
            if (z) {
                animator = visibilityAnimatorProvider.mo19260b(viewGroup, view);
            } else {
                animator = visibilityAnimatorProvider.mo19261a(viewGroup, view);
            }
            if (animator != null) {
                list.add(animator);
            }
        }
    }

    /* renamed from: a */
    public final void m19305a(@NonNull Context context, boolean z) {
        TransitionUtils.m19276a(this, context, mo19301c(z));
        TransitionUtils.m19275a(this, context, mo19300d(z), mo19302b(z));
    }
}
