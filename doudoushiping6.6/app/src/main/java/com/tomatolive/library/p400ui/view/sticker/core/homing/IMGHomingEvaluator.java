package com.tomatolive.library.p400ui.view.sticker.core.homing;

import android.animation.TypeEvaluator;

/* renamed from: com.tomatolive.library.ui.view.sticker.core.homing.IMGHomingEvaluator */
/* loaded from: classes5.dex */
public class IMGHomingEvaluator implements TypeEvaluator<IMGHoming> {
    private IMGHoming homing;

    public IMGHomingEvaluator() {
    }

    public IMGHomingEvaluator(IMGHoming iMGHoming) {
        this.homing = iMGHoming;
    }

    public IMGHoming evaluate(float f, IMGHoming iMGHoming, IMGHoming iMGHoming2) {
        float f2 = iMGHoming.f49011x + ((iMGHoming2.f49011x - iMGHoming.f49011x) * f);
        float f3 = iMGHoming.f49012y + ((iMGHoming2.f49012y - iMGHoming.f49012y) * f);
        float f4 = iMGHoming.scale + ((iMGHoming2.scale - iMGHoming.scale) * f);
        float f5 = iMGHoming.rotate + (f * (iMGHoming2.rotate - iMGHoming.rotate));
        IMGHoming iMGHoming3 = this.homing;
        if (iMGHoming3 == null) {
            this.homing = new IMGHoming(f2, f3, f4, f5);
        } else {
            iMGHoming3.set(f2, f3, f4, f5);
        }
        return this.homing;
    }
}
