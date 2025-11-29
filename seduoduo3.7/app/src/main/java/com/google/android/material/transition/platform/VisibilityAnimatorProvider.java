package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface VisibilityAnimatorProvider {
    @Nullable
    /* renamed from: a */
    Animator mo19148a(@NonNull ViewGroup viewGroup, @NonNull View view);

    @Nullable
    /* renamed from: b */
    Animator mo19147b(@NonNull ViewGroup viewGroup, @NonNull View view);
}
