package com.google.android.material.transition;

import android.animation.TimeInterpolator;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;

/* loaded from: classes.dex */
public final class MaterialFade extends MaterialVisibility<FadeProvider> {
    @AttrRes

    /* renamed from: P */
    public static final int f24146P = C3162R.attr.motionDurationShort2;
    @AttrRes

    /* renamed from: Q */
    public static final int f24147Q = C3162R.attr.motionDurationShort1;
    @AttrRes

    /* renamed from: R */
    public static final int f24148R = C3162R.attr.motionEasingLinear;

    public MaterialFade() {
        super(m19309t(), m19308u());
    }

    /* renamed from: t */
    public static FadeProvider m19309t() {
        FadeProvider fadeProvider = new FadeProvider();
        fadeProvider.m19359a(0.3f);
        return fadeProvider;
    }

    /* renamed from: u */
    public static VisibilityAnimatorProvider m19308u() {
        ScaleProvider scaleProvider = new ScaleProvider();
        scaleProvider.m19297a(false);
        scaleProvider.m19299a(0.8f);
        return scaleProvider;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @NonNull
    /* renamed from: b */
    public TimeInterpolator mo19302b(boolean z) {
        return AnimationUtils.f22132a;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @AttrRes
    /* renamed from: c */
    public int mo19301c(boolean z) {
        return z ? f24146P : f24147Q;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @AttrRes
    /* renamed from: d */
    public int mo19300d(boolean z) {
        return f24148R;
    }
}
