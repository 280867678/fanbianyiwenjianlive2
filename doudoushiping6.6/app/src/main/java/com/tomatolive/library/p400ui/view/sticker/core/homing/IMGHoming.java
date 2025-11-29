package com.tomatolive.library.p400ui.view.sticker.core.homing;

/* renamed from: com.tomatolive.library.ui.view.sticker.core.homing.IMGHoming */
/* loaded from: classes5.dex */
public class IMGHoming {
    public float rotate;
    public float scale;

    /* renamed from: x */
    public float f49011x;

    /* renamed from: y */
    public float f49012y;

    public IMGHoming(float f, float f2, float f3, float f4) {
        this.f49011x = f;
        this.f49012y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void set(float f, float f2, float f3, float f4) {
        this.f49011x = f;
        this.f49012y = f2;
        this.scale = f3;
        this.rotate = f4;
    }

    public void concat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f49011x += iMGHoming.f49011x;
        this.f49012y += iMGHoming.f49012y;
    }

    public void rConcat(IMGHoming iMGHoming) {
        this.scale *= iMGHoming.scale;
        this.f49011x -= iMGHoming.f49011x;
        this.f49012y -= iMGHoming.f49012y;
    }

    public static boolean isRotate(IMGHoming iMGHoming, IMGHoming iMGHoming2) {
        return Float.compare(iMGHoming.rotate, iMGHoming2.rotate) != 0;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f49011x + ", y=" + this.f49012y + ", scale=" + this.scale + ", rotate=" + this.rotate + '}';
    }
}
