package com.github.ybq.android.spinkit.p184a.p185a;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: com.github.ybq.android.spinkit.a.a.d */
/* loaded from: classes4.dex */
class C5848d {
    private C5848d() {
    }

    @TargetApi(21)
    /* renamed from: a */
    public static Interpolator m51408a(Path path) {
        return new PathInterpolator(path);
    }

    @TargetApi(21)
    /* renamed from: a */
    public static Interpolator m51410a(float f, float f2) {
        return new PathInterpolator(f, f2);
    }

    @TargetApi(21)
    /* renamed from: a */
    public static Interpolator m51409a(float f, float f2, float f3, float f4) {
        return new PathInterpolator(f, f2, f3, f4);
    }
}
