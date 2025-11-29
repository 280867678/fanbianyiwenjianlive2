package com.slzhibo.library.p095ui.view.sticker.core.homing;

/* renamed from: com.slzhibo.library.ui.view.sticker.core.homing.IMGHoming */
public class IMGHoming {
    public float rotate;
    public float scale;

    /* renamed from: x */
    public float f1903x;

    /* renamed from: y */
    public float f1904y;

    public IMGHoming(float f, float f2, float f3, float f4) {
        this.f1903x = f;
        this.f1904y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void set(float f, float f2, float f3, float f4) {
        this.f1903x = f;
        this.f1904y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void rConcat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f1903x -= iMGHoming.f1903x;
        this.f1904y -= iMGHoming.f1904y;
    }

    public static boolean isRotate(IMGHoming iMGHoming, IMGHoming iMGHoming2) {
        return Float.compare(iMGHoming.rotate, iMGHoming2.rotate) != 0;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f1903x + ", y=" + this.f1904y + ", scale=" + this.scale + ", rotate=" + this.rotate + '}';
    }
}
