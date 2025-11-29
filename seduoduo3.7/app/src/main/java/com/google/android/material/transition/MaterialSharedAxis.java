package com.google.android.material.transition;

import androidx.annotation.AttrRes;
import com.google.android.material.C3162R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class MaterialSharedAxis extends MaterialVisibility<VisibilityAnimatorProvider> {
    @AttrRes

    /* renamed from: P */
    public static final int f24151P = C3162R.attr.motionDurationLong1;
    @AttrRes

    /* renamed from: Q */
    public static final int f24152Q = C3162R.attr.motionEasingStandard;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Axis {
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @AttrRes
    /* renamed from: c */
    public int mo19301c(boolean z) {
        return f24151P;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    @AttrRes
    /* renamed from: d */
    public int mo19300d(boolean z) {
        return f24152Q;
    }
}
