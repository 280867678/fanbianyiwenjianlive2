package com.huxq17.floatball.libarary.floatball;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class FloatBallCfg {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f7739a;

    /* renamed from: b  reason: collision with root package name */
    public int f7740b;

    /* renamed from: c  reason: collision with root package name */
    public Gravity f7741c;

    /* renamed from: d  reason: collision with root package name */
    public int f7742d;
    public boolean e;

    /* loaded from: classes2.dex */
    public enum Gravity {
        LEFT_TOP(51),
        LEFT_CENTER(19),
        LEFT_BOTTOM(83),
        RIGHT_TOP(53),
        RIGHT_CENTER(21),
        RIGHT_BOTTOM(85);
        
        int mValue;

        Gravity(int i) {
            this.mValue = i;
        }

        public int getGravity() {
            return this.mValue;
        }
    }

    public FloatBallCfg(int i, Drawable drawable) {
        this(i, drawable, Gravity.LEFT_TOP, 0);
    }

    public void a(Gravity gravity) {
        this.f7741c = gravity;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity) {
        this(i, drawable, gravity, 0);
    }

    public void a(boolean z) {
        this.e = z;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, int i2) {
        this.f7742d = 0;
        this.e = true;
        this.f7740b = i;
        this.f7739a = drawable;
        this.f7741c = gravity;
        this.f7742d = i2;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, boolean z) {
        this.f7742d = 0;
        this.e = true;
        this.f7740b = i;
        this.f7739a = drawable;
        this.f7741c = gravity;
        this.e = z;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, int i2, boolean z) {
        this.f7742d = 0;
        this.e = true;
        this.f7740b = i;
        this.f7739a = drawable;
        this.f7741c = gravity;
        this.f7742d = i2;
        this.e = z;
    }
}
