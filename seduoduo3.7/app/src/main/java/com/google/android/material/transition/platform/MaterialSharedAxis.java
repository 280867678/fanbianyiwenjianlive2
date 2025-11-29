package com.google.android.material.transition.platform;

import androidx.annotation.AttrRes;
import com.google.android.material.C3162R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class MaterialSharedAxis extends MaterialVisibility<VisibilityAnimatorProvider> {
    @AttrRes

    /* renamed from: d */
    public static final int f24308d = C3162R.attr.motionDurationLong1;
    @AttrRes

    /* renamed from: e */
    public static final int f24309e = C3162R.attr.motionEasingStandard;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Axis {
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @AttrRes
    /* renamed from: b */
    public int mo19188b(boolean z) {
        return f24308d;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @AttrRes
    /* renamed from: c */
    public int mo19187c(boolean z) {
        return f24309e;
    }
}
