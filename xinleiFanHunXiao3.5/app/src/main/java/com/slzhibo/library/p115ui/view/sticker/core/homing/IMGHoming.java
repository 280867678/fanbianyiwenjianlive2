package com.slzhibo.library.p115ui.view.sticker.core.homing;

/* renamed from: com.slzhibo.library.ui.view.sticker.core.homing.IMGHoming */
/* loaded from: classes6.dex */
public class IMGHoming {
    public float rotate;
    public float scale;

    /* renamed from: x */
    public float f3122x;

    /* renamed from: y */
    public float f3123y;

    public IMGHoming(float f, float f2, float f3, float f4) {
        this.f3122x = f;
        this.f3123y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void set(float f, float f2, float f3, float f4) {
        this.f3122x = f;
        this.f3123y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void concat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f3122x += iMGHoming.f3122x;
        this.f3123y += iMGHoming.f3123y;
    }

    public void rConcat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f3122x -= iMGHoming.f3122x;
        this.f3123y -= iMGHoming.f3123y;
    }

    public static boolean isRotate(IMGHoming iMGHoming, IMGHoming iMGHoming2) {
        return Float.compare(iMGHoming.rotate, iMGHoming2.rotate) != 0;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f3122x + ", y=" + this.f3123y + ", scale=" + this.scale + ", rotate=" + this.rotate + '}';
    }
}
