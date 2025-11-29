package com.google.android.exoplayer2.util;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.motion.widget.Key;

/* loaded from: classes3.dex */
public final class oOO00 implements oOO00O0 {
    public final float OooO00o;

    public oOO00(float f) {
        this.OooO00o = f;
    }

    @Override // com.google.android.exoplayer2.util.oOO00O0
    public Animator[] OooO00o(View view) {
        C1907tw.OooO0o(view, "view");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, Key.ALPHA, this.OooO00o, 1.0f);
        C1907tw.OooO0O0(ofFloat, "animator");
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new LinearInterpolator());
        return new Animator[]{ofFloat};
    }

    public /* synthetic */ oOO00(float f, int i, C1728ow owVar) {
        this((i & 1) != 0 ? 0.0f : f);
    }
}
