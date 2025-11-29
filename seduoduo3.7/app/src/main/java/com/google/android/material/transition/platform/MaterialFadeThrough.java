package com.google.android.material.transition.platform;

import androidx.annotation.AttrRes;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public final class MaterialFadeThrough extends MaterialVisibility<FadeThroughProvider> {
    @AttrRes

    /* renamed from: d */
    public static final int f24306d = C3162R.attr.motionDurationLong1;
    @AttrRes

    /* renamed from: e */
    public static final int f24307e = C3162R.attr.motionEasingStandard;

    public MaterialFadeThrough() {
        super(m19194a(), m19193c());
    }

    /* renamed from: a */
    public static FadeThroughProvider m19194a() {
        return new FadeThroughProvider();
    }

    /* renamed from: c */
    public static VisibilityAnimatorProvider m19193c() {
        ScaleProvider scaleProvider = new ScaleProvider();
        scaleProvider.m19184a(false);
        scaleProvider.m19186a(0.92f);
        return scaleProvider;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @AttrRes
    /* renamed from: b */
    public int mo19188b(boolean z) {
        return f24306d;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @AttrRes
    /* renamed from: c */
    public int mo19187c(boolean z) {
        return f24307e;
    }
}
