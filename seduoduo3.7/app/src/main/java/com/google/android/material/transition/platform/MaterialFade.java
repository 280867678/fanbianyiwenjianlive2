package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;

/* loaded from: classes.dex */
public final class MaterialFade extends MaterialVisibility<FadeProvider> {
    @AttrRes

    /* renamed from: d */
    public static final int f24303d = C3162R.attr.motionDurationShort2;
    @AttrRes

    /* renamed from: e */
    public static final int f24304e = C3162R.attr.motionDurationShort1;
    @AttrRes

    /* renamed from: f */
    public static final int f24305f = C3162R.attr.motionEasingLinear;

    public MaterialFade() {
        super(m19196a(), m19195c());
    }

    /* renamed from: a */
    public static FadeProvider m19196a() {
        FadeProvider fadeProvider = new FadeProvider();
        fadeProvider.m19255a(0.3f);
        return fadeProvider;
    }

    /* renamed from: c */
    public static VisibilityAnimatorProvider m19195c() {
        ScaleProvider scaleProvider = new ScaleProvider();
        scaleProvider.m19184a(false);
        scaleProvider.m19186a(0.8f);
        return scaleProvider;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @AttrRes
    /* renamed from: b */
    public int mo19188b(boolean z) {
        return z ? f24303d : f24304e;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @NonNull
    /* renamed from: a */
    public TimeInterpolator mo19189a(boolean z) {
        return AnimationUtils.f22132a;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    @AttrRes
    /* renamed from: c */
    public int mo19187c(boolean z) {
        return f24305f;
    }
}
