package com.comod.baselib.view.floatball.floatball;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class FloatBallCfg {

    /* renamed from: a */
    public Drawable f1688a;

    /* renamed from: b */
    public int f1689b;

    /* renamed from: c */
    public Gravity f1690c;

    /* renamed from: d */
    public int f1691d;

    /* renamed from: e */
    public boolean f1692e;

    /* loaded from: classes.dex */
    public enum Gravity {
        LEFT_TOP(51),
        LEFT_CENTER(19),
        LEFT_BOTTOM(83),
        RIGHT_TOP(53),
        RIGHT_CENTER(21),
        RIGHT_BOTTOM(85);
        
        public int mValue;

        Gravity(int i) {
            this.mValue = i;
        }

        public int getGravity() {
            return this.mValue;
        }
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity) {
        this(i, drawable, gravity, 0);
    }

    /* renamed from: a */
    public void m20056a(boolean z) {
        this.f1692e = z;
    }

    public FloatBallCfg(int i, Drawable drawable, Gravity gravity, int i2) {
        this.f1691d = 0;
        this.f1692e = true;
        this.f1689b = i;
        this.f1688a = drawable;
        this.f1690c = gravity;
        this.f1691d = i2;
    }
}
