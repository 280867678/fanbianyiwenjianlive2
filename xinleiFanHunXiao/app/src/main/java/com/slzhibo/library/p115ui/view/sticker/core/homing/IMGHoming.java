package com.slzhibo.library.p115ui.view.sticker.core.homing;

/* renamed from: com.slzhibo.library.ui.view.sticker.core.homing.IMGHoming */
/* loaded from: classes11.dex */
public class IMGHoming {
    public float rotate;
    public float scale;

    /* renamed from: x */
    public float f3124x;

    /* renamed from: y */
    public float f3125y;

    public IMGHoming(float f, float f2, float f3, float f4) {
        this.f3124x = f;
        this.f3125y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void set(float f, float f2, float f3, float f4) {
        this.f3124x = f;
        this.f3125y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void concat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f3124x += iMGHoming.f3124x;
        this.f3125y += iMGHoming.f3125y;
    }

    public void rConcat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f3124x -= iMGHoming.f3124x;
        this.f3125y -= iMGHoming.f3125y;
    }

    public static boolean isRotate(IMGHoming iMGHoming, IMGHoming iMGHoming2) {
        return Float.compare(iMGHoming.rotate, iMGHoming2.rotate) != 0;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f3124x + ", y=" + this.f3125y + ", scale=" + this.scale + ", rotate=" + this.rotate + '}';
    }
}
