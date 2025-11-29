package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.platform.VisibilityAnimatorProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {

    /* renamed from: a */
    public final P f24310a;
    @Nullable

    /* renamed from: b */
    public VisibilityAnimatorProvider f24311b;

    /* renamed from: c */
    public final List<VisibilityAnimatorProvider> f24312c = new ArrayList();

    public MaterialVisibility(P p, @Nullable VisibilityAnimatorProvider visibilityAnimatorProvider) {
        this.f24310a = p;
        this.f24311b = visibilityAnimatorProvider;
    }

    /* renamed from: a */
    public final Animator m19191a(@NonNull ViewGroup viewGroup, @NonNull View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        m19190a(arrayList, this.f24310a, viewGroup, view, z);
        m19190a(arrayList, this.f24311b, viewGroup, view, z);
        for (VisibilityAnimatorProvider visibilityAnimatorProvider : this.f24312c) {
            m19190a(arrayList, visibilityAnimatorProvider, viewGroup, view, z);
        }
        m19192a(viewGroup.getContext(), z);
        AnimatorSetCompat.m21827a(animatorSet, arrayList);
        return animatorSet;
    }

    @AttrRes
    /* renamed from: b */
    public int mo19188b(boolean z) {
        return 0;
    }

    @AttrRes
    /* renamed from: c */
    public int mo19187c(boolean z) {
        return 0;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m19191a(viewGroup, view, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m19191a(viewGroup, view, false);
    }

    /* renamed from: a */
    public static void m19190a(List<Animator> list, @Nullable VisibilityAnimatorProvider visibilityAnimatorProvider, ViewGroup viewGroup, View view, boolean z) {
        Animator animator;
        if (visibilityAnimatorProvider != null) {
            if (z) {
                animator = visibilityAnimatorProvider.mo19147b(viewGroup, view);
            } else {
                animator = visibilityAnimatorProvider.mo19148a(viewGroup, view);
            }
            if (animator != null) {
                list.add(animator);
            }
        }
    }

    /* renamed from: a */
    public final void m19192a(@NonNull Context context, boolean z) {
        TransitionUtils.m19167a(this, context, mo19188b(z));
        TransitionUtils.m19166a(this, context, mo19187c(z), mo19189a(z));
    }

    @NonNull
    /* renamed from: a */
    public TimeInterpolator mo19189a(boolean z) {
        return AnimationUtils.f22133b;
    }
}
