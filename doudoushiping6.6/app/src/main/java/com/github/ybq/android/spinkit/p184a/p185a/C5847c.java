package com.github.ybq.android.spinkit.p184a.p185a;

import android.graphics.Path;
import android.os.Build;
import android.view.animation.Interpolator;

/* renamed from: com.github.ybq.android.spinkit.a.a.c */
/* loaded from: classes4.dex */
public class C5847c {
    private C5847c() {
    }

    /* renamed from: a */
    public static Interpolator m51411a(Path path) {
        if (Build.VERSION.SDK_INT >= 21) {
            return C5848d.m51408a(path);
        }
        return C5849e.m51405a(path);
    }

    /* renamed from: a */
    public static Interpolator m51413a(float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return C5848d.m51410a(f, f2);
        }
        return C5849e.m51407a(f, f2);
    }

    /* renamed from: a */
    public static Interpolator m51412a(float f, float f2, float f3, float f4) {
        if (Build.VERSION.SDK_INT >= 21) {
            return C5848d.m51409a(f, f2, f3, f4);
        }
        return C5849e.m51406a(f, f2, f3, f4);
    }
}
