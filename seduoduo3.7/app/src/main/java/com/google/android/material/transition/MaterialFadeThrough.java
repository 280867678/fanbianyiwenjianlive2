package com.google.android.material.transition;

import androidx.annotation.AttrRes;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public final class MaterialFadeThrough extends MaterialVisibility<FadeThroughProvider> {
    @AttrRes

    /* renamed from: P */
    public static final int f24149P = C3162R.attr.motionDurationLong1;
    @AttrRes

    /* renamed from: Q */
    public static final int f24150Q = C3162R.attr.motionEasingStandard;

    public MaterialFadeThrough() {
        super(m19307t(), m19306u());
    }

    /* renamed from: t */
    public static FadeThroughProvider m19307t() {
        return new FadeThroughProvider();
    }

    /* renamed from: u */
    public static VisibilityAnimatorProvider m19306u() {
        ScaleProvider scaleProvider = new ScaleProvider();
        scaleProvider.m19297a(false);
        scaleProvider.m19299a(0.92f);
        return scaleProvider;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @AttrRes
    /* renamed from: c */
    public int mo19301c(boolean z) {
        return f24149P;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @AttrRes
    /* renamed from: d */
    public int mo19300d(boolean z) {
        return f24150Q;
    }
}
