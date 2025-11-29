package com.slzhibo.library.ui.view.sticker.core.homing;

import android.animation.TypeEvaluator;

public class IMGHomingEvaluator implements TypeEvaluator<IMGHoming> {
    private IMGHoming homing;

    public IMGHomingEvaluator(IMGHoming iMGHoming) {
        this.homing = iMGHoming;
    }

    public IMGHoming evaluate(float f, IMGHoming iMGHoming, IMGHoming iMGHoming2) {
        float f2 = iMGHoming.x;
        f2 += (iMGHoming2.x - f2) * f;
        float f3 = iMGHoming.y;
        f3 += (iMGHoming2.y - f3) * f;
        float f4 = iMGHoming.scale;
        f4 += (iMGHoming2.scale - f4) * f;
        iMGHoming = iMGHoming.rotate;
        iMGHoming += f * (iMGHoming2.rotate - iMGHoming);
        f = this.homing;
        if (f == null) {
            this.homing = new IMGHoming(f2, f3, f4, iMGHoming);
        } else {
            f.set(f2, f3, f4, iMGHoming);
        }
        return this.homing;
    }
}
