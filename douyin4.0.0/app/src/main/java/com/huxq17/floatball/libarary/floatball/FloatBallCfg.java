package com.huxq17.floatball.libarary.floatball;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class FloatBallCfg {

    /* renamed from: a */
    public Drawable f26642a;

    /* renamed from: b */
    public int f26643b;

    /* renamed from: c */
    public Gravity f26644c;

    /* renamed from: d */
    public int f26645d;

    /* renamed from: e */
    public boolean f26646e;

    public FloatBallCfg(int i, Drawable drawable) {
        this(i, drawable, Gravity.LEFT_TOP, 0);
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity) {
        this(i, drawable, gravity, 0);
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, int i2) {
        this.f26645d = 0;
        this.f26646e = true;
        this.f26643b = i;
        this.f26642a = drawable;
        this.f26644c = gravity;
        this.f26645d = i2;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, boolean z) {
        this.f26645d = 0;
        this.f26646e = true;
        this.f26643b = i;
        this.f26642a = drawable;
        this.f26644c = gravity;
        this.f26646e = z;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, int i2, boolean z) {
        this.f26645d = 0;
        this.f26646e = true;
        this.f26643b = i;
        this.f26642a = drawable;
        this.f26644c = gravity;
        this.f26645d = i2;
        this.f26646e = z;
    }

    /* renamed from: a */
    public void m14693a(Gravity gravity) {
        this.f26644c = gravity;
    }

    /* renamed from: a */
    public void m14692a(boolean z) {
        this.f26646e = z;
    }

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
}
